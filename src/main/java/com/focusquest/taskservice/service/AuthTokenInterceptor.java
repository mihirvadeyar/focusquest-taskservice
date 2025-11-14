package com.focusquest.taskservice.service;

import com.focusquest.taskservice.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.security.PublicKey;
import java.util.List;
import java.util.Map;

@Component
public class AuthTokenInterceptor implements HandlerInterceptor {

    @Autowired
    private PublicKeyService publicKeyService;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String token = request.getHeader("Auth-Token");
        PublicKey publicKey = publicKeyService.getPublicKey();
        if (token == null || !JwtUtil.validate(token, publicKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or missing token");
            return false; // stop processing the request
        }

        // Extract email & role (depending on how you sign)
        String email = JwtUtil.extractEmail(token, publicKey);
        List<String> roles = JwtUtil.extractRoles(token, publicKey);

        // Attach to request for downstream use
        request.setAttribute("userEmail", email);
        request.setAttribute("userRoles", roles);
        return true; // token is valid, continue
    }

}