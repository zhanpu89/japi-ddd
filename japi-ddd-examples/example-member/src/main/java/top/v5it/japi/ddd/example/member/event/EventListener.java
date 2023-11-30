package top.v5it.japi.ddd.example.member.event;

import cn.hutool.core.util.NumberUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import top.v5it.japi.ddd.example.domain.event.OrderDTO;
import top.v5it.japi.ddd.example.domain.event.ProductReviewDTO;
import top.v5it.japi.ddd.example.member.entity.Member;
import top.v5it.japi.ddd.example.member.service.MemberService;

/**
 * @author zhanpu
 * @date 2023/11/17
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EventListener {

    public static final String TOPIC_ORDER_NAME = "example_order_event_topic";
    public static final String TOPIC_PRODUCT_REVIEW_NAME = "example_product_review_event_topic";
    private final MemberService memberService;

    @KafkaListener(topics = TOPIC_ORDER_NAME)
    public void orderEvent(ConsumerRecord<String, OrderDTO> record) {
        final OrderDTO value = record.value();
        log.info("收到消息：{}", value);
        final Member entity = memberService.searchById(value.getMember_id());
        final Integer oldPoints = entity.getTotal_points();
        final int points = NumberUtil.div(value.getTotal_amount(), 10).intValue();
        final Integer totalPoints = oldPoints + points;
        entity.setTotal_points(totalPoints);
        memberService.modify(entity);
        log.info("成功新增会员积分");
    }

    @KafkaListener(topics = TOPIC_PRODUCT_REVIEW_NAME)
    public void productReviewEvent(ConsumerRecord<String, ProductReviewDTO> record) {
        final ProductReviewDTO value = record.value();
        log.info("收到消息：{}", value);
        final Member entity = memberService.searchById(value.getMember_id());
        final Integer oldPoints = entity.getTotal_points();
        final int points = 5;
        final Integer totalPoints = oldPoints + points;
        entity.setTotal_points(totalPoints);
        memberService.modify(entity);
        log.info("成功新增会员积分");
    }
}
