package in.jatint4r.springbootcrudoperations.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

//@Component
public class AuthorizeInterceptor implements HandlerInterceptor {
    @Override
    public  boolean preHandle(HttpServletRequest request,
                              HttpServletResponse response,
                              Object handler)
            throws Exception {
       String token = request.getHeader("token");
       if(token==null || !token.equals("12345")) {
           response.setStatus(400);
           response.getWriter().write("token is not Valid");
           return false;
       }
        return true;
    }
}
