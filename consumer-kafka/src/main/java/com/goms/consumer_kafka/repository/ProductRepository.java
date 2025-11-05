/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.goms.consumer_kafka.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.goms.consumer_kafka.entity.Product;

/**
 *
 * @author mateusgomes
 */
public interface ProductRepository extends JpaRepository<Product, Long>{

}
