package org.example.springdatarest;

import org.example.springdatarest.enums.Genre;
import org.example.springdatarest.model.Centre;
import org.example.springdatarest.model.Etudiant;
import org.example.springdatarest.repositories.CentreRepository;
import org.example.springdatarest.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataBasicApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataBasicApplication.class, args);
    }

    @Autowired
    EtudiantRepository etudiantRepository;
    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {
        Etudiant et1 = Etudiant.builder()
                .nom("alami")
                .prenom("lina")
                .genre(Genre.Femme)
                .build();
        etudiantRepository.save(et1);

        Etudiant et2 = Etudiant.builder()
                .nom("sara")
                .prenom("azouzi")
                .genre(Genre.Femme)
                .build();
        etudiantRepository.save(et2);

        Etudiant et3 = Etudiant.builder()
                .nom("kassimy")
                .prenom("hanane")
                .genre(Genre.Femme)
                .build();
        etudiantRepository.save(et3);

        Centre c1 = Centre.builder()
                .nom("Centre Fes")
                .adresse("Fes")
                .build();
        centreRepository.save(c1);

        Centre c2 = Centre.builder()
                .nom("Centre Eljadida")
                .adresse("Eljadida")
                .build();
        centreRepository.save(c2);
    }
}
