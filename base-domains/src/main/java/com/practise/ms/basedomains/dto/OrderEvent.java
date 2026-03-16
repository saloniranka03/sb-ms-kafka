package com.practise.ms.basedomains.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//we will use this class to use to transfer the data
//b/w Producer and Consumer using Apache Kafka
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private String orderEventMsg;
    private String orderEventStatus;
    private Order order;
}
