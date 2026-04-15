package com.restaurant.it210session08bai1.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    
    @NotBlank(message = "Tên nguoif nhafn không dduowcj ddeoo trwoong")
    private String receiverName;
    
    @NotBlank(message = "Ddïa chï chi tieets không dduowcj ddeoo trwoong")
    private String detailedAddress;

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }
}

//1. code hien tại chỉ check if(address == null || address.isEmpty())
//    neu gap " " thi isEmpty khong check duoc
//2 Không chặn được request từ Postman gây lỗi 500 Nguyên nhân:
//Validation viết thủ công trong Controller (if-else)
//Không có cơ chế validate chuẩn ở Backend