package tn.esprit.withhassen.controllers;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.withhassen.entities.CarteFidelite;
import tn.esprit.withhassen.services.CarteFideliteService;

import java.util.List;

@RestController
@RequestMapping
@AllArgsConstructor


public class CarteFideliteController {
    final CarteFideliteService carteFideliteService;
    @PostMapping("/add")
    public CarteFidelite addOrUpdateCarteFidelite(@RequestBody CarteFidelite carteFidelite) {
        return carteFideliteService.addOrUpdate(carteFidelite);

    }
    @GetMapping("/getallcartefidelite")
    public List<CarteFidelite> getAllCarteFidelite() {
        return carteFideliteService.getAllCarteFidelite();
    }
    @GetMapping("getonecartefidelite/{id}")
    public CarteFidelite getCarteFidelite(@PathVariable Long id) {
        return carteFideliteService.getCarteFidelite(id);
    }
    @DeleteMapping
    void deleteCarteFidelite(@PathVariable Long id) {
        carteFideliteService.deleteCarteFidelite(id);
    }


}
