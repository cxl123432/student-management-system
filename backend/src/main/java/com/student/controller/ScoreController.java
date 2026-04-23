package com.student.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.student.common.Result;
import com.student.entity.Score;
import com.student.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/score")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @GetMapping("/list")
    public Result<IPage<Score>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        IPage<Score> page = scoreService.getScorePage(pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<Score> getById(@PathVariable Long id) {
        return Result.success(scoreService.getById(id));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Score score) {
        scoreService.save(score);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Score score) {
        scoreService.updateById(score);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        scoreService.removeById(id);
        return Result.success();
    }

}
