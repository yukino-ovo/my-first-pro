package Server;

import jakarta.annotation.Resource;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.support.MessageBuilder;

import java.util.Locale;

public class DelayMessageService {
    @Resource
    private RocketMQTemplate rocketMQTemplate;
    public void sendDelayMsg(String topic,String msg,long delayMs){
        //直接支持了自定义时间的延迟消息发送。底层基于时间轮算法
        rocketMQTemplate.syncSendDelayTimeMills(
                topic,
                MessageBuilder.withPayload(msg).build(),
                delayMs
        );
    }
}
