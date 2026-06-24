package com.example.minicommerce.order.client;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.example.minicommerce.order.Exception.ProductException;
import com.example.minicommerce.order.dto.PembelianRequest;
import com.example.minicommerce.order.dto.ProductResponse;
import org.springframework.web.client.HttpClientErrorException;

import com.example.minicommerce.order.dto.CancelRequest;
import com.example.minicommerce.order.Exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;


@Component
public class ProductClient {

    private String CatalogBaseUri = "http://localhost:8081/api/products";

    private String PembelianUri = "http://localhost:8081/api/products/dibeli";

    private RestClient restClient;

    private ObjectMapper objectMapper;
    
    public ProductClient(RestClient restClient,ObjectMapper objectMapper){
        this.restClient = restClient;
        this.objectMapper = objectMapper;
    }

    public ProductResponse createOrder(UUID productId,Integer jumlahDibeli,Double dibayar){
        
        try {
            ProductResponse product = restClient.post()
                .uri(CatalogBaseUri + "/dibeli")
                .body(new PembelianRequest(
                    productId,
                    jumlahDibeli,
                    dibayar
                ))
                .retrieve()
                .body(ProductResponse.class);

            return product;
        } catch (HttpClientErrorException e) {
                try {

                    ErrorResponse error = objectMapper.readValue(e.getResponseBodyAsString(),ErrorResponse.class);

                    throw new ProductException(error);

                } catch (JsonProcessingException ex) {
                    throw new ProductException(
                            new ErrorResponse(e.getStatusCode().value(),"Terjadi kesalahan saat membaca response error")
                        );
                }
        }
        
    }

    public ProductResponse restoreStock(UUID productId,Integer jumlahDiCancel){
        try {
            ProductResponse product = restClient.patch()
                .uri(CatalogBaseUri + "/{id}/stock/tambah", productId)
                .body(new CancelRequest(
                    productId,
                    jumlahDiCancel
                )) 
                .retrieve()
                .body(ProductResponse.class);

            return product;
        } catch (HttpClientErrorException e) {
                try {

                    ErrorResponse error = objectMapper.readValue(e.getResponseBodyAsString(),ErrorResponse.class);

                    throw new ProductException(error);

                } catch (JsonProcessingException ex) {
                    throw new ProductException(
                            new ErrorResponse(e.getStatusCode().value(),"Terjadi kesalahan saat membaca response error")
                        );
                }
        }
    }

    
}