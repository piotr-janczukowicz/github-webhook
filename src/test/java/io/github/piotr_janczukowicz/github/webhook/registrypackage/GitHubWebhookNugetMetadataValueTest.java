package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNugetMetadataValueTest {

    @Test
    void of_shouldGiveFlag() {
        final GitHubWebhookNugetMetadataValue value = GitHubWebhookNugetMetadataValue.of(true);

        assertThat(value).isEqualTo(new GitHubWebhookNugetMetadataValue.Flag(true));
    }

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNugetMetadataValue value = GitHubWebhookNugetMetadataValue.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNugetMetadataValue.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookNugetMetadataValue value = GitHubWebhookNugetMetadataValue.of(2L);

        assertThat(value).isEqualTo(new GitHubWebhookNugetMetadataValue.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNugetMetadataValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNugetMetadataValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNugetMetadataValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNugetMetadataValueUnknownIsGivenOne() {
        final GitHubWebhookNugetMetadataValueUnknown value = new GitHubWebhookNugetMetadataValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }
}
