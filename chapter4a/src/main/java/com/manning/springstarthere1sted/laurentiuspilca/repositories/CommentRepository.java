package com.manning.springstarthere1sted.laurentiuspilca.repositories;

import com.manning.springstarthere1sted.laurentiuspilca.models.Comment;

public interface CommentRepository {
	void storeComment(Comment comment);
}
