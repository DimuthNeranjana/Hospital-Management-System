package com.smartcare.smartcare.converter;

import com.smartcare.smartcare.entity.WardName;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class WardNameConverter implements AttributeConverter<WardName, String> {

    @Override
    public String convertToDatabaseColumn(WardName attribute) {
        return attribute == null ? null : attribute.getDbValue();
    }

    @Override
    public WardName convertToEntityAttribute(String dbData) {
        return dbData == null ? null : WardName.fromDbValue(dbData);
    }
}

