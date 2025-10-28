package com.example.coursemanagement.model;

import jakarta.persistence.*;
import lombok.Data;

public enum CourseType {
    OBLIGATOIRE,
    OPTIONNEL,
    TRANSVERSAL
}