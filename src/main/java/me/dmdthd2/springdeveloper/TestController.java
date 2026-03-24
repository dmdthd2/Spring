package me.dmdthd2.springdeveloper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController// 컨트롤러+리스폰스바디 시험에 낸대!!
//모든 메소드가 데이터를 리턴한다
//Controller 기본적으로 메소드를 리턴하는 것이 HTML파일이름이다
public class TestController {
    @Autowired
  private TestService testService;

    @GetMapping("/test")
    public ResponseEntity<List<Member>> getAllMembers(){
    return ResponseEntity.ok(testService.getAllMembers());

    }
    @PostMapping("/test")

    public ResponseEntity<Member> createMember(@RequestBody Member member){
        return ResponseEntity.ok(testService.saveMember(member));
    }
    @GetMapping("/test2")
    public String getTest(){
        return "Hello World";
    }
}


