package com.hotelmanagement.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/spring/*")
public class AuthenticationFilter implements Filter {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session =
                httpRequest.getSession(false);
        System.out.println(
                "URI = "
                        + httpRequest.getRequestURI()
        );

        System.out.println(
                "SESSION = "
                        + session
        );

        if(session != null){

            System.out.println(
                    "SESSION ROLE = "
                            + session.getAttribute("role")
            );

            System.out.println(
                    "loggedInUser = "
                            + session.getAttribute("loggedInUser")
            );
        }
        String uri =
                httpRequest.getRequestURI();

        if (
                uri.contains("/spring/login")
                        ||
                        uri.contains("/spring/register")
                        ||
                        uri.contains("/spring/logout")
        ) {

            chain.doFilter(request, response);

            return;
        }

        boolean loggedIn =
                session != null
                        &&
                        session.getAttribute(
                                "loggedInUser"
                        ) != null;

        if (!loggedIn) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath()
                            +
                            "/errors/403.jsp"
            );

            return;
        }

        String role =
                session.getAttribute(
                        "role"
                ).toString();
        System.out.println(
                "ADMIN CHECK EXECUTED"
        );
        if (
                uri.contains("/admin/")
                        &&
                        !role.equals("ADMIN")
        ) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath()
                            +
                            "/errors/403.jsp"
            );

            return;
        }
        if (
                uri.contains("/customer/")
                        &&
                        !(role.equals("CUSTOMER")
                                || role.equals("ADMIN"))
        ) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath()
                            +
                            "/errors/403.jsp"
            );

            return;
        }
        if (
                uri.contains("/reception/")
                        &&
                        !role.equals("RECEPTIONIST")
        ) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath()
                            +
                            "/errors/403.jsp"
            );

            return;
        }

        chain.doFilter(request, response);

    }
    }
