package com.produit.produit.service;

import com.produit.produit.model.Produit;
import com.produit.produit.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor



public class ProduitService {
    private final ProduitRepository produitRepository;




    public  List<Produit> getAllProduit() {
        return produitRepository.findAll();
    }

    public Produit creationProduit(Produit produit){
        return produitRepository.save(produit);
    }
    public  Produit getProduitById(long Id) {
        Optional<Produit>optionalProduit=produitRepository.findById(Id);
        if (optionalProduit.isEmpty()){
            throw  new RuntimeException("le produit n'existe pas");
        }
        else{
            return optionalProduit.get();

        }
    }

    public String supprimer(long id) {
        Optional<Produit>optionalProduit=produitRepository.findById(id);
        if (optionalProduit.isEmpty()){
            throw  new RuntimeException("le produit n'existe pas pour etre supprimer");
        }
        else{
            produitRepository.delete(optionalProduit.get());


            return "Supprime avec succes";

        }

    }


    public Produit modifier(long id, Produit produit) {
        Optional<Produit>optionalProduit=produitRepository.findById(id);
        if (optionalProduit.isEmpty()){
            throw  new RuntimeException("le produit n'existe pas pour etre modifie");
        }
        else{

            produit=optionalProduit.get();
            produit.setNom(produit.getNom());
            produit.setPrix(produit.getPrix());
            produitRepository.save(produit);
            return produit;
        }






    }
}

