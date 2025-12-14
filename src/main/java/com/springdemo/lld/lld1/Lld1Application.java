package com.springdemo.lld.lld1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Lld1Application {

    public static void main(String[] args) {

        /*Student st = new Student();

        System.out.println(st);

        System.out.println("Name: " + st.name);
        System.out.println("Age: " + st.age);
        System.out.println("Batch: " + st.batch);
        System.out.println("Psp: " + st.psp);
        //System.out.println("Attendance: " + st.attendance);

        st.name = "Keerthi";
        st.age = 23;
        st.psp = 92.50;
        st.company = "Equitas";

        System.out.println("Student Name is" + st.name + "age is" + st.age);


        //SpringApplication.run(Lld1Application.class, args);*/



        Student st1 =new Student("Keerthi", 23, "LLD");

        System.out.println(st1.name);
        System.out.println(st1.age);
        System.out.println(st1.company);

    }

}
