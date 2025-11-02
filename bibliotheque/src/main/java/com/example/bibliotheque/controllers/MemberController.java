package com.example.bibliotheque.controllers;

import com.example.bibliotheque.entities.Member;
import com.example.bibliotheque.iservices.IMemberService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@AllArgsConstructor
public class MemberController {
    private final IMemberService memberService;

    @GetMapping("/all")
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/get/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }

    @PostMapping("/create")
    public Member createMember(@RequestBody Member member) {
        return memberService.createMember(member);
    }

    @PutMapping("/update/{id}")
    public Member updateMemberById(@PathVariable Long id, @RequestBody Member member) {
        return memberService.updateMemberById(id, member);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMemberById(@PathVariable Long id) {
        return memberService.deleteMemberById(id);
    }
}
