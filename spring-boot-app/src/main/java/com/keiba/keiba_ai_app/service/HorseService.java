package com.keiba.keiba_ai_app.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.keiba.keiba_ai_app.entity.Horse;
import com.keiba.keiba_ai_app.repository.HorseRepository;
import java.util.Optional;

//馬情報を扱うService。
@Service
public class HorseService {

    //馬マスタを操作するRepository
    private final HorseRepository horseRepository;

    //コンストラクタインジェクション
    public HorseService(HorseRepository horseRepository) {
        this.horseRepository = horseRepository;
    }

    //全馬を取得する
    public List<Horse> findAll() {
        return horseRepository.findAll();
    }

    // 指定した馬名がDBに存在するか確認する
    public boolean existsByHorseName(String horseName) {
        return horseRepository.findFirstByHorseNameOrderByBirthDateDesc(horseName).isPresent();
    }
    
    //馬名が完全一致する馬を取得する
    public Optional<Horse> findByHorseName(String horseName) {
        return horseRepository.findFirstByHorseNameOrderByBirthDateDesc(horseName);
    }

    //馬名の一部から候補を検索する
    public List<Horse> searchByHorseName(String keyword) {
        return horseRepository
                .findByHorseNameContainingIgnoreCase(keyword);
    }


}
