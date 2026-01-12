package managedBeans;

import ejbs.AuthService;
import ejbs.AuthServiceLocal;
import entities.User;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("registerBean")
@RequestScoped
public class RegisterBean {

    @EJB
    private AuthServiceLocal authService;

    private String username;
    private String password;

    public AuthServiceLocal getAuthService() {
        return authService;
    }

    public void setAuthService(AuthServiceLocal authService) {
        this.authService = authService;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    private String email;
    private String message;

    public String register() {
        User existing = authService.validate(username, password); // naive check - you may check only username
        // better: check by username existence
        if (authService.findRolesByUsername(username) != null && !authService.findRolesByUsername(username).isEmpty()) {
            message = "User exists";
            return null;
        }
        authService.register(username, password, email);
        message = "Registered. You may login.";
        return "/login?faces-redirect=true";
    }
    // getters/setters
}