package com.manning.springstarthere1e.laurentiuspilca.repositories;

import com.manning.springstarthere1e.laurentiuspilca.models.Comment;

public class CommentRepoImpl implements CommentRepository {
	@Override
	public void storeComment(Comment comment) {
		System.out.println("storing comment: " + comment.getContent());
	}
}
