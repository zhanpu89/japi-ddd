package top.v5it.japi.ddd.example.points.service;

import top.v5it.japi.ddd.example.points.entity.PointsRecord;

import java.util.List;

/**
 * @author zhanpu
 * @date 2023/11/8
 */
public interface PointsRecordService {

    String SERVICE_NAME = "pointsRecordService";

    void add(PointsRecord entity);

    List<PointsRecord> searchAllByMemberId(Long memberId);
}
