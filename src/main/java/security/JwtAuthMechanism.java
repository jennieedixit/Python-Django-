package security;

import ejbs.AuthService;
import ejbs.AuthServiceLocal;
import jakarta.inject.Inject;
import jakarta.security.enterprise.authentication.mechanism.http.HttpAuthenticationMechanism;
import jakarta.security.enterprise.authentication.mechanism.http.HttpMessageContext;
import jakarta.security.enterprise.CallerPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Cookie;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.HashSet;

@ApplicationScoped
public class JwtAuthMechanism implements HttpAuthenticationMechanism {

    @Inject
    private AuthServiceLocal authService;

    @Override
    public jakarta.security.enterprise.AuthenticationStatus validateRequest(HttpServletRequest request, HttpServletResponse response, HttpMessageContext httpMessageContext) {

        // 1) Try Authorization header
        String authHeader = request.getHeader("Authorization");
        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring("Bearer ".length()).trim();
        }

        // 2) Try cookie if header absent
        if (token == null) {
            jakarta.servlet.http.Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (jakarta.servlet.http.Cookie c : cookies) {
                    if ("AUTH_TOKEN".equals(c.getName())) {
                        token = c.getValue();
                        break;
                    }
                }
            }
        }

        if (token != null && JwtUtil.validateToken(token)) {
            String username = JwtUtil.getUsername(token);
            Set<String> roles = JwtUtil.getRoles(token);
            // convert to set of java.util.Set<String>
            Set<String> roleSet = new HashSet<>(roles);

            // tell container about login; this makes request.isUserInRole(...) and @RolesAllowed work
            CallerPrincipal principal = new CallerPrincipal(username);
            return httpMessageContext.notifyContainerAboutLogin(principal, roleSet);
        }

        // If token not present or invalid:
        // Do NOT force redirect for public endpoints. Return NOT_DONE so flow continues (some endpoints may be public).
        return httpMessageContext.doNothing();
    }
}