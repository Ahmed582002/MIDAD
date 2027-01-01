package com.example.midad.data;

import androidx.room.TypeConverter;
import com.example.midad.models.PlanStatus;

public class Converters {
    @TypeConverter
    public static String fromPlanStatus(PlanStatus status) {
        return status == null ? null : status.name();
    }

    @TypeConverter
    public static PlanStatus toPlanStatus(String value) {
        if (value == null) return PlanStatus.WILL_READ;
        try {
            return PlanStatus.valueOf(value);
        } catch (IllegalArgumentException e) {
            return PlanStatus.WILL_READ;
        }
    }
}