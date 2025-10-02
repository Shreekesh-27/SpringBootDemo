package com.shreekesh.SpringBootDemo.repo;

import com.shreekesh.SpringBootDemo.model.Laptop;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {
    public void save(Laptop lap){
        System.out.println("Save in Database");
    }
}
