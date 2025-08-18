package com.produit.produit.controller;

import com.produit.produit.model.Produit;
import com.produit.produit.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/produits")
@RequiredArgsConstructor

public class ProduitCotroller {
    private final  ProduitService produitService;
    @GetMapping("/Hello")
    public String hello(){
       return "hello";
    }
    /* @GetMapping("/sel")
     public  void ma(){
         System.out.println("sal");
     }*/
    @GetMapping("/affichage")
    public List<Produit> getAllProduit(){
        return produitService.getAllProduit();

    }

    @PostMapping
    public Produit creationProduit(@RequestBody Produit produit){
        return produitService.creationProduit(produit);
    }

    @GetMapping("{id}")
    public Produit getProduitById(@PathVariable long id){
        return produitService.getProduitById(id);
    }

    @DeleteMapping("{id}")
    public  String supprimer(@PathVariable long id ){
        return produitService.supprimer(id);
    }

    @PutMapping("{id}")
    public Produit modifier(@PathVariable long id,@RequestBody  Produit produit ){

        return produitService.modifier(id,produit);

    }

}
