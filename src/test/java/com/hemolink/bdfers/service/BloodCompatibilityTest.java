
package com.hemolink.bdfers.service;

import com.hemolink.bdfers.enums.BloodGroup;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class BloodCompatibilityTest {

    @Test
    void shouldReturnCorrectCompatibleDonorsForAllBloodGroups() {

        assertEquals(
                Set.of(BloodGroup.O_NEGATIVE),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.O_NEGATIVE)
        );

        assertEquals(
                Set.of(BloodGroup.O_NEGATIVE, BloodGroup.O_POSITIVE),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.O_POSITIVE)
        );

        assertEquals(
                Set.of(BloodGroup.O_NEGATIVE, BloodGroup.A_NEGATIVE),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.A_NEGATIVE)
        );

        assertEquals(
                Set.of(
                        BloodGroup.O_NEGATIVE,
                        BloodGroup.O_POSITIVE,
                        BloodGroup.A_NEGATIVE,
                        BloodGroup.A_POSITIVE
                ),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.A_POSITIVE)
        );

        assertEquals(
                Set.of(BloodGroup.O_NEGATIVE, BloodGroup.B_NEGATIVE),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.B_NEGATIVE)
        );

        assertEquals(
                Set.of(
                        BloodGroup.O_NEGATIVE,
                        BloodGroup.O_POSITIVE,
                        BloodGroup.B_NEGATIVE,
                        BloodGroup.B_POSITIVE
                ),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.B_POSITIVE)
        );

        assertEquals(
                Set.of(
                        BloodGroup.O_NEGATIVE,
                        BloodGroup.A_NEGATIVE,
                        BloodGroup.B_NEGATIVE,
                        BloodGroup.AB_NEGATIVE
                ),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.AB_NEGATIVE)
        );

        assertEquals(
                Set.of(BloodGroup.values()),
                BloodCompatibility.compatibleDonorGroups(BloodGroup.AB_POSITIVE)
        );
    }

    @Test
    void shouldAllowCompatibleDonation() {
        assertTrue(
                BloodCompatibility.canDonate(
                        BloodGroup.O_NEGATIVE,
                        BloodGroup.AB_POSITIVE
                )
        );
    }

    @Test
    void shouldRejectIncompatibleDonation() {
        assertFalse(
                BloodCompatibility.canDonate(
                        BloodGroup.AB_POSITIVE,
                        BloodGroup.O_NEGATIVE
                )
        );
    }

    @Test
    void shouldReturnFalseWhenDonorBloodGroupIsNull() {
        assertFalse(
                BloodCompatibility.canDonate(null, BloodGroup.AB_POSITIVE)
        );
    }

    @Test
    void shouldReturnFalseWhenRecipientBloodGroupIsNull() {
        assertFalse(
                BloodCompatibility.canDonate(BloodGroup.O_NEGATIVE, null)
        );
    }

    @Test
    void shouldThrowExceptionWhenRecipientIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BloodCompatibility.compatibleDonorGroups(null)
        );
    }
}
