package tn.esprit.withhassen.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.withhassen.entities.CarteFidelite;
import tn.esprit.withhassen.repositories.CarteFideliteRepository;

import java.util.List;

@AllArgsConstructor
@Service
public class CarteFideliteService implements ICarteFidelite {
    final CarteFideliteRepository carteFideliteRepository;
    @Override
    public CarteFidelite addOrUpdate(CarteFidelite carteFidelite){
        return carteFideliteRepository.save(carteFidelite);
    }
    @Override
    public void deleteCarteFidelite(Long id){
        carteFideliteRepository.deleteById(id);
    }

    @Override
    public CarteFidelite getCarteFidelite(Long id) {
        return carteFideliteRepository.findById(id).get();
    }

    @Override
    public List<CarteFidelite> getAllCarteFidelite() {
        return carteFideliteRepository.findAll();
    }


}
