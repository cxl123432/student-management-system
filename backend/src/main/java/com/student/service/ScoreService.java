package com.student.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.student.entity.Score;

public interface ScoreService extends IService<Score> {

    IPage<Score> getScorePage(Integer pageNum, Integer pageSize);

}
