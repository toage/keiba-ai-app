package com.keiba.keiba_ai_app.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//馬マスタEntity
@Entity
@Table(name = "horse")
public class Horse {

    //血統登録番号（主キー）
    @Id
    @Column(name = "blood_registration_number")
    private String bloodRegistrationNumber;

    //馬名
    @Column(name = "horse_name")
    private String horseName;

    //性別
    @Column(name = "sex")
    private String sex;

    //生年月日
    @Column(name = "birth_date")
    private LocalDate birthDate;

    //父馬名
    @Column(name = "father_name")
    private String fatherName;

    //母馬名
    @Column(name = "mother_name")
    private String motherName;

    //父タイプ
    @Column(name = "father_type")
    private String fatherType;

    //母父タイプ
    @Column(name = "mother_father_type")
    private String motherFatherType;

    //毛色
    @Column(name = "coat_color")
    private String coatColor;

    //馬主
    @Column(name = "owner_name")
    private String ownerName;

    //生産者
    @Column(name = "breeder_name")
    private String breederName;

    //getter setter自動生成
    public String getBloodRegistrationNumber() {
        return bloodRegistrationNumber;
    }

    public void setBloodRegistrationNumber(String bloodRegistrationNumber) {
        this.bloodRegistrationNumber = bloodRegistrationNumber;
    }

    public String getHorseName() {
        return horseName;
    }

    public void setHorseName(String horseName) {
        this.horseName = horseName;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getFatherType() {
        return fatherType;
    }

    public void setFatherType(String fatherType) {
        this.fatherType = fatherType;
    }

    public String getMotherFatherType() {
        return motherFatherType;
    }

    public void setMotherFatherType(String motherFatherType) {
        this.motherFatherType = motherFatherType;
    }

    public String getCoatColor() {
        return coatColor;
    }

    public void setCoatColor(String coatColor) {
        this.coatColor = coatColor;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getBreederName() {
        return breederName;
    }

    public void setBreederName(String breederName) {
        this.breederName = breederName;
    }
}
