package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.model.Alien;

//public interface AlienRepo extends CrudRepository<Alien,Integer> {
//    List<Alien> findByTech(String tech);
//    List<Alien> findByAidGreaterThan(int aid);
//    List<Alien> findByAidLessThan(int aid);
//    @Query("from Alien a where a.tech =?1 order by a.aname")
//    List<Alien> findByTechSorted(String tech);
//    
//}
//Data in JSON Format
public interface AlienRepo extends JpaRepository<Alien,Integer>{
	
}