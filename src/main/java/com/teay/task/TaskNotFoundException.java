package com.teay.task;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Task doesn't exist")
public class TaskNotFoundException extends RuntimeException {
}
