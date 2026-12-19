package com.example.deadliner.data.local;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cached_ideas")
public class CachedIdea {
    @PrimaryKey public int id;
    @NonNull public String title = "";
}
