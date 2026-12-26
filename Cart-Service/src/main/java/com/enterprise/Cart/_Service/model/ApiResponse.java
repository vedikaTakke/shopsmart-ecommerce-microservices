package com.enterprise.Cart._Service.model;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse <T>{
   private int status;
   private String message;
   private T data;

}
