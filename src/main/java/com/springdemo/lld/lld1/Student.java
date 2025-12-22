package com.springdemo.lld.lld1;

public class Student {

    public String name;
    int age;
    double psp;     
    String batch;
    String company;

   public Student( String name, int age, String batch){

       this.name =name;
       this.age = age;
       this.company = batch;

   }

  Student( Student st)
   {
       this.name = st.name;
       this.age = st.age;
       this.company = st.company;

   }




}
