package com.keiba.keiba_ai_app.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "race_entry")
public class RaceEntry {

    /** エントリーID（主キー） */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "entry_id")
    private Long entryId;

    /** レース */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "race_id")
    private Race race;

    /** 馬 */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "blood_registration_number")
    private Horse horse;

    /** 人気 */
    @Column(name = "popular_rank")
    private Integer popularRank;

    /** 単勝オッズ */
    @Column(name = "win_odds")
    private BigDecimal winOdds;

    /** 馬番 */
    @Column(name = "horse_number")
    private Integer horseNumber;

    /** 騎手 */
    @Column(name = "jockey")
    private String jockey;

    /** 枠番 */
    @Column(name = "frame_number")
    private Integer frameNumber;

    /** 斤量 */
    @Column(name = "carried_weight")
    private BigDecimal carriedWeight;

    /** ブリンカー */
    @Column(name = "blinker")
    private String blinker;

    /** 確定着順 */
    @Column(name = "result_rank")
    private Integer resultRank;

    /** 入線着順 */
    @Column(name = "finish_rank")
    private Integer finishRank;

    /** 異常コード */
    @Column(name = "abnormal_code")
    private String abnormalCode;

    /** 走破タイム */
    @Column(name = "running_time")
    private BigDecimal runningTime;

    /** 1角順位 */
    @Column(name = "corner1_rank")
    private Integer corner1Rank;

    /** 2角順位 */
    @Column(name = "corner2_rank")
    private Integer corner2Rank;

    /** 3角順位 */
    @Column(name = "corner3_rank")
    private Integer corner3Rank;

    /** 4角順位 */
    @Column(name = "corner4_rank")
    private Integer corner4Rank;

    /** 脚質 */
    @Column(name = "running_style")
    private String runningStyle;

    /** 上がり3F */
    @Column(name = "last_3f_time")
    private BigDecimal last3fTime;

    /** 上がり3F順位 */
    @Column(name = "last_3f_rank")
    private Integer last3fRank;

    /** Ave-3F */
    @Column(name = "ave_3f")
    private BigDecimal ave3f;

    /** PCI */
    @Column(name = "pci")
    private BigDecimal pci;

    /** -3F差 */
    @Column(name = "diff_3f")
    private BigDecimal diff3f;

    /** 馬体重 */
    @Column(name = "horse_weight")
    private Integer horseWeight;

    /** 増減 */
    @Column(name = "weight_diff")
    private Integer weightDiff;

    /** 調教師 */
    @Column(name = "trainer")
    private String trainer;

    /** 賞金 */
    @Column(name = "prize_money")
    private Long prizeMoney;

    //getter setter自動生成
    public RaceEntry() {
    }

    public Long getEntryId() {
        return entryId;
    }

    public void setEntryId(Long entryId) {
        this.entryId = entryId;
    }

    public Race getRace() {
        return race;
    }

    public void setRace(Race race) {
        this.race = race;
    }

    public Horse getHorse() {
        return horse;
    }

    public void setHorse(Horse horse) {
        this.horse = horse;
    }

    public Integer getPopularRank() {
        return popularRank;
    }

    public void setPopularRank(Integer popularRank) {
        this.popularRank = popularRank;
    }

    public BigDecimal getWinOdds() {
        return winOdds;
    }

    public void setWinOdds(BigDecimal winOdds) {
        this.winOdds = winOdds;
    }

    public Integer getHorseNumber() {
        return horseNumber;
    }

    public void setHorseNumber(Integer horseNumber) {
        this.horseNumber = horseNumber;
    }

    public String getJockey() {
        return jockey;
    }

    public void setJockey(String jockey) {
        this.jockey = jockey;
    }

    public Integer getFrameNumber() {
        return frameNumber;
    }

    public void setFrameNumber(Integer frameNumber) {
        this.frameNumber = frameNumber;
    }

    public BigDecimal getCarriedWeight() {
        return carriedWeight;
    }

    public void setCarriedWeight(BigDecimal carriedWeight) {
        this.carriedWeight = carriedWeight;
    }

    public String getBlinker() {
        return blinker;
    }

    public void setBlinker(String blinker) {
        this.blinker = blinker;
    }

    public Integer getResultRank() {
        return resultRank;
    }

    public void setResultRank(Integer resultRank) {
        this.resultRank = resultRank;
    }

    public Integer getFinishRank() {
        return finishRank;
    }

    public void setFinishRank(Integer finishRank) {
        this.finishRank = finishRank;
    }

    public String getAbnormalCode() {
        return abnormalCode;
    }

    public void setAbnormalCode(String abnormalCode) {
        this.abnormalCode = abnormalCode;
    }

    public BigDecimal getRunningTime() {
        return runningTime;
    }

    public void setRunningTime(BigDecimal runningTime) {
        this.runningTime = runningTime;
    }

    public Integer getCorner1Rank() {
        return corner1Rank;
    }

    public void setCorner1Rank(Integer corner1Rank) {
        this.corner1Rank = corner1Rank;
    }

    public Integer getCorner2Rank() {
        return corner2Rank;
    }

    public void setCorner2Rank(Integer corner2Rank) {
        this.corner2Rank = corner2Rank;
    }

    public Integer getCorner3Rank() {
        return corner3Rank;
    }

    public void setCorner3Rank(Integer corner3Rank) {
        this.corner3Rank = corner3Rank;
    }

    public Integer getCorner4Rank() {
        return corner4Rank;
    }

    public void setCorner4Rank(Integer corner4Rank) {
        this.corner4Rank = corner4Rank;
    }

    public String getRunningStyle() {
        return runningStyle;
    }

    public void setRunningStyle(String runningStyle) {
        this.runningStyle = runningStyle;
    }

    public BigDecimal getLast3fTime() {
        return last3fTime;
    }

    public void setLast3fTime(BigDecimal last3fTime) {
        this.last3fTime = last3fTime;
    }

    public Integer getLast3fRank() {
        return last3fRank;
    }

    public void setLast3fRank(Integer last3fRank) {
        this.last3fRank = last3fRank;
    }

    public BigDecimal getAve3f() {
        return ave3f;
    }

    public void setAve3f(BigDecimal ave3f) {
        this.ave3f = ave3f;
    }

    public BigDecimal getPci() {
        return pci;
    }

    public void setPci(BigDecimal pci) {
        this.pci = pci;
    }

    public BigDecimal getDiff3f() {
        return diff3f;
    }

    public void setDiff3f(BigDecimal diff3f) {
        this.diff3f = diff3f;
    }

    public Integer getHorseWeight() {
        return horseWeight;
    }

    public void setHorseWeight(Integer horseWeight) {
        this.horseWeight = horseWeight;
    }

    public Integer getWeightDiff() {
        return weightDiff;
    }

    public void setWeightDiff(Integer weightDiff) {
        this.weightDiff = weightDiff;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public Long getPrizeMoney() {
        return prizeMoney;
    }

    public void setPrizeMoney(Long prizeMoney) {
        this.prizeMoney = prizeMoney;
    }

    // ★ Eclipse / STSなら
    // Source → Generate Getters and Setters
    // を使ってGetter・Setterを自動生成してください。
}

