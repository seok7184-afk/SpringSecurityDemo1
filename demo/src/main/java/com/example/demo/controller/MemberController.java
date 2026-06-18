package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import com.example.demo.model.Member;
@Controller
public class MemberController {

    private List<Member> members = List.of(
            new Member(1L, "카리나", "karina@naver.com", null),
            new Member(2L, "장원영", "wonyo@naver.com", null),
            new Member(3L, "홍길동", "honggd@naver.com", null),
            new Member(4L, "박길동", "parkgd@naver.com", null)
    );

    @GetMapping("/member/list") // 이상한 특수문자 제거!
    public String memberList(Model model){
        model.addAttribute("members", members);
        return "/member-list";
    }
}
