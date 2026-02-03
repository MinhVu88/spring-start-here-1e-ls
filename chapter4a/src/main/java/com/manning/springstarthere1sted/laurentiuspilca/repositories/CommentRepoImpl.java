package com.manning.springstarthere1sted.laurentiuspilca.repositories;

import com.manning.springstarthere1sted.laurentiuspilca.models.Comment;

public class CommentRepoImpl implements CommentRepository {
	@Override
	public void storeComment(Comment comment) {
		System.out.println("storing comment: " + comment.getContent());
	}
}
