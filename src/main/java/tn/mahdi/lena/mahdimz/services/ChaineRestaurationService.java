package tn.mahdi.lena.mahdimz.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.mahdi.lena.mahdimz.Entity.ChaineRestauration;
import tn.mahdi.lena.mahdimz.Entity.Restaurant;
import tn.mahdi.lena.mahdimz.repository.ChaineRestaurationRepository;
import tn.mahdi.lena.mahdimz.repository.RestaurantRepository;

import java.util.List;

@Service
public class ChaineRestaurationService implements IChaineRestaurationService {

    private final ChaineRestaurationRepository chaineRestaurationRepository;
    private final RestaurantRepository restaurantRepository;
    private static final Logger LOGGER = LoggerFactory.getLogger(ChaineRestaurationService.class);

    public ChaineRestaurationService(ChaineRestaurationRepository chaineRestaurationRepository,
                                     RestaurantRepository restaurantRepository) {
        this.chaineRestaurationRepository = chaineRestaurationRepository;
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    public List<ChaineRestauration> retrieveAllChaines() {
        return chaineRestaurationRepository.findAll();
    }

    @Override
    public ChaineRestauration addChaine(ChaineRestauration chaineRestauration) {
        return chaineRestaurationRepository.save(chaineRestauration);
    }

    @Override
    public ChaineRestauration updateChaine(ChaineRestauration chaineRestauration) {
        return chaineRestaurationRepository.save(chaineRestauration);
    }

    @Override
    public ChaineRestauration retrieveChaine(Long idChaine) {
        return chaineRestaurationRepository.findById(idChaine).orElse(null);
    }

    @Override
    public void removeChaine(Long idChaine) {
        chaineRestaurationRepository.deleteById(idChaine);
    }

    @Override
    @Transactional
    public Restaurant affecterRestaurantAChaineRestauration(String nomRestaurant, String libelleChaine) {
        Restaurant restaurant = restaurantRepository.findByNom(nomRestaurant).orElse(null);
        if (restaurant == null) {
            return null;
        }

        // findByLibelle now returns a list (there may be duplicates in test DB)
        java.util.List<ChaineRestauration> chaines = chaineRestaurationRepository.findByLibelle(libelleChaine);
        if (chaines == null || chaines.isEmpty()) {
            return null; // chain not found
        }

        if (chaines.size() > 1) {
            LOGGER.warn("Multiple ChaineRestauration found for libelle='{}'. Choosing the first one. Count={}", libelleChaine, chaines.size());
        }

        ChaineRestauration chaine = chaines.get(0);

        // set both sides for consistency (parent = ChaineRestauration)
        restaurant.setChaineRestauration(chaine);

        // ensure restaurants collection is initialized and managed within transaction
        chaine.getRestaurants().add(restaurant);

        // saving the parent will persist the association (cascade = ALL)
        chaineRestaurationRepository.save(chaine);

        return restaurant;
    }
}
