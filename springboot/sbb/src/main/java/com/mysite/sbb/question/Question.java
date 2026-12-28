package com.mysite.sbb.question;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.CreatedDate;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.user.SiteUser;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Question {
    
// @GeneratedValue: 저장시 고유번호를 자동생성
// GenerationType.IDENTITY: 데이터베이스가 해당 속성만 순차적으로 번호증가
// GenerationType.SEQUENCE: 데이터베이스의 시퀀스 사용
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

// @Column 어노테이션에 붙는 변수
// name: 매핑할 컬럼 이름 지정 
// nullable: false로 설정하면 NOT NULL 제약조건이 적용
// unique: true로 설정하면 unique 제약 조건이 적용
// length: 문자열 타입의 컬럼 길이 설정.
    @Column(length = 200)
    private String subject;

//mysql / postareSQL 같은경우는 TEXT를 사용해도 괜찮다 오라클같은경우는 CLOB를 사용하자
    //@Column(columnDefinition = "CLOB")
    @Column(length = 200)
    private String content;

    @CreatedDate
    private LocalDateTime createDate;

    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    private List<Answer> answerList;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;

    @ManyToMany
    Set<SiteUser> voter;
}
