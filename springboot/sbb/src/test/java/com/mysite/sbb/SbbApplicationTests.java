package com.mysite.sbb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.answer.AnswerRepository;
import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionRepository;

import jakarta.transaction.Transactional;

@SpringBootTest
class SbbApplicationTests {

	@Autowired
	private QuestionRepository questionRepository;

	@Autowired
	private AnswerRepository answerRepository;

	@Transactional
	@Test
	void testJpa() {
		// Question q1 = new Question();
		// q1.setSubject("sbb가 무엇인가요?");
		// q1.setContent("sbb에 대해서 알고 싶습니다.");
		// q1.setCreateDate(LocalDateTime.now());
		// this.questionRepository.save(q1);

		// Question q2 = new Question();
		// q2.setSubject("스프링 부트 모델 질문 입니다.");
		// q2.setContent("id는 자동으로 생성되나요?");
		// q2.setCreateDate(LocalDateTime.now());
		// this.questionRepository.save(q2);

		// Question q3 = new Question();
		// q3.setSubject("miso가 무엇인가요?");
		// q3.setContent("miso에 대해서 알고 싶습니다.");
		// q3.setCreateDate(LocalDateTime.now());
		// this.questionRepository.save(q3);


		// List<Question> all = this.questionRepository.findAll();
		// assertEquals(5, all.size());

		// Question q = all.get(0);
		// assertEquals("sbb가 무엇인가요?", q.getSubject());
		// Optional<Question> oq = this.questionRepository.findById(1);
		// if(oq.isPresent()){
		// 	Question q = oq.get();
		// 	assertEquals("sbb가 무엇인가요?", q.getSubject());
		// 	System.out.println("검증 성공 - 조회된 제목: "+q.getSubject());
		// }

		// Question q = this.questionRepository.findBySubject("sbb가 무엇인가요?");
		// assertEquals(1, q.getId());
		
		// Question q = this.questionRepository.findBySubjectAndContent("sbb가 무엇인가요?", "sbb에 대해서 알고 싶습니다.");
		// assertEquals(1, q.getId());

		// List<Question> qList = this.questionRepository.findBySubjectLike("sbb%");
		// Question q = qList.get(0);
		// assertEquals("sbb가 무엇인가요?", q.getSubject());
		
		Optional<Question> oq = this.questionRepository.findById(3);
		assertTrue(oq.isPresent());
		Question q = oq.get();
		q.setContent("콘텐츠 변경");
		this.questionRepository.save(q);

		// assertEquals(4, this.questionRepository.count());
		// Optional<Question> oq = this.questionRepository.findById(4);
		// assertTrue(oq.isPresent());
		// Question q= oq.get();
		// this.questionRepository.delete(q);
		// assertEquals(3, this.questionRepository.count());
		
		// Optional<Question> oq = this.questionRepository.findById(3);
		// assertTrue(oq.isPresent());
		// Question q = oq.get();

		Answer a = new Answer();
		a.setContent("네 자동으로 생성됩니다.");
		a.setQuestion(q);
		a.setCreateDate(LocalDateTime.now());
		this.answerRepository.save(a);
		
		// Optional<Answer> oa = this.answerRepository.findById(1);
		// assertTrue(oa.isPresent());
		// Answer a = oa.get();
		// assertEquals(3, a.getQuestion().getId());

		// Optional<Question> oq = this.questionRepository.findById(3);
		// assertTrue(oq.isPresent());
		// Question q = oq.get();
		
		List<Answer> answerList = q.getAnswerList();

		assertEquals(1, answerList.size());
		assertEquals("네 자동으로 생성됩니다.", answerList.get(0).getContent());
		

	}

}
