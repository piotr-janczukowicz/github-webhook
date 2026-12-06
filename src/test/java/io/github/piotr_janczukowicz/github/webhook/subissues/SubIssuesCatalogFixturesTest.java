package io.github.piotr_janczukowicz.github.webhook.subissues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SubIssuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubIssuesParentIssueAddedEventIsCopied() {
        final GitHubWebhookSubIssuesParentIssueAddedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesParentIssueAddedEvent();

        assertThat(GitHubWebhookSubIssuesParentIssueAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubIssuesParentIssueRemovedEventIsCopied() {
        final GitHubWebhookSubIssuesParentIssueRemovedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesParentIssueRemovedEvent();

        assertThat(GitHubWebhookSubIssuesParentIssueRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubIssuesSubIssueAddedEventIsCopied() {
        final GitHubWebhookSubIssuesSubIssueAddedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesSubIssueAddedEvent();

        assertThat(GitHubWebhookSubIssuesSubIssueAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubIssuesSubIssueRemovedEventIsCopied() {
        final GitHubWebhookSubIssuesSubIssueRemovedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesSubIssueRemovedEvent();

        assertThat(GitHubWebhookSubIssuesSubIssueRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
