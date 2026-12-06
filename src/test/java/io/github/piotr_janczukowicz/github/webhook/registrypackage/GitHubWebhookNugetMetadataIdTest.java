package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNugetMetadataIdTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNugetMetadataId value = GitHubWebhookNugetMetadataId.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNugetMetadataId.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookNugetMetadataId value = GitHubWebhookNugetMetadataId.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookNugetMetadataId.Fields(Map.of("key", "value")));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookNugetMetadataId value = GitHubWebhookNugetMetadataId.of(2L);

        assertThat(value).isEqualTo(new GitHubWebhookNugetMetadataId.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNugetMetadataId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNugetMetadataId.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNugetMetadataIdUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNugetMetadataIdUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNugetMetadataIdUnknownIsGivenOne() {
        final GitHubWebhookNugetMetadataIdUnknown value = new GitHubWebhookNugetMetadataIdUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNugetMetadataIdUnknownHoldsAMap() {
        final GitHubWebhookNugetMetadataIdUnknown unknown =
                new GitHubWebhookNugetMetadataIdUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNugetMetadataIdUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNugetMetadataIdUnknownHoldsAList() {
        final GitHubWebhookNugetMetadataIdUnknown unknown =
                new GitHubWebhookNugetMetadataIdUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNugetMetadataIdUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNugetMetadataIdUnknownHoldsAFlag() {
        final GitHubWebhookNugetMetadataIdUnknown unknown = new GitHubWebhookNugetMetadataIdUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNugetMetadataIdUnknown[type=Boolean]");
    }
}
