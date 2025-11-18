package com.example.memopractice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.memopractice.Repository.MemoRepository;
import com.example.memopractice.dto.MemoRequestDto;
import com.example.memopractice.dto.MemoResponseDto;
import com.example.memopractice.service.MemoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/memo")
public class MemoController {

	private final MemoService memoService;

	@PostMapping
	public MemoResponseDto createMemo(@RequestBody @Valid MemoRequestDto memoRequestDto) {
		return memoService.createMemo(memoRequestDto);
	}

	@GetMapping
	public List<MemoResponseDto> findAllMemo() {
		return memoService.getAllMemos();
	}

	@GetMapping("/{id}")
	public MemoResponseDto findMemoById(@PathVariable Long id) {
		return memoService.getMemo(id);
	}

	@PutMapping("/{id}")
	public MemoResponseDto updateMemo(@PathVariable Long id, @RequestBody MemoRequestDto memoRequestDto) {
		return memoService.updateMemo(id, memoRequestDto);
	}

	@DeleteMapping("/{id}")
	public void deleteMemo(@PathVariable Long id) {
		memoService.deleteMemo(id);

	}

}
