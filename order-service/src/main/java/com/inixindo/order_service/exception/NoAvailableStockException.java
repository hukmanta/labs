package com.inixindo.order_service.exception;

public class NoAvailableStockException extends RuntimeException{

 public NoAvailableStockException(){
    super("Transaction error, stock tidak tersedia!");
 }

}
