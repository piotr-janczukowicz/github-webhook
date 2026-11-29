package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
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
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        final GitHubWebhookNugetMetadataId.Fields value = new GitHubWebhookNugetMetadataId.Fields(source);

        source.clear();

        assertThat(value.fields()).containsExactly(entry("key", null));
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
}
