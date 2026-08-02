package com.keiba.keiba_ai_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import com.keiba.keiba_ai_app.entity.Horse;
import com.keiba.keiba_ai_app.service.HorseService;

import org.springframework.http.ResponseEntity;




//馬情報を取得するController
@RestController
@RequestMapping("/api/horses")
public class HorseController {

    //馬情報を扱うService
    private final HorseService horseService;

    //コンストラクタインジェクション
    public HorseController(HorseService horseService) {
        this.horseService = horseService;
    }

    //全馬を取得する
    @GetMapping
    public List<Horse> findAll() {
        return horseService.findAll();
    }

    //馬名が完全一致する馬を取得する
    @GetMapping("/detail")
    public ResponseEntity<Horse> findByHorseName(
            @RequestParam("name") String name) {

        return horseService.findByHorseName(name)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //馬名を部分一致で検索する
    @GetMapping("/search")
    public List<Horse> searchByHorseName(
            @RequestParam("keyword") String keyword) {

        return horseService.searchByHorseName(keyword);
    }
}

