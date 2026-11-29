package io.github.piotr_janczukowicz.github.webhook.sponsorship;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSponsorshipTierChangedChangesTest {

    @Test
    void constructor_shouldRefuseNull_whenTierIsNull() {
        final GitHubWebhookSponsorshipTierChangedChangesBuilder builder =
                GitHubWebhookSponsorshipTierChangedChangesBuilder.builder(
                                SponsorshipCatalogFixtures.webhookSponsorshipTierChangedChanges())
                        .tier(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tier");
    }
}
