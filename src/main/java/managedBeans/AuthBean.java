package managedBeans;

import ejbs.AuthService;
import ejbs.AuthServiceLocal;
import entities.User;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import security.JwtUtil;
import java.util.Set;

@Named("authBean")
@RequestScoped
public class AuthBean {

    @EJB
    private AuthServiceLocal authService;

    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    private String password;
    private String message;

    public String login() {
    User u = authService.validate(username, password);
    if (u == null) {
        message = "Invalid username or password";
        return null; // stay on login page
    }

    // get roles from DB
    Set<String> roles = authService.findRolesByUsername(username);

    // generate JWT
    String token = JwtUtil.generateToken(username, roles);

    // set cookie (no FacesContext.responseComplete())
    FacesContext faces = FacesContext.getCurrentInstance();
    HttpServletResponse response = (HttpServletResponse) faces.getExternalContext().getResponse();
    Cookie cookie = new Cookie("AUTH_TOKEN", token);
    cookie.setPath(faces.getExternalContext().getRequestContextPath().isEmpty() ? "/" :
                   faces.getExternalContext().getRequestContextPath());
    cookie.setHttpOnly(true);
    cookie.setMaxAge(60 * 60 * 4); // 4 hours
    // cookie.setSecure(true); // enable when using HTTPS
    response.addCookie(cookie);

    // Decide redirect based on role
    if (roles.contains("admin")) {
        return "adminBooks?faces-redirect=true";   // admin landing page (change to your admin page)
    } else {
        return "books?faces-redirect=true";         // normal user landing page
    }
}
    public String logout() {
        FacesContext faces = FacesContext.getCurrentInstance();
        HttpServletResponse response = (HttpServletResponse) faces.getExternalContext().getResponse();
        Cookie cookie = new Cookie("AUTH_TOKEN", "");
        cookie.setPath(faces.getExternalContext().getRequestContextPath());
        cookie.setMaxAge(0);
        response.addCookie(cookie);
        faces.getExternalContext().invalidateSession();
        return "/login?faces-redirect=true";
    }

    // getters/setters for username/password/message
}