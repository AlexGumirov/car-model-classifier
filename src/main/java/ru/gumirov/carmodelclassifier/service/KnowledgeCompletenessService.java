package ru.gumirov.carmodelclassifier.service;

import java.util.*;
import java.util.stream.*;

import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.knowledgeCompleteness.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.enumeration.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class KnowledgeCompletenessService {

    private static final String CLASS_PROPERTY_MISSING = "CLASS_PROPERTY_MISSING";

    private static final String ASSIGNMENT_MISSING = "ASSIGNMENT_MISSING";

    private static final String NUMERIC_RANGE_MISSING = "NUMERIC_RANGE_MISSING";

    private static final String CATEGORICAL_VALUE_MISSING = "CATEGORICAL_VALUE_MISSING";

    private final CarModelRepository carModelRepository;

    private final CarPropertyRepository carPropertyRepository;

    private final CarModelPropertyRepository carModelPropertyRepository;

    private final CarModelPropertyAssignmentRepository carModelPropertyAssignmentRepository;

    private final KnowledgeCompletenessMapper knowledgeCompletenessMapper;

    public KnowledgeCompletenessCheckResponseDto checkCompleteness() {
        List<CarModelEntity> carModels = carModelRepository.findAll()
            .stream()
            .sorted(Comparator.comparing(CarModelEntity::getId))
            .toList();

        List<CarPropertyEntity> properties = carPropertyRepository.findAll()
            .stream()
            .sorted(Comparator.comparing(CarPropertyEntity::getId))
            .toList();

        Map<ClassPropertyKey, CarModelPropertyEntity> classPropertyMap =
            carModelPropertyRepository.findAllBy()
                .stream()
                .collect(Collectors.toMap(
                    cp -> new ClassPropertyKey(
                        cp.getCarModel().getId(),
                        cp.getProperty().getId()
                    ),
                    cp -> cp
                ));

        Map<Long, List<CarModelPropertyAssignmentEntity>> assignmentMap =
            carModelPropertyAssignmentRepository.findAllBy()
                .stream()
                .collect(Collectors.groupingBy(
                    assignment -> assignment.getCarModelProperty().getId()
                ));

        List<KnowledgeCompletenessIssueDto> issues = new ArrayList<>();

        for (CarModelEntity carModel : carModels) {
            for (CarPropertyEntity property : properties) {
                ClassPropertyKey key = new ClassPropertyKey(
                    carModel.getId(),
                    property.getId()
                );

                CarModelPropertyEntity classProperty = classPropertyMap.get(key);
                if (classProperty == null) {
                    issues.add(
                        knowledgeCompletenessMapper.toIssue(
                            carModel,
                            property,
                            CLASS_PROPERTY_MISSING,
                            "Для модели автомобиля отсутствует связь со свойством"
                        )
                    );
                    continue;
                }

                List<CarModelPropertyAssignmentEntity> assignments =
                    assignmentMap.get(classProperty.getId());

                if (assignments == null || assignments.isEmpty()) {
                    issues.add(
                        knowledgeCompletenessMapper.toIssue(
                            carModel,
                            property,
                            ASSIGNMENT_MISSING,
                            "Для модели автомобиля отсутствует значение свойства"
                        )
                    );
                    continue;
                }

                if (property.getValueType() == CarPropertyValueType.NUMERIC) {
                    boolean hasNumericAssignment = assignments.stream().anyMatch(assignment ->
                        assignment.getNumericMin() != null && assignment.getNumericMax() != null
                    );
                    if (!hasNumericAssignment) {
                        issues.add(
                            knowledgeCompletenessMapper.toIssue(
                                carModel,
                                property,
                                NUMERIC_RANGE_MISSING,
                                "Для числового свойства не заполнен диапазон значений"
                            )
                        );
                    }
                }

                if (property.getValueType() == CarPropertyValueType.CATEGORICAL) {
                    boolean hasCategoricalAssignment = assignments.stream().anyMatch(assignment ->
                        assignment.getCategoricalValue() != null
                    );
                    if (!hasCategoricalAssignment) {
                        issues.add(
                            knowledgeCompletenessMapper.toIssue(
                                carModel,
                                property,
                                CATEGORICAL_VALUE_MISSING,
                                "Для категориального свойства не выбрано значение"
                            )
                        );
                    }
                }
            }
        }

        return new KnowledgeCompletenessCheckResponseDto()
            .setComplete(issues.isEmpty())
            .setIssuesCount(issues.size())
            .setIssues(issues);
    }

    private record ClassPropertyKey(
        Long carModelId,
        Long propertyId
    ) {

    }

}
