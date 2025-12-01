package com.guohui.domain.res;

import lombok.Data;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 22:31
 * @Version: v1.0.0
 * @Description: 微信二维码响应结果
 **/
@Data
public class WeixinQrCodeRes {

    private String ticket;
    private Long expire_seconds;
    private String url;

}
