package com.example.midad.entity;

import androidx.room.Embedded;
import com.example.midad.entity.CollectionEntity;

public class CollectionWithCount {
    @Embedded
    public CollectionEntity collection;
    public int bookCount;
}