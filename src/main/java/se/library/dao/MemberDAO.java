package se.library.dao;

import se.library.model.Member;

import java.util.List;

public interface MemberDAO {

    Member create(Member member);

    Member findById(int id);

    boolean update(Member member, int id);

    boolean delete(int id);

    List<Member> findAll();

    List<Member> findByName(String name);
}

