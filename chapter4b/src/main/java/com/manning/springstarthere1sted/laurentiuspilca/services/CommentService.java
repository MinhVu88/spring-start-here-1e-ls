package com.manning.springstarthere1sted.laurentiuspilca.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.manning.springstarthere1sted.laurentiuspilca.models.Comment;
import com.manning.springstarthere1sted.laurentiuspilca.proxies.NotificationProxy;
import com.manning.springstarthere1sted.laurentiuspilca.repositories.CommentRepository;

@SuppressWarnings("unused")
// @Component
@Service
public class CommentService {
	private final CommentRepository commentRepo;
	private final NotificationProxy notificationProxy;
	
	@Autowired // optional if this's the only constructor in the class
	public CommentService(
		CommentRepository commentRepo, 
		@Qualifier("push") NotificationProxy notificationProxy
	) {
		this.commentRepo = commentRepo;
		this.notificationProxy = notificationProxy;
	}

	public void publishComment(Comment comment) {
		this.commentRepo.storeComment(comment);
		this.notificationProxy.sendNotification(comment);
	}
}
