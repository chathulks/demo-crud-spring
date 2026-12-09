package edu.eshop.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Customer {

    private Integer id;
    private String name;
    private String mobile;
    private String address;
    private String gender;

}
