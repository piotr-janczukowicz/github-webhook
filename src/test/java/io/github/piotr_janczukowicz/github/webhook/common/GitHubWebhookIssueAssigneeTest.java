package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookIssueAssigneeTest {

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubWebhookIssueAssigneeBuilder builder = GitHubWebhookIssueAssigneeBuilder.builder(
                        CommonCatalogFixtures.webhookIssueAssignee())
                .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }
}
