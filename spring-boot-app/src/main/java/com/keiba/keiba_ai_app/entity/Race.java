package com.keiba.keiba_ai_app.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

//レース情報を管理するEntity。
@Entity
//MySQLのraceテーブルと対応する
@Table(name = "race")
public class Race {

    //DB管理用のレースID 主キー
    @Id
    //レースIDは自動採番
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "race_id")
    private Long raceId;

    //レース開催日
    @Column(name = "race_date", nullable = false)
    private LocalDate raceDate;

    //開催場所
    @Column(name = "place_name", nullable = false, length = 20)
    private String placeName;

    //レース番号
    @Column(name = "race_number", nullable = false)
    private Integer raceNumber;

    //レース距離
    @Column(name = "distance")
    private Integer distance;

    //芝・ダートの区分
    @Column(name = "track_type", length = 20)
    private String trackType;

    //天候
    @Column(name = "weather", length = 20)
    private String weather;

    //馬場状態
    @Column(name = "ground_condition", length = 20)
    private String groundCondition;

    //略レース名
    @Column(name = "short_race_name", length = 100)
    private String shortRaceName;

    //レース名
    @Column(name = "race_name", length = 200)
    private String raceName;

    //raceテーブルのclass_codeは、class_codeテーブルを外部キー参照している
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_code")
    private ClassCode classCode;

    //元CSVの旧レースID。元データとの照合用として保持する
    @Column(name = "old_race_id", length = 50)
    private String oldRaceId;

    //元CSVの新レースID。元データとの照合用として保持する。
    @Column(name = "new_race_id", length = 50)
    private String newRaceId;

    //出走頭数
    @Column(name = "horse_count")
    private Integer horseCount;

    //コーナー回数
    @Column(name = "corner_count")
    private Integer cornerCount;

    //RPCI
    @Column(name = "rpci", precision = 8, scale = 3)
    private BigDecimal rpci;

    //PCI3
    @Column(name = "pci3", precision = 8, scale = 3)
    private BigDecimal pci3;

    //コース区分
    @Column(name = "course_category", length = 20)
    private String courseCategory;

    //フルゲート頭数
    @Column(name = "full_gate_count")
    private Integer fullGateCount;

    //JPAがEntityを作るために必要な引数なしコンストラクタ
    public Race() {
    }

    //getter setter自動生成
    public Long getRaceId() {
        return raceId;
    }

    public void setRaceId(Long raceId) {
        this.raceId = raceId;
    }

    public LocalDate getRaceDate() {
        return raceDate;
    }

    public void setRaceDate(LocalDate raceDate) {
        this.raceDate = raceDate;
    }

    public String getPlaceName() {
        return placeName;
    }

    public void setPlaceName(String placeName) {
        this.placeName = placeName;
    }

    public Integer getRaceNumber() {
        return raceNumber;
    }

    public void setRaceNumber(Integer raceNumber) {
        this.raceNumber = raceNumber;
    }

    public Integer getDistance() {
        return distance;
    }

    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    public String getTrackType() {
        return trackType;
    }

    public void setTrackType(String trackType) {
        this.trackType = trackType;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public String getGroundCondition() {
        return groundCondition;
    }

    public void setGroundCondition(String groundCondition) {
        this.groundCondition = groundCondition;
    }

    public String getShortRaceName() {
        return shortRaceName;
    }

    public void setShortRaceName(String shortRaceName) {
        this.shortRaceName = shortRaceName;
    }

    public String getRaceName() {
        return raceName;
    }

    public void setRaceName(String raceName) {
        this.raceName = raceName;
    }

    public ClassCode getClassCode() {
        return classCode;
    }

    public void setClassCode(ClassCode classCode) {
        this.classCode = classCode;
    }

    public String getOldRaceId() {
        return oldRaceId;
    }

    public void setOldRaceId(String oldRaceId) {
        this.oldRaceId = oldRaceId;
    }

    public String getNewRaceId() {
        return newRaceId;
    }

    public void setNewRaceId(String newRaceId) {
        this.newRaceId = newRaceId;
    }

    public Integer getHorseCount() {
        return horseCount;
    }

    public void setHorseCount(Integer horseCount) {
        this.horseCount = horseCount;
    }

    public Integer getCornerCount() {
        return cornerCount;
    }

    public void setCornerCount(Integer cornerCount) {
        this.cornerCount = cornerCount;
    }

    public BigDecimal getRpci() {
        return rpci;
    }

    public void setRpci(BigDecimal rpci) {
        this.rpci = rpci;
    }

    public BigDecimal getPci3() {
        return pci3;
    }

    public void setPci3(BigDecimal pci3) {
        this.pci3 = pci3;
    }

    public String getCourseCategory() {
        return courseCategory;
    }

    public void setCourseCategory(String courseCategory) {
        this.courseCategory = courseCategory;
    }

    public Integer getFullGateCount() {
        return fullGateCount;
    }

    public void setFullGateCount(Integer fullGateCount) {
        this.fullGateCount = fullGateCount;
    }
}

