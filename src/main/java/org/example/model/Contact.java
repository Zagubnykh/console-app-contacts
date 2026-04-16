package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Contact {
    private String fullName;
    private String phoneNumber;
    private String email;

    public String toFileString() {
        return fullName + ";" + phoneNumber + ";" + email;
    }
}
