package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookUserWithoutViewTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubWebhookUserWithoutViewTypeBuilder builder = GitHubWebhookUserWithoutViewTypeBuilder.builder(
                        CommonCatalogFixtures.webhookUserWithoutViewType())
                .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }
}
