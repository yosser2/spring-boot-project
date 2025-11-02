package com.example.bibliotheque.iservices;

import com.example.bibliotheque.entities.Member;
import java.util.List;

public interface IMemberService {
    Member createMember(Member member);
    List<Member> getAllMembers();
    Member getMemberById(Long id);
    Member updateMemberById(Long id, Member member);
    String deleteMemberById(Long id);
}
