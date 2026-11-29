package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweTest {

    @Test
    void constructor_shouldRefuseNull_whenCweIdIsNull() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder builder =
                GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder.builder(
                                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe())
                        .cweId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cweId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder builder =
                GitHubWebhookSecurityAdvisoryUpdatedSecurityAdvisoryCweBuilder.builder(
                                CommonCatalogFixtures.webhookSecurityAdvisoryUpdatedSecurityAdvisoryCwe())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
