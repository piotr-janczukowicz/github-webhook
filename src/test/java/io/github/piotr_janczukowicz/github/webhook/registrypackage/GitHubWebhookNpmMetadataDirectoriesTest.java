package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNpmMetadataDirectoriesTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNpmMetadataDirectories value = GitHubWebhookNpmMetadataDirectories.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataDirectories.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookNpmMetadataDirectories value =
                GitHubWebhookNpmMetadataDirectories.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataDirectories.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataDirectories.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataDirectories.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNpmMetadataDirectoriesUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataDirectoriesUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNpmMetadataDirectoriesUnknownIsGivenOne() {
        final GitHubWebhookNpmMetadataDirectoriesUnknown value = new GitHubWebhookNpmMetadataDirectoriesUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataDirectoriesUnknownHoldsAMap() {
        final GitHubWebhookNpmMetadataDirectoriesUnknown unknown =
                new GitHubWebhookNpmMetadataDirectoriesUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataDirectoriesUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataDirectoriesUnknownHoldsAList() {
        final GitHubWebhookNpmMetadataDirectoriesUnknown unknown =
                new GitHubWebhookNpmMetadataDirectoriesUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataDirectoriesUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataDirectoriesUnknownHoldsAFlag() {
        final GitHubWebhookNpmMetadataDirectoriesUnknown unknown = new GitHubWebhookNpmMetadataDirectoriesUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataDirectoriesUnknown[type=Boolean]");
    }
}
