package tn.mahdi.lena.mahdimz.services;

import org.springframework.stereotype.Service;
import tn.mahdi.lena.mahdimz.Entity.Client;
import tn.mahdi.lena.mahdimz.Entity.Commande;
import tn.mahdi.lena.mahdimz.repository.ClientRepository;
import tn.mahdi.lena.mahdimz.repository.CommandeRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
public class CommandeService implements ICommandeService {

    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;

    public CommandeService(CommandeRepository commandeRepository, ClientRepository clientRepository) {
        this.commandeRepository = commandeRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public List<Commande> retrieveAllCommandes() {
        return commandeRepository.findAll();
    }

    @Override
    public Commande addCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public Commande updateCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public Commande retrieveCommande(Long idCommande) {
        return commandeRepository.findById(idCommande).orElse(null);
    }

    @Override
    public void removeCommande(Long idCommande) {
        commandeRepository.deleteById(idCommande);
    }

    @Override
    public List<Commande> findCommandesByClientId(Long clientId) {
        Client client = clientRepository.findById(clientId).orElse(null);
        if (client == null) return Collections.emptyList();
        return commandeRepository.findByClient(client);
    }

    @Override
    public List<Commande> findByClientAndDateRange(Long clientId, LocalDate start, LocalDate end) {
        Client client = clientRepository.findById(clientId).orElse(null);
        if (client == null) return Collections.emptyList();
        return commandeRepository.findByClientAndDateCommandeBetween(client, start, end);
    }

    @Override
    public List<Commande> findTopRatedCommandesInDateRange(LocalDate start, LocalDate end) {
        return commandeRepository.findByDateCommandeBetweenOrderByNoteDesc(start, end);
    }
}

