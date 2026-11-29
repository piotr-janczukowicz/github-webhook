package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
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
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        final GitHubWebhookNpmMetadataDirectories.Fields value = new GitHubWebhookNpmMetadataDirectories.Fields(source);

        source.clear();

        assertThat(value.fields()).containsExactly(entry("key", null));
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
}
