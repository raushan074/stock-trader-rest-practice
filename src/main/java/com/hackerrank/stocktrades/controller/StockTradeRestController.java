package com.hackerrank.stocktrades.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.stocktrades.model.StockTrade;
import com.hackerrank.stocktrades.repository.StockTradeRepository;

@RestController
@RequestMapping("/trades")
public class StockTradeRestController {

     @Autowired
     private StockTradeRepository stockTradeRepository;

     @PostMapping
     public ResponseEntity<StockTrade>createStock(@RequestBody StockTrade stockTrade){
           
           return ResponseEntity.status(HttpStatus.CREATED).body(stockTradeRepository.save(stockTrade));
     }

     @GetMapping
     public ResponseEntity<List<StockTrade>>getAllTrade(){
          
        List<StockTrade>stockTrades=stockTradeRepository.findAll(Sort.by(Sort.Direction.ASC,"id"));

        return ResponseEntity.ok().body(stockTrades);
     }

     @GetMapping("/{id}")
     public ResponseEntity<StockTrade>getStockTradeById(@PathVariable ("id") Integer id){
           
           Optional<StockTrade>stockTrade=stockTradeRepository.findById(id);

           if(!stockTrade.isPresent()){
              return ResponseEntity.notFound().build();
           }
           else{
                return ResponseEntity.ok().body(stockTrade.get());
           }
     }

     




}
