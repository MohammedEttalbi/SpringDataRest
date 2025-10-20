package com.springdatarest;

import com.springdatarest.enums.Genre;
import com.springdatarest.model.Centre;
import com.springdatarest.model.Etudiant;
import com.springdatarest.repository.CenterRepository;
import com.springdatarest.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class SpringDataRestApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataRestApplication.class, args);
    }

    @Autowired
    EtudiantRepository etudiantRepository;
    @Autowired
    CenterRepository centerRepository;
    @Override
    public void run(String... args) throws Exception {
        Centre centre1 = Centre.builder()
                .Nom_centre("centre")
                .adresse("adresse")
                .build();
        centerRepository.save(centre1);


        Etudiant etudiant1 = Etudiant.builder()
                .nom("etudiant1")
                .prenom("etu1")
                .genre(Genre.Homme)
                .centre(centre1)
                .build();

        Etudiant etudiant2 = Etudiant.builder()
                .nom("etudiant2")
                .prenom("etu2")
                .genre(Genre.Homme)
                .centre(centre1)
                .build();

        Etudiant etudiant3 = Etudiant.builder()
                .nom("etudiant3")
                .prenom("etu3")
                .genre(Genre.Homme)
                .centre(centre1)
                .build();

        etudiantRepository.saveAll(List.of(etudiant1, etudiant2, etudiant3));


        centre1.setEtudiants(List.of(etudiant1, etudiant2, etudiant3));
        centerRepository.save(centre1);


    }
}
