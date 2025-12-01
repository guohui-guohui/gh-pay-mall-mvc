package com.guohui.service.rpc;

import com.guohui.domain.vo.ProductVO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 23:56
 * @Version: v1.0.0
 * @Description: 商品服务模拟远程调用接口
 **/
@Service
public class ProductRPC {
    public ProductVO getProductById(String productId) {
        ProductVO productVO = new ProductVO();
        productVO.setProductId(productId);
        productVO.setProductName("商品" + productId);
        productVO.setProductDesc("商品" + productId + "描述");
        productVO.setPrice(new BigDecimal(0.99));
        return productVO;
    }
}
