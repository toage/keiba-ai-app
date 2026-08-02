package com.keiba.keiba_ai_app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//競走クラスを管理するEntity
@Entity
//MySQLのclass_codeテーブルと対応する
@Table(name = "class_code")
public class ClassCode {

    //class_codeテーブルの主キー
    @Id
    @Column(name = "class_code", nullable = false, length = 20)
    private String classCode;

    //クラス名
    @Column(name = "class_name", length = 100)
    private String className;

    //JPAがEntityを作るために必要な引数なしコンストラクタ
    public ClassCode() {
    }

    //クラスコードとクラス名を指定して作成するコンストラクタ
    public ClassCode(String classCode, String className) {
        this.classCode = classCode;
        this.className = className;
    }

    //クラスコードを取得する
    public String getClassCode() {
        return classCode;
    }

    //クラスコードを設定する
    public void setClassCode(String classCode) {
        this.classCode = classCode;
    }

    //クラス名を取得する
    public String getClassName() {
        return className;
    }

    //クラス名を設定する
    public void setClassName(String className) {
        this.className = className;
    }
}
