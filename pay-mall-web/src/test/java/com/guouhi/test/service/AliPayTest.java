package com.guouhi.test.service;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeRefundResponse;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/30 23:41
 * @Version: v1.0.0
 * @Description: TODO
 **/
@Slf4j
public class AliPayTest {

    // 「沙箱环境」应用ID - 您的APPID，收款账号既是你的APPID对应支付宝账号。获取地址；https://open.alipay.com/develop/sandbox/app
    public static String app_id = "9021000157696955";
    // 「沙箱环境」商户私钥，你的PKCS8格式RSA2私钥 -【秘钥工具】所创建的公户私钥
    public static String merchant_private_key = "MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQCYbIpy+QGQR2tGjkpQOfyaLiFRn+bcVF9vnUqAKGvjUQxLV1RmDs3tVCXP4vzZnHB5DCKdCaWgnXW30weO2Ptk3CopunEt/6Bim7cqiIdc6v1UBIIJnQdc/VnNDFH/nH2bhq50qFc5UorTyJI5uKWW+dpbN4Nbj24XAPzMTcCx89h6mlcI70tUaz1QcsneIiRvVwvgUNMCqS/3IEUFpvd9ZMVYihuOSyqH1yYTwfUn6Olwng3jeZjspGRl4qskzw4+Abr2rxpCuLV2gUtzf7S3j4tgkoTnGFmZYZFMxHJ8ezETYlpLKKeC2ejwAG2h6uqibRV1xPMhLG3Dc7B3bmrTAgMBAAECggEAZ4bpbnfkcPuhSFXi8aTBBnOom8kww5vnCmdaL7vEs6vb3txc7cjGY5kQ6acxuBhCaGUuqVzhCzuHtih2bLbB4VqMpLUGpIiIhhFfklsTHbBaChPZwu/ODYHi2ZuxohzHT7hli8S/IacHthr3/o6EogvoHKaS6MB9tNAt5BI3fGWnGtI2XdFjCXfmsozxAFixo++v6s2SllCBqMECUeSzxx5Qq20dOly8p9vm6uHbsq3c1tjwPRRYwrRRYGbX8QpJ8oD9t0/trmKOeS5DLFlotl0AyBpgKR4yb39uWZ6AW+0EGmgvjusXidOZco0uCiX8+alJDLhpsJmNo0fZgTJtEQKBgQDVEbLwKsYHPM2W2M46f4pCS/OR9Ir4BETlozjQiyXjZHO6OlpGnB2SJJsPTyZukH0pvsF5mLlj8XxR0KB21svf/QUXhRKXISItCQRFBDe/U6iSBGcC+Z+pUbjhlCDfjtSzvRYqhK/cUszjB+DCdl/3U+nO7XEJnLhq/OIFACQQGwKBgQC3IrWl0cq8SqtAL8pQIloa1EkhlLE05toS2FlJYslTedSPLr1l2UUpzS8/eclgTCEwLVEP6Bqk9gUz+cgFBQYFlUOm8cnwwG1VKGs5LdvQYJXh3y991fKABKi3ToOkz9cQP0wT2lsDALxMdHh8VLzqXxeAQygC7nrF1nB4QfXrqQKBgHbB1qpmLNn72dsqHEgerkEldCz10D9Modocj54s8IE9jANQYuDYQuMh5As0YoddoWWTHONZbHt4LYKsdcPHFPtTW3MwiJwTq6jOTcLqBuhtCJfaPFA8MfF9yz5wAaKZSZSk36XzLtHulKQ1z+CTegmwi7D6RvbEk0WOjaub2H3hAoGACOfcM4MfO8bZyxZH3Vu+S/20zLhBYdQ0GKSCuwndxnxvNMNOHIzTSzQaLxkKDO/G0WPyxDZCTXFVUXC9JFlZMJ5Qmua5Lkb9Sh3cEPzE6r43q7NByPnFgCo51igwSKx+xeB+H50Hvf6kKYekcE9inHchWnBpmrLkL4i9EWwLvHkCgYBUqOD2SNpFds677i9u+HJiJZl6ZnEA8eF183hUypL922AL5MbA83fEr4SkyJaw5wdNRqnb1GZU28VVcPt+7atjJlMb8JrJ4MdjUHCquVU7HesI9/oyh969yfCjLEEhBCfJN6ge6wuxK4b/Q5hXu7LRmdKmgkh90H/T41fcaH3NAA==";
    // 「沙箱环境」支付宝公钥 -【秘钥填写】后提供给你的支付宝公钥
    public static String alipay_public_key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAmGyKcvkBkEdrRo5KUDn8mi4hUZ/m3FRfb51KgChr41EMS1dUZg7N7VQlz+L82ZxweQwinQmloJ11t9MHjtj7ZNwqKbpxLf+gYpu3KoiHXOr9VASCCZ0HXP1ZzQxR/5x9m4audKhXOVKK08iSObillvnaWzeDW49uFwD8zE3AsfPYeppXCO9LVGs9UHLJ3iIkb1cL4FDTAqkv9yBFBab3fWTFWIobjksqh9cmE8H1J+jpcJ4N43mY7KRkZeKrJM8OPgG69q8aQri1doFLc3+0t4+LYJKE5xhZmWGRTMRyfHsxE2JaSyingtno8ABtoerqom0VdcTzISxtw3Owd25q0wIDAQAB";
    // 「沙箱环境」服务器异步通知回调地址
    public static String notify_url = "http://guohui.natapp1.cc/api/v1/alipay/alipay_notify_url";
    // 「沙箱环境」页面跳转同步通知页面路径 需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
    public static String return_url = "https://gaga.plus";
    // 「沙箱环境」
    public static String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
    // 签名方式
    public static String sign_type = "RSA2";
    // 字符编码格式
    public static String charset = "utf-8";

