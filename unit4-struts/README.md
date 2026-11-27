# Unit 4: Struts 2 Application (Actions, Interceptors, Result Types)

## Aim
To develop a Struts 2 web application demonstrating **Actions**, **Interceptors**, and **Result Types**.

## Theory (Key Points)
- **Struts 2 MVC:** `StrutsPrepareAndExecuteFilter` acts as the Front Controller, routing requests through interceptors to an Action and then to a Result view.
- **Action:** A Java class (often extending `ActionSupport`) that handles business logic and returns a result string (`"success"`, `"error"`, etc.).
- **Interceptor:** Executes pre- and post-processing logic around an Action (e.g., logging, validation, auth) using `ActionInvocation.invoke()`.
- **Result Types:** Define how the response is rendered:
  - `dispatcher` (default): Server-side forward to a JSP.
  - `redirect`: Client-side HTTP 302 redirect to a URL.
  - (Others include `redirectAction`, `stream`, `chain`, `json`.)

## Procedure
1. Configure `StrutsPrepareAndExecuteFilter` in `WebContent/WEB-INF/web.xml`.
2. Create `LogInterceptor.java` extending `AbstractInterceptor` to log before and after `invocation.invoke()`.
3. Create `HelloAction.java` with a `name` property and `execute()` returning `"success"` or `"goRedirect"`.
4. Wire the interceptor stack, action, and `dispatcher` / `redirect` result types in `src/struts.xml`.
5. Deploy on Apache Tomcat (with Struts 2 core JARs in `WEB-INF/lib`) and open `http://localhost:8080/unit4-struts/index.jsp`.

## Example
- **Input `name=Aarav`:** `LogInterceptor` logs before/after → `HelloAction` returns `"success"` → `dispatcher` renders `success.jsp` (`Hello, Aarav!`).
- **Input `name=redirect`:** `HelloAction` returns `"goRedirect"` → `redirect` sends HTTP 302 back to `index.jsp`.

## Conclusion
A Struts 2 application was developed demonstrating request interception, action execution, and multiple result types (`dispatcher` and `redirect`).
