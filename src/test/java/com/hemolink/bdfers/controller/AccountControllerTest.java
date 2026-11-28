package com.hemolink.bdfers.controller;

import com.hemolink.bdfers.config.SecurityConfig;
import com.hemolink.bdfers.entity.AppUser;
import com.hemolink.bdfers.dto.request.AccountProfileRequest;
import com.hemolink.bdfers.service.UserService;
import com.hemolink.bdfers.service.NotificationService;
import com.hemolink.bdfers.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class) @Import(SecurityConfig.class)
class AccountControllerTest {
 @Autowired MockMvc mvc; @MockitoBean UserService userService;
 @MockitoBean NotificationService notificationService; @MockitoBean UserRepository userRepository;
 private AppUser account(){ AppUser u=new AppUser(); u.setFullName("Test User"); u.setEmail("user@example.com"); u.setPhone("03001234567"); return u; }
 @Test void settingsPageLoads() throws Exception { when(userService.getAccount("user@example.com")).thenReturn(account()); mvc.perform(get("/account").with(user("user@example.com").roles("USER"))).andExpect(status().isOk()).andExpect(view().name("account")).andExpect(model().attributeExists("account","profileForm","passwordForm")); }
 @Test void validProfileUpdateRedirects() throws Exception { mvc.perform(post("/account/profile").with(user("user@example.com").roles("USER")).with(csrf()).param("fullName","Updated User").param("phone","03001234567")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/account")); verify(userService).updateProfile(eq("user@example.com"),any(AccountProfileRequest.class)); }
 @Test void invalidPhoneIsRejected() throws Exception { when(userService.getAccount("user@example.com")).thenReturn(account()); mvc.perform(post("/account/profile").with(user("user@example.com").roles("USER")).with(csrf()).param("fullName","Updated User").param("phone","bad")).andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("profileForm","phone")); verify(userService,never()).updateProfile(anyString(),any()); }
 @Test void validPasswordChangeRedirects() throws Exception { mvc.perform(post("/account/password").with(user("user@example.com").roles("USER")).with(csrf()).param("currentPassword","OldPass123").param("newPassword","NewPass123").param("confirmPassword","NewPass123")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/account")); verify(userService).changePassword("user@example.com","OldPass123","NewPass123"); }
 @Test void mismatchedPasswordConfirmationIsRejected() throws Exception { when(userService.getAccount("user@example.com")).thenReturn(account()); mvc.perform(post("/account/password").with(user("user@example.com").roles("USER")).with(csrf()).param("currentPassword","OldPass123").param("newPassword","NewPass123").param("confirmPassword","Different123")).andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("passwordForm","confirmPassword")); verify(userService,never()).changePassword(anyString(),anyString(),anyString()); }
}
