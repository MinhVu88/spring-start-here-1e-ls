package com.manning.springstarthere1sted.laurentiuspilca.proxies;

import com.manning.springstarthere1sted.laurentiuspilca.models.Comment;

public class NotificationProxyImpl implements NotificationProxy {
	@Override
	public void sendNotification(Comment comment) {
		System.out.println(
			"notification(s) sent to " + comment.getAuthor() + 
			", based on his/her comment: " + comment.getContent()
		);
	}
}
