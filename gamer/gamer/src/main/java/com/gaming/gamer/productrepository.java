package com.gaming.gamer;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface productrepository extends MongoRepository<product, String> {
	
}