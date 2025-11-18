package com.example.memopractice.dto;

import java.time.LocalDateTime;

import com.example.memopractice.entity.Memo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemoResponseDto {
	private Long id;
	private String title;
	private String content;
	private LocalDateTime createdAt;
	private LocalDateTime modifiedAt;

	public MemoResponseDto(Memo memo) {
		this.id = memo.getId();
		this.title = memo.getTitle();
		this.content = memo.getContent();
		this.createdAt = memo.getCreatedAt();
		this.modifiedAt = memo.getModifiedAt();
	}
}
