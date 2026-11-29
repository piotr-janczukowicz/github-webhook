package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookIssueTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenNodeIdIsNull() {
        final GitHubWebhookIssueTypeBuilder builder = GitHubWebhookIssueTypeBuilder.builder(
                        CommonCatalogFixtures.webhookIssueType())
                .nodeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("nodeId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubWebhookIssueTypeBuilder builder = GitHubWebhookIssueTypeBuilder.builder(
                        CommonCatalogFixtures.webhookIssueType())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
