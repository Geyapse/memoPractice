package com.example.memopractice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.memopractice.entity.Memo;

public interface MemoRepository extends JpaRepository<Memo,Long> {

}
