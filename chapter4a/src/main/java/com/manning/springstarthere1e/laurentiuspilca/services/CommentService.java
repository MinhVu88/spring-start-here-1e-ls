package com.manning.springstarthere1e.laurentiuspilca.services;

import com.manning.springstarthere1e.laurentiuspilca.models.Comment;
import com.manning.springstarthere1e.laurentiuspilca.proxies.NotificationProxy;
import com.manning.springstarthere1e.laurentiuspilca.repositories.CommentRepository;

public class CommentService {
	private final CommentRepository commentRepo;
	private final NotificationProxy notificationProxy;
	
	public CommentService(
		CommentRepository commentRepo, 
		NotificationProxy notificationProxy
	) {
		this.commentRepo = commentRepo;
		this.notificationProxy = notificationProxy;
	}

	public void publishComment(Comment comment) {
		this.commentRepo.storeComment(comment);
		this.notificationProxy.sendNotification(comment);
	}
}
