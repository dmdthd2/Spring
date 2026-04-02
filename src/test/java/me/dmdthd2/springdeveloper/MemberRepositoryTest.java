package me.dmdthd2.springdeveloper;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest //레파지토리 애너테이션, @Transactional 이게 들어가있대 자동롤백
public class MemberRepositoryTest {
    @Autowired //의존성 주입받을 때 하는 거래
    MemberRepository memberRepository;

    @Sql("/insert-members.sql")
    @Test
    void getAllMembers(){
        //given(준비)
        //when(실행)
       List<Member> member= memberRepository.findAll();//select * from member;
        //then(검증)
        assertThat(member.size()).isEqualTo(3);
    }
    @Sql("/insert-members.sql")
    @Test
    void getMemberById(){
        //given(준비)

        //when(실행)
        Member members=memberRepository.findById(2L).get();
        //then(검증)
        assertThat(members.getName()).isEqualTo("B");
    }

    @Sql("/insert-members.sql")
    @Test
    void getMemberByName(){
        //given(준비)

        //when(실행)
        Member member =memberRepository.findByName("C").get();

        //then(검증)
        assertThat(member.getId()).isEqualTo(3);

    }
    @DisplayName("레코드 삽입 테스트")
    @Test
    @Transactional
    void saveMember(){
        //given
        Member m = new Member("dmdthd2");

        //when:레코드 삽입 테스트
        Member saveMember= memberRepository.save(m);

        //1. Member 객체 m에 primary key인 id가 없으면 : insert into member(name) values(dmdthd2)
        //2. Member 객체 m에 primary key가 이미 있으면 update member set name= 'dmdthd2' where id=1
        // save 메서드가 성공하면 삽입된 또는 update된 레코드를 Member 객체로 반환
        //3. return new Member(부여된 id,'dmdthd2)
        //then


        //Optional<Member>
        assertThat(saveMember.getId()).isNotNull();

//밑에 5줄을 한번에! assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("dmdthd2");

        // MemberRepository의 findById() 메서드는
        // 1. select * from member where id = :id
        // 2. return new Optional<Member>(1L, "dmdthd2");
        Long id = saveMember.getId();
        Optional<Member> result= memberRepository.findById(id);
        // 1. select * from member where id = :id
        Member member =result.get();
        String name= member.getName();
        assertThat(name).isEqualTo("dmdthd2");


    }
    @DisplayName("2개의 레코드를 한 번에 삽입하는 테스트")
    @Test
    void saveMembers(){
        //given
        List<Member> members = List.of(new Member("김금송"),new Member("김동송"));

        //when
        memberRepository.saveAll(members);

        //then
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    @Sql("/insert-members.sql")
    @DisplayName("레코드 삭제 테스트")
    @Test
    void deleteAll(){
        //given
        //when
        memberRepository.deleteAll();
        //then
        assertThat(memberRepository.findAll().size()).isZero();
    }

    @Sql("/insert-members.sql")
    @DisplayName("update 테스트")
    @Test
    void update(){
        //given
        Member member = memberRepository.findById(2L).get();
        //when
        member.changeName("dmdthd2");

        //then
        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("dmdthd2"); //문제 낼 거 같음 ㅋㅋ
    }

}


