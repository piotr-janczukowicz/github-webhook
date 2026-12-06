package io.github.piotr_janczukowicz.github.webhook.issuerelatesto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookIssueRelatesToRelatesToRemovedEventTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder builder =
                GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder.builder(
                                IssueRelatesToCatalogFixtures.webhookIssueRelatesToRelatesToRemovedEvent())
                        .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }

    @Test
    void constructor_shouldRefuseNull_whenSenderIsNull() {
        final GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder builder =
                GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder.builder(
                                IssueRelatesToCatalogFixtures.webhookIssueRelatesToRelatesToRemovedEvent())
                        .sender(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sender");
    }
}
