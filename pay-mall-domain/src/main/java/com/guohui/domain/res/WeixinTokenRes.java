package com.guohui.domain.res;

import lombok.Data;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 22:23
 * @Version: v1.0.0
 * @Description: 微信获取access_token响应结果
 **/
@Data
public class WeixinTokenRes {
    private String access_token;
    private String expires_in;
    private String errcode;
    private String errmsg;
}
