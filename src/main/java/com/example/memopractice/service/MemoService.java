package com.example.memopractice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.memopractice.Repository.MemoRepository;
import com.example.memopractice.dto.MemoRequestDto;
import com.example.memopractice.dto.MemoResponseDto;
import com.example.memopractice.entity.Memo;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MemoService {
	private final MemoRepository memoRepository;

	// 메모 생성
	@Transactional
	public MemoResponseDto createMemo(MemoRequestDto memoRequestDto) {
		Memo memo = new Memo(memoRequestDto.getTitle(), memoRequestDto.getContent());
		Memo saved = memoRepository.save(memo);
		return new MemoResponseDto(saved);
	}

	// 메모 전체 조회
	public List<MemoResponseDto> getAllMemos() {
		return memoRepository.findAll().stream().map(MemoResponseDto::new).collect(Collectors.toList());
	}

	// 메모 단건 조회
	public MemoResponseDto getMemo(Long id) {
		Memo memo = memoRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("해당 메모 없음"));
		return new MemoResponseDto(memo);
	}

	// 메모 수정
	@Transactional
	public MemoResponseDto updateMemo(Long id, MemoRequestDto memoRequestDto) {
		Memo memo = memoRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("해당 메모 없음"));
		memo.update(memoRequestDto);
		memoRepository.save(memo);
		return new MemoResponseDto(memo);
	}

	// 메모 삭제
	public void deleteMemo(Long id) {
		memoRepository.deleteById(id);
	}
}
