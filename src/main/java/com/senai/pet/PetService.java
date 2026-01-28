package com.senai.pet;

import com.senai.pet.repository.PetRepository;
import org.springframework.stereotype.Service;



@Service
public class PetService  {

    private PetRepository petRepository;

    public petService (PetRepository petRepository) {
        this.petRepository = petRepository;

    }

    public petDTO mostrar(){


    }
}
