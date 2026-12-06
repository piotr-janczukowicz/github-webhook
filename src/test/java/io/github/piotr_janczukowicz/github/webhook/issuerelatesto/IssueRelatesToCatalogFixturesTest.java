package io.github.piotr_janczukowicz.github.webhook.issuerelatesto;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueRelatesToCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueRelatesToRelatesToAddedEventIsCopied() {
        final GitHubWebhookIssueRelatesToRelatesToAddedEvent fixture =
                IssueRelatesToCatalogFixtures.webhookIssueRelatesToRelatesToAddedEvent();

        assertThat(GitHubWebhookIssueRelatesToRelatesToAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueRelatesToRelatesToRemovedEventIsCopied() {
        final GitHubWebhookIssueRelatesToRelatesToRemovedEvent fixture =
                IssueRelatesToCatalogFixtures.webhookIssueRelatesToRelatesToRemovedEvent();

        assertThat(GitHubWebhookIssueRelatesToRelatesToRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
