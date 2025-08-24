package com.crm.services;

import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class CommonService {

    public String constructStringObject(Object stringObject, String returnValue) {
        return stringObject == null ? returnValue : stringObject.toString();
    }

    public UUID constructUUIDObject(Object uuidObject) {
        return uuidObject == null ? null : UUID.fromString(uuidObject.toString());
    }

    public LocalDateTime constructLocalDateTimeObject(Object localDateTimeObject) {
        return localDateTimeObject == null ? null : Timestamp.valueOf(localDateTimeObject.toString()).toLocalDateTime();
    }

    public Timestamp constructTimestampObject(Object timestampObject) {
        return timestampObject == null ? null : Timestamp.valueOf(timestampObject.toString());
    }
}
