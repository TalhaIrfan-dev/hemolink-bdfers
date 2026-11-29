package com.hemolink.bdfers.integration;

import com.hemolink.bdfers.config.SecurityConfig;
import com.hemolink.bdfers.controller.AdminController;
import com.hemolink.bdfers.enums.RequestAdminStatus;
import com.hemolink.bdfers.service.AdminService;
import com.hemolink.bdfers.service.DashboardService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** CI-03: actual security filter chain and controller in a small MVC context. */
@SpringJUnitConfig(SecurityIntegrationTest.TestConfig.class)
@WebAppConfiguration
class SecurityIntegrationTest {
    private static final String URL = "/admin/blood-requests/1/review";
    @Autowired WebApplicationContext context;
    @Autowired AdminService adminService;
    @Autowired DashboardService dashboardService;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        reset(adminService, dashboardService);
        mvc = MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build();
    }

    @Test
    void adminCanReachReviewController() throws Exception {
        mvc.perform(post(URL).with(user("admin@example.test").roles("ADMIN")).with(csrf())
                        .param("decision", "APPROVED"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/blood-requests/1"))
                .andExpect(flash().attribute("successMessage", "Blood request approved."));
        verify(adminService).reviewBloodRequest(1L, RequestAdminStatus.APPROVED, null, "admin@example.test");
    }

    @Test
    void regularUserCannotReachReviewController() throws Exception {
        mvc.perform(post(URL).with(user("user@example.test").roles("USER")).with(csrf())
                        .param("decision", "APPROVED"))
                .andExpect(status().isForbidden());
        verifyNoInteractions(adminService, dashboardService);
    }

    @Test
    void unauthenticatedRequestRedirectsToLogin() throws Exception {
        mvc.perform(post(URL).with(csrf()).param("decision", "APPROVED"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
        verifyNoInteractions(adminService, dashboardService);
    }

    @Configuration
    @EnableWebMvc
    @EnableWebSecurity
    @Import(SecurityConfig.class)
    static class TestConfig {
        @Bean AdminService adminService() { return mock(AdminService.class); }
        @Bean DashboardService dashboardService() { return mock(DashboardService.class); }
        @Bean AdminController adminController(AdminService admin, DashboardService dashboard) {
            return new AdminController(admin, dashboard);
        }
        // Test-only authentication fixture. No application users or database loaded.
        @Bean UserDetailsService userDetailsService() {
            return new InMemoryUserDetailsManager(
                    User.withUsername("admin@example.test").password("{noop}unused").roles("ADMIN").build());
        }
    }
}
