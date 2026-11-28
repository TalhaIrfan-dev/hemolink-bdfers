
package com.hemolink.bdfers.controller;

import com.hemolink.bdfers.config.SecurityConfig;
import com.hemolink.bdfers.dto.response.DonorRequestsView;
import com.hemolink.bdfers.enums.DonationOutcome;
import com.hemolink.bdfers.enums.DonorRequestTab;
import com.hemolink.bdfers.enums.DonorResponse;
import com.hemolink.bdfers.repository.UserRepository;
import com.hemolink.bdfers.service.DonationReportingService;
import com.hemolink.bdfers.service.DonorAcceptanceService;
import com.hemolink.bdfers.service.DonorProfileService;
import com.hemolink.bdfers.service.DonorRequestService;
import com.hemolink.bdfers.service.NotificationService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.Set;

@WebMvcTest(DonorRequestController.class)
@Import(SecurityConfig.class)
class DonorRequestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DonorRequestService donorRequestService;

    @MockitoBean
    private DonationReportingService donationReportingService;

    @MockitoBean
    private DonorAcceptanceService acceptanceService;

    @MockitoBean
    private DonorProfileService donorProfileService;

    // Required by NavigationModelAdvice.
    @MockitoBean
    private NotificationService notificationService;

    @MockitoBean
    private UserRepository userRepository;

    @Test
@WithMockUser(username = "donor@example.com", roles = "USER")
void donorRequestsPageShouldBeAccessible() throws Exception {

    String email = "donor@example.com";

    Set<Long> reportedMatchIds = Set.of();

    when(donationReportingService.getReportedMatchIds(email))
            .thenReturn(reportedMatchIds);

    when(donorRequestService.getMyRequestsView(
            eq(email),
            isNull(),
            eq(reportedMatchIds)
    )).thenReturn(new DonorRequestsView(
            DonorRequestTab.WAITING,
            List.of(),
            0,
            0,
            0
    ));

    when(donorProfileService.getDeactivationNotice(email))
            .thenReturn(null);

    mockMvc.perform(get("/donor/requests"))
            .andExpect(status().isOk())
            .andExpect(view().name("donor/requests"))
            .andExpect(model().attributeExists(
                    "view",
                    "today"));

    verify(donorRequestService).getMyRequestsView(
            eq(email),
            isNull(),
            eq(reportedMatchIds));

    verify(donationReportingService)
            .getReportedMatchIds(email);

    verify(donorProfileService)
            .getDeactivationNotice(email);
}

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void donorShouldBeAbleToDeclineRequest() throws Exception {

        mockMvc.perform(
                post("/donor/requests/101/respond")
                        .with(csrf())
                        .param("response", "DECLINED"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/donor/requests"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(donorRequestService).respondToRequest(
                101L,
                DonorResponse.DECLINED,
                "donor@example.com");
    }

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void donorShouldBeAbleToSubmitContactConsent() throws Exception {

        mockMvc.perform(
                post("/donor/requests/101/consent")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/donor/requests"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(donorRequestService).giveContactConsent(
                101L,
                "donor@example.com");
    }

    @Test
    @WithMockUser(username = "donor@example.com", roles = "USER")
    void donorShouldBeAbleToReportDonationOutcome() throws Exception {

        mockMvc.perform(
                post("/donor/requests/101/donation-report")
                        .with(csrf())
                        .param("outcome", "COMPLETED")
                        .param("unitsDonated", "1")
                        .param("donationDate", "2026-11-28"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/donor/requests"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(donationReportingService).reportOutcome(
                101L,
                "donor@example.com",
                DonationOutcome.COMPLETED,
                1,
                java.time.LocalDate.of(2026, 11, 28));
    }
}
