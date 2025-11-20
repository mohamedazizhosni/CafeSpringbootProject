package tn.esprit.withhassen.services;

import tn.esprit.withhassen.entities.CarteFidelite;

import java.util.List;

public interface ICarteFidelite {
    CarteFidelite addOrUpdate(CarteFidelite carteFidelite);
    void deleteCarteFidelite(Long id);
    CarteFidelite getCarteFidelite(Long id);
    List<CarteFidelite> getAllCarteFidelite();


}
