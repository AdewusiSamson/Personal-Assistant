package com.example.Personal_Assistant;

public class ContactDto {private String id;
    private String name;
    private String email;
    private String phone;
    private String address;

    public ContactDto(Contact contact){
        this.name=contact.getName();
        this.email=contact.getEmail();
        this.phone=contact.getPhone();
        this.address=contact.getAddress();
    }
}
