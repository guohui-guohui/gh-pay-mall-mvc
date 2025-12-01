package com.guohui.domain.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 23:32
 * @Version: v1.0.0
 * @Description: 购物车请求参数
 **/
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ShopCartReq {

    private String userId;

    private String productId;

}
