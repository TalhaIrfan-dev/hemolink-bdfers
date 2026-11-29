
package com.hemolink.bdfers.controller;

import com.hemolink.bdfers.config.SecurityConfig;
import com.hemolink.bdfers.dto.request.DonorProfileRequest;
import com.hemolink.bdfers.enums.AvailabilityStatus;
import com.hemolink.bdfers.repository.UserRepository;
import com.hemolink.bdfers.service.DonorProfileService;
import com.hemolink.bdfers.service.NotificationService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DonorProfileController.class)
@Import(SecurityConfig.class)
class DonorProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DonorProfileService donorProfileService;

    // Required by NavigationModelAdvice.
    @MockitoBean
    private NotificationService notificationService;

    @MockitoBean
    private UserRepository userRepository;

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void donorShouldBeAbleToViewProfile() throws Exception {

        when(donorProfileService.getProfile("donor@example.com"))
                .thenReturn(null);

        when(donorProfileService.getProfileAdvice("donor@example.com"))
                .thenReturn(null);

        when(donorProfileService.getDeactivationNotice("donor@example.com"))
                .thenReturn(null);

        mockMvc.perform(get("/donor/profile"))
                .andExpect(status().isOk())
                .andExpect(view().name("donor/profile"))
                .andExpect(model().attributeExists(
                        "profileRequest",
                        "profileExists",
                        "bloodGroups",
                        "availabilityOptions"));

        verify(donorProfileService).getProfile("donor@example.com");
        verify(donorProfileService).getProfileAdvice("donor@example.com");
        verify(donorProfileService).getDeactivationNotice("donor@example.com");
    }

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void invalidProfileSubmissionShouldReturnValidationErrors() throws Exception {

        when(donorProfileService.getProfile("donor@example.com"))
                .thenReturn(null);

        when(donorProfileService.getProfileAdvice("donor@example.com"))
                .thenReturn(null);

        when(donorProfileService.getDeactivationNotice("donor@example.com"))
                .thenReturn(null);

        mockMvc.perform(
                post("/donor/profile")
                        .with(csrf())
                        .param("city", "")
                        .param("dateOfBirth", "")
                        .param("weight", "")
                        .param("availability", "AVAILABLE"))
                .andExpect(status().isOk())
                .andExpect(view().name("donor/profile"))
                .andExpect(model().attributeHasFieldErrors(
                        "profileRequest",
                        "bloodGroup",
                        "city",
                        "dateOfBirth",
                        "weight"));

        verify(donorProfileService, never())
                .saveProfile(anyString(), any(DonorProfileRequest.class));
    }

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void donorShouldBeAbleToSaveValidProfile() throws Exception {

        mockMvc.perform(
                post("/donor/profile")
                        .with(csrf())
                        .param("bloodGroup", "O_POSITIVE")
                        .param("city", "Sukkur")
                        .param("dateOfBirth", "1995-01-01")
                        .param("weight", "60.0")
                        .param("availability", "AVAILABLE"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/donor/profile"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(donorProfileService).saveProfile(
                eq("donor@example.com"),
                any(DonorProfileRequest.class));
    }

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void donorShouldBeAbleToUpdateAvailability() throws Exception {

        mockMvc.perform(
                post("/donor/availability")
                        .with(csrf())
                        .param("availability", "UNAVAILABLE"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/dashboard"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(donorProfileService).setAvailability(
                "donor@example.com",
                AvailabilityStatus.UNAVAILABLE);
    }

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void availabilityUpdateFailureShouldShowErrorMessage() throws Exception {

        doThrow(new IllegalArgumentException(
                "Create your donor profile before setting availability."))
                .when(donorProfileService)
                .setAvailability(
                        "donor@example.com",
                        AvailabilityStatus.UNAVAILABLE);

        mockMvc.perform(
                post("/donor/availability")
                        .with(csrf())
                        .param("availability", "UNAVAILABLE"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/dashboard"))
                .andExpect(flash().attributeExists("errorMessage"));

        verify(donorProfileService).setAvailability(
                "donor@example.com",
                AvailabilityStatus.UNAVAILABLE);
    }
}
