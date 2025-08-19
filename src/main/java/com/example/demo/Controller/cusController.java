package com.example.demo.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1")
public class cusController {

    @Autowired
    private SessionRegistry sessionRegistry;
    
    @GetMapping("/customer")
    public String getCustomer() {
        return "Customer data";
    }


    @GetMapping("/cum")
    public String index() {
        return "index cummer";
    }

    @GetMapping("/session")
    public ResponseEntity<?> getCustomerData() {

        String sessionId = "";

        User userObject = null;

        List<Object> sessions = sessionRegistry.getAllPrincipals();
        
        for (Object session : sessions) {
            if (session instanceof User) {
                userObject = (User) session;
            }

            List<SessionInformation> sessionInfo = sessionRegistry.getAllSessions(session, false);

            for (SessionInformation info : sessionInfo) {
                
                    sessionId = info.getSessionId();

            }
        }

        Map<String, Object> response = Map.of(
            "sessionId", sessionId,
            "user", userObject
        );

        return ResponseEntity.ok(response);
    }
}
