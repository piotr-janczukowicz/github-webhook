package io.github.piotr_janczukowicz.github.webhook.ping;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookPingHookConfigInsecureSslTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookPingHookConfigInsecureSsl value = GitHubWebhookPingHookConfigInsecureSsl.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookPingHookConfigInsecureSsl.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubWebhookPingHookConfigInsecureSsl value =
                GitHubWebhookPingHookConfigInsecureSsl.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubWebhookPingHookConfigInsecureSsl.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookPingHookConfigInsecureSsl.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookPingHookConfigInsecureSsl.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookPingHookConfigInsecureSslUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookPingHookConfigInsecureSslUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookPingHookConfigInsecureSslUnknownIsGivenOne() {
        final GitHubWebhookPingHookConfigInsecureSslUnknown value =
                new GitHubWebhookPingHookConfigInsecureSslUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
