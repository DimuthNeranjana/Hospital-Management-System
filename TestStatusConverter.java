package com.smartcare.smartcare.converter;

import com.smartcare.smartcare.entity.TestStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TestStatusConverter implements AttributeConverter<TestStatus, String> {

    @Override
    public String convertToDatabaseColumn(TestStatus attribute) {
        return attribute == null ? null : attribute.getDbValue();
    }

    @Override
    public TestStatus convertToEntityAttribute(String dbData) {
        return dbData == null ? null : TestStatus.fromDbValue(dbData);
    }
}

