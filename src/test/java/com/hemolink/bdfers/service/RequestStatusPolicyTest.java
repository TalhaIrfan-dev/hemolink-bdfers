
package com.hemolink.bdfers.service;

import com.hemolink.bdfers.enums.RequestAdminStatus;
import com.hemolink.bdfers.enums.RequestUrgency;
import com.hemolink.bdfers.exception.BusinessRuleException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestStatusPolicyTest {

    @Test
    void pendingRequestShouldAllowValidTransitions() {
        assertTrue(RequestStatusPolicy.canTransition(
                RequestAdminStatus.PENDING, RequestAdminStatus.APPROVED));
        assertTrue(RequestStatusPolicy.canTransition(
                RequestAdminStatus.PENDING, RequestAdminStatus.REJECTED));
        assertTrue(RequestStatusPolicy.canTransition(
                RequestAdminStatus.PENDING, RequestAdminStatus.CLOSED));
    }

    @Test
    void approvedRequestShouldAllowValidTransitions() {
        assertTrue(RequestStatusPolicy.canTransition(
                RequestAdminStatus.APPROVED, RequestAdminStatus.FULFILLED));
        assertTrue(RequestStatusPolicy.canTransition(
                RequestAdminStatus.APPROVED, RequestAdminStatus.CLOSED));
    }

    @Test
    void finalStatusesShouldNotAllowFurtherTransitions() {
        for (RequestAdminStatus status : new RequestAdminStatus[]{
                RequestAdminStatus.REJECTED,
                RequestAdminStatus.CLOSED,
                RequestAdminStatus.FULFILLED
        }) {
            for (RequestAdminStatus target : RequestAdminStatus.values()) {
                assertFalse(RequestStatusPolicy.canTransition(status, target));
            }
        }
    }

    @Test
    void nullStatusesShouldNotAllowTransitions() {
        assertFalse(RequestStatusPolicy.canTransition(null, RequestAdminStatus.APPROVED));
        assertFalse(RequestStatusPolicy.canTransition(RequestAdminStatus.PENDING, null));
        assertFalse(RequestStatusPolicy.canTransition(null, null));
    }

    @Test
    void criticalRequestCanBeFulfilledDirectlyFromPending() {
        assertTrue(RequestStatusPolicy.canTransition(
                RequestAdminStatus.PENDING,
                RequestAdminStatus.FULFILLED,
                RequestUrgency.CRITICAL));
    }

    @Test
    void normalRequestCannotBeFulfilledDirectlyFromPending() {
        assertFalse(RequestStatusPolicy.canTransition(
                RequestAdminStatus.PENDING,
                RequestAdminStatus.FULFILLED,
                RequestUrgency.NORMAL));
    }

    @Test
    void onlyPendingAndApprovedRequestsShouldBeActive() {
        assertTrue(RequestStatusPolicy.isActive(RequestAdminStatus.PENDING));
        assertTrue(RequestStatusPolicy.isActive(RequestAdminStatus.APPROVED));

        assertFalse(RequestStatusPolicy.isActive(RequestAdminStatus.REJECTED));
        assertFalse(RequestStatusPolicy.isActive(RequestAdminStatus.CLOSED));
        assertFalse(RequestStatusPolicy.isActive(RequestAdminStatus.FULFILLED));
    }

    @Test
    void finalStatusCheckShouldIdentifyInactiveStatuses() {
        assertFalse(RequestStatusPolicy.isFinal(RequestAdminStatus.PENDING));
        assertFalse(RequestStatusPolicy.isFinal(RequestAdminStatus.APPROVED));

        assertTrue(RequestStatusPolicy.isFinal(RequestAdminStatus.REJECTED));
        assertTrue(RequestStatusPolicy.isFinal(RequestAdminStatus.CLOSED));
        assertTrue(RequestStatusPolicy.isFinal(RequestAdminStatus.FULFILLED));
    }

    @Test
    void criticalRequestsShouldAcceptDonorActionsWhileActive() {
        assertTrue(RequestStatusPolicy.acceptsDonorActions(
                RequestAdminStatus.PENDING, RequestUrgency.CRITICAL));
        assertTrue(RequestStatusPolicy.acceptsDonorActions(
                RequestAdminStatus.APPROVED, RequestUrgency.CRITICAL));
    }

    @Test
    void normalRequestsShouldAcceptDonorActionsOnlyAfterApproval() {
        assertFalse(RequestStatusPolicy.acceptsDonorActions(
                RequestAdminStatus.PENDING, RequestUrgency.NORMAL));

        assertTrue(RequestStatusPolicy.acceptsDonorActions(
                RequestAdminStatus.APPROVED, RequestUrgency.NORMAL));
    }

    @Test
    void rejectedRequestsShouldNotAcceptDonorActions() {
        assertFalse(RequestStatusPolicy.acceptsDonorActions(
                RequestAdminStatus.REJECTED, RequestUrgency.CRITICAL));
        assertFalse(RequestStatusPolicy.acceptsDonorActions(
                RequestAdminStatus.REJECTED, RequestUrgency.NORMAL));
    }

    @Test
    void requireTransitionShouldThrowForInvalidTransition() {
        assertThrows(BusinessRuleException.class,
                () -> RequestStatusPolicy.requireTransition(
                        RequestAdminStatus.PENDING,
                        RequestAdminStatus.FULFILLED));
    }

    @Test
    void requireTransitionShouldAllowCriticalDirectFulfillment() {
        assertDoesNotThrow(() -> RequestStatusPolicy.requireTransition(
                RequestAdminStatus.PENDING,
                RequestAdminStatus.FULFILLED,
                RequestUrgency.CRITICAL));
    }

    @Test
    void requireDonorActionsShouldRejectNormalPendingRequest() {
        assertThrows(BusinessRuleException.class,
                () -> RequestStatusPolicy.requireDonorActionsAllowed(
                        RequestAdminStatus.PENDING,
                        RequestUrgency.NORMAL));
    }

    @Test
    void requireDonorActionsShouldAllowCriticalPendingRequest() {
        assertDoesNotThrow(() ->
                RequestStatusPolicy.requireDonorActionsAllowed(
                        RequestAdminStatus.PENDING,
                        RequestUrgency.CRITICAL));
    }

    @Test
    void requireActiveShouldRejectFinalStatus() {
        assertThrows(BusinessRuleException.class,
                () -> RequestStatusPolicy.requireActive(
                        RequestAdminStatus.REJECTED,
                        "Request is not active"));
    }

    @Test
    void requireActiveShouldAllowPendingAndApprovedStatuses() {
        assertDoesNotThrow(() ->
                RequestStatusPolicy.requireActive(
                        RequestAdminStatus.PENDING, "Request is not active"));

        assertDoesNotThrow(() ->
                RequestStatusPolicy.requireActive(
                        RequestAdminStatus.APPROVED, "Request is not active"));
    }
}
