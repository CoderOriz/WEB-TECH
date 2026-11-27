package com.example;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

public class LogInterceptor extends AbstractInterceptor {
    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        System.out.println("[LogInterceptor] Before: " + invocation.getProxy().getActionName());
        String result = invocation.invoke();
        System.out.println("[LogInterceptor] After -> result: " + result);
        return result;
    }
}
