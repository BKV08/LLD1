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

       //System.out.println(st.name);


        Student s =new Student("keerthi", 23, "LLD1");


        System.out.println(s.name);
        System.out.println(s.age);
        System.out.println(s.company);

        //System.out.println(@833);

        Student stcopy = new Student(s);
        System.out.println(stcopy.name);
        System.out.println(stcopy.age);
        System.out.println(stcopy.company);



    }

}
