package tn.mahdi.lena.mahdimz.services;

import tn.mahdi.lena.mahdimz.Entity.ChaineRestauration;

import java.util.List;

public interface IChaineRestaurationService {

    List<ChaineRestauration> retrieveAllChaines();
    ChaineRestauration addChaine(ChaineRestauration chaineRestauration);
    ChaineRestauration updateChaine(ChaineRestauration chaineRestauration);
    ChaineRestauration retrieveChaine(Long idChaine);
    void removeChaine(Long idChaine);
    // Advanced service: affect a restaurant to a chain by names
    tn.mahdi.lena.mahdimz.Entity.Restaurant affecterRestaurantAChaineRestauration(String nomRestaurant, String libelleChaine);
}
