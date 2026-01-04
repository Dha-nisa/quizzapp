package com.dhanisa.quizzapp.dao;

import com.dhanisa.quizzapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer>{


}
