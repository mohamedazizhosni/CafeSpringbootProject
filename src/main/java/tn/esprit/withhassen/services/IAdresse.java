package tn.esprit.withhassen.services;

import org.springframework.data.auditing.config.AuditingBeanDefinitionRegistrarSupport;
import tn.esprit.withhassen.entities.Adresse;

import java.util.List;

public interface IAdresse {
    Adresse addOrUpdateAdresse(Adresse adresse);
    void deleteAdresse(Long id);
    List<Adresse> getAllAdresse();
    Adresse getAdresse(Long id);
}
