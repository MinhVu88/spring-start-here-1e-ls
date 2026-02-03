package com.manning.springstarthere1sted.laurentiuspilca;

import com.manning.springstarthere1sted.laurentiuspilca.models.Comment;
import com.manning.springstarthere1sted.laurentiuspilca.proxies.NotificationProxyImpl;
import com.manning.springstarthere1sted.laurentiuspilca.repositories.CommentRepoImpl;
import com.manning.springstarthere1sted.laurentiuspilca.services.CommentService;

public class Main {
	public static void main(String[] args) {
		var commentRepo = new CommentRepoImpl();
		var notificationProxy = new NotificationProxyImpl();

		var comment = new Comment("Elliot Alderson", "the world itself is just one big hoax");

		var commentService = new CommentService(commentRepo, notificationProxy);
		commentService.publishComment(comment);
	}
}