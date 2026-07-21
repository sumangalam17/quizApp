package com.sumangalam.quizApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sumangalam.quizApp.Entity.Question;
import com.sumangalam.quizApp.Entity.QuestionWrapper;
import com.sumangalam.quizApp.Entity.Quiz;
import com.sumangalam.quizApp.Entity.QuizResponse;
import com.sumangalam.quizApp.dao.QuestionDao;
import com.sumangalam.quizApp.dao.QuizDao;

@Service
public class QuizService {

    @Autowired
    QuestionDao questionDao;

    @Autowired
    QuizDao quizDao;

    public ResponseEntity<String> createQuiz(String category, Integer noQues, String title) {
        Quiz quiz = new Quiz();
        List<Question> questions = questionDao.getRandomQuestionByCategory(category,noQues,title);
        quiz.setQuestions(questions);
        quiz.setTitle(title);
        quizDao.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(Integer id) {
        Quiz quiz = quizDao.getById(id);
        List<Question> questionFromDb = quiz.getQuestions();
        List<QuestionWrapper> questionForUser = new ArrayList<>();
        for(Question ques: questionFromDb){
            QuestionWrapper q = new QuestionWrapper(ques.getId(),ques.getQuestionTitle(),ques.getOption1(),ques.getOption2(),ques.getOption3(),ques.getOption4());
            questionForUser.add(q);
        }
        return new ResponseEntity<>(questionForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> submitQuiz(Integer id, List<QuizResponse> response) {
        Integer score = 0;
        for(QuizResponse r : response){
            String rightAnswer = questionDao.getById(r.getId()).getRightAnswer();
            if(rightAnswer.equals(r.getAnswer())) score++;
        }
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
    
}
