import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("userSession")
@jakarta.enterprise.context.SessionScoped
public class userSessions implements Serializable {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
    private List<String> roles;
    // getters/setters
}