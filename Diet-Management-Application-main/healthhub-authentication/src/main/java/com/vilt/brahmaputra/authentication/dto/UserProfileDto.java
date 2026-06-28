
package com.vilt.brahmaputra.authentication.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.Pattern;

public class UserProfileDto {

    private Long id;
    private Integer age;
    private BigDecimal height_cm;
    private BigDecimal weight_kg;

    @Pattern(
        regexp = "^(A|B|AB|O)[+-]$",
        message = "Blood type must be one of: A+, A-, B+, B-, O+, O-, AB+, AB-"
    )
    private String blood_type;

    private String health_goals_text;

    public UserProfileDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public BigDecimal getHeight_cm() {
        return height_cm;
    }

    public void setHeight_cm(BigDecimal height_cm) {
        this.height_cm = height_cm;
    }

    public BigDecimal getWeight_kg() {
        return weight_kg;
    }

    public void setWeight_kg(BigDecimal weight_kg) {
        this.weight_kg = weight_kg;
    }

    public String getBlood_type() {
        return blood_type;
    }

    public void setBlood_type(String blood_type) {
        this.blood_type = blood_type;
    }

    public String getHealth_goals_text() {
        return health_goals_text;
    }

    public void setHealth_goals_text(String health_goals_text) {
        this.health_goals_text = health_goals_text;
    }
}
