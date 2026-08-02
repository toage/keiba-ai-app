package com.keiba.keiba_ai_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.keiba.keiba_ai_app.entity.ClassCode;

//クラスマスタRepository
public interface ClassCodeRepository
        extends JpaRepository<ClassCode, String> {

}