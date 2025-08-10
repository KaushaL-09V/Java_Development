package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App
{
    public static void main( String[] args ) throws JsonProcessingException {
        Student student = new Student();

        student.setCity("Delhi");
        student.setName("Kaushal");
        student.setCourse("MERN");


        System.out.println(student);

        System.out.println("-------------------------------");
        ObjectMapper objectMapper=new ObjectMapper();
        String str1 = objectMapper.writeValueAsString(student);
        System.out.println(str1);

    }
}
