
package com.example.tpspringmono.services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.tpspringmono.dto.ProduitEvt;
import com.example.tpspringmono.repos.ProduitRepo;
import com.example.tpspringmono.entities.Produit;

@Service
public class RabbitService {

    @Autowired
    private ProduitRepo prodRepo;

    @RabbitListener(queues = "QU1")
    @Transactional
    public void update(ProduitEvt pevt) {
        Produit p = prodRepo.findById(pevt.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Produit introuvable : " + pevt.getId()));

        int nouvelleQte = p.getQuantite() - pevt.getQte();

        if (nouvelleQte < 0) {
            throw new RuntimeException(
                    "Quantité insuffisante pour le produit : " + pevt.getId());
        }

        p.setQuantite(nouvelleQte);
        prodRepo.save(p);
    }
}
