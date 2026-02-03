package com.manning.springstarthere1sted.laurentiuspilca.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manning.springstarthere1sted.laurentiuspilca.repositories.CommentRepository0;

@Service
public class CommentService1 {
	@Autowired
	private CommentRepository0 commentRepo;

	public CommentRepository0 getCommentRepo() {
		return this.commentRepo;
	}
}
