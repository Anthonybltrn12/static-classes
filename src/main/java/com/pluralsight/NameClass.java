package com.pluralsight;

public class NameClass {

    private NameClass(){}

    public static String format(String firstName, String lastName){
        return lastName + ", " + firstName;
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix){
        StringBuilder result = new StringBuilder();
        result.append(lastName).append(", ");

        if(!prefix.isEmpty()){
            result.append(prefix).append(" ");
        }

        result.append(firstName);
        if(!middleName.isEmpty()){
            result.append(" ").append(middleName);
        }
        if(!suffix.isEmpty()){
            result.append(", ").append(suffix);
        }
        return result.toString();
    }
}
