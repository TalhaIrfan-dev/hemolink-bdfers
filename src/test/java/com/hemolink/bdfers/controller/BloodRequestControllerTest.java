
package com.hemolink.bdfers.controller;

import com.hemolink.bdfers.config.SecurityConfig;
import com.hemolink.bdfers.dto.request.BloodRequestRequest;
import com.hemolink.bdfers.entity.BloodRequest;
import com.hemolink.bdfers.repository.UserRepository;
import com.hemolink.bdfers.service.BloodRequestService;
import com.hemolink.bdfers.service.NotificationService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BloodRequestController.class)
@Import(SecurityConfig.class)
class BloodRequestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BloodRequestService bloodRequestService;

    // Required by NavigationModelAdvice.
    @MockitoBean
    private NotificationService notificationService;

    @MockitoBean
    private UserRepository userRepository;

    @Test
    @WithMockUser(username = "requester@example.com", roles = "USER")
    void requestFormShouldBeAccessibleToAuthenticatedUser() throws Exception {

        mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                        .get("/requests/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("requester/request-form"))
                .andExpect(model().attributeExists(
                        "request",
                        "bloodGroups",
                        "urgencyOptions"));
    }

    @Test
    @WithMockUser(username = "requester@example.com", roles = "USER")
    void invalidRequestSubmissionShouldReturnValidationErrors()
            throws Exception {

        mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                        .post("/requests")
                        .with(csrf())
                        .param("bloodGroup", "")
                        .param("unitsRequired", "0")
                        .param("city", "")
                        .param("hospitalName", "")
                        .param("requiredAt", "")
                        .param("urgency", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("requester/request-form"))
                .andExpect(model().attributeHasFieldErrors(
                        "request",
                        "bloodGroup",
                        "unitsRequired",
                        "city",
                        "hospitalName",
                        "requiredAt",
                        "urgency"));

        verifyNoInteractions(bloodRequestService);
    }

    @Test
    @WithMockUser(username = "requester@example.com", roles = "USER")
    void validRequestSubmissionShouldUseAuthenticatedUserEmail()
            throws Exception {

        BloodRequest savedRequest = new BloodRequest();
        savedRequest.setId(101L);

        when(bloodRequestService.createRequest(
                any(BloodRequestRequest.class),
                eq("requester@example.com")
        )).thenReturn(savedRequest);

        mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                        .post("/requests")
                        .with(csrf())
                        .param("bloodGroup", "A_POSITIVE")
                        .param("unitsRequired", "2")
                        .param("city", "Sukkur")
                        .param("hospitalName", "Test Hospital")
                        .param("requiredAt", "2027-12-15T10:00")
                        .param("urgency", "NORMAL"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/requests/101"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(bloodRequestService).createRequest(
                any(BloodRequestRequest.class),
                eq("requester@example.com")
        );
    }

    @Test
    void myRequestsShouldRequireAuthentication() throws Exception {

        mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                        .get("/requests"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(bloodRequestService);
    }

    @Test
    @WithMockUser(username = "requester@example.com", roles = "USER")
    void requesterShouldBeAbleToSubmitCloseRequest() throws Exception {

        mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                        .post("/requests/101/close")
                        .with(csrf())
                        .param("reason", "Request no longer needed"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/requests/101"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(bloodRequestService).closeRequest(
                101L,
                "requester@example.com",
                "Request no longer needed"
        );
    }
}
