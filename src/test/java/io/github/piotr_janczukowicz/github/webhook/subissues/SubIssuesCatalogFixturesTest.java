package io.github.piotr_janczukowicz.github.webhook.subissues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SubIssuesCatalogFixturesTest {

    @Test
    void webhookSubIssuesParentIssueAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSubIssuesParentIssueAddedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesParentIssueAddedEvent();

        assertThat(GitHubWebhookSubIssuesParentIssueAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSubIssuesParentIssueRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSubIssuesParentIssueRemovedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesParentIssueRemovedEvent();

        assertThat(GitHubWebhookSubIssuesParentIssueRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSubIssuesSubIssueAddedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSubIssuesSubIssueAddedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesSubIssueAddedEvent();

        assertThat(GitHubWebhookSubIssuesSubIssueAddedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookSubIssuesSubIssueRemovedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookSubIssuesSubIssueRemovedEvent fixture =
                SubIssuesCatalogFixtures.webhookSubIssuesSubIssueRemovedEvent();

        assertThat(GitHubWebhookSubIssuesSubIssueRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