    private AlipayClient alipayClient;

    @Before
    public void init() {
        this.alipayClient = new DefaultAlipayClient(gatewayUrl,
                app_id,
                merchant_private_key,
                "json",
                charset,
                alipay_public_key,
                sign_type);
    }

    @Test
    public void test_aliPay_pageExecute() throws AlipayApiException {
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();  // 发送请求的 Request类
        request.setNotifyUrl(notify_url);
        request.setReturnUrl(return_url);

        JSONObject bizContent = new JSONObject();
        bizContent.put("out_trade_no", "xfg2024092709120003");  // 我们自己生成的订单编号
        bizContent.put("total_amount", "0.01"); // 订单的总金额
        bizContent.put("subject", "测试商品");   // 支付的名称
        bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");  // 固定配置
        request.setBizContent(bizContent.toString());

        String form = alipayClient.pageExecute(request).getBody();
        log.info("测试结果：{}", form);

        /**
         * 会生成一个form表单；
         * <form name="punchout_form" method="post" action="https://openapi-sandbox.dl.alipaydev.com/gateway.do?charset=utf-8&method=alipay.trade.page.pay&sign=CAAYYDIbvUNRDvY%2B%2BF5vghx2dL9wovodww8CK0%2FferNP1KtyXdytBVLdZKssaFJV%2B8QksVuKlU3qneWhWUuI7atLDgzpussJlJhxTMYQ3GpAfOP4PEBYQFE%2FORemzA2XPjEn88HU7esdJdUxCs602kiFoZO8nMac9iqN6P8deoGWYO4UAwE0RCV65PKeJTcy8mzhOTgkz7V018N9yIL0%2BEBf5iQJaP9tGXM4ODWwFRxJ4l1Egx46FNfjLAMzysy7D14LvTwBi5uDXV4Y%2Bp4VCnkxh3Jhkp%2BDP9SXx6Ay7QaoerxHA09kwYyLQrZ%2FdMZgoQ%2BxSEOgklIZtYj%2FLbfx1A%3D%3D&return_url=https%3A%2F%2Fgaga.plus&notify_url=http%3A%2F%2Fngrok.sscai.club%2Falipay%2FaliPayNotify_url&version=1.0&app_id=9021000132689924&sign_type=RSA2&timestamp=2023-12-13+11%3A36%3A29&alipay_sdk=alipay-sdk-java-4.38.157.ALL&format=json">
         * <input type="hidden" name="biz_content" value="{&quot;out_trade_no&quot;:&quot;100001001&quot;,&quot;total_amount&quot;:&quot;1.00&quot;,&quot;subject&quot;:&quot;测试&quot;,&quot;product_code&quot;:&quot;FAST_INSTANT_TRADE_PAY&quot;}">
         * <input type="submit" value="立即支付" style="display:none" >
         * </form>
         * <script>document.forms[0].submit();</script>
         */
    }

    /**
     * 查询订单
     */
    @Test
    public void test_alipay_certificateExecute() throws AlipayApiException {

        AlipayTradeQueryModel bizModel = new AlipayTradeQueryModel();
        bizModel.setOutTradeNo("xfg2024092709120001");

        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
        request.setBizModel(bizModel);

        String body = alipayClient.execute(request).getBody();
        log.info("测试结果：{}", body);
    }

    /**
     * 退款接口
     */
    @Test
    public void test_alipay_refund() throws AlipayApiException {
        AlipayTradeRefundRequest request =new AlipayTradeRefundRequest();
        AlipayTradeRefundModel refundModel =new AlipayTradeRefundModel();
        refundModel.setOutTradeNo("daniel82AAAA000032333361X03");
        refundModel.setRefundAmount("1.00");
        refundModel.setRefundReason("退款说明");
        request.setBizModel(refundModel);

        AlipayTradeRefundResponse execute = alipayClient.execute(request);
        log.info("测试结果：{}", execute.isSuccess());
    }

}