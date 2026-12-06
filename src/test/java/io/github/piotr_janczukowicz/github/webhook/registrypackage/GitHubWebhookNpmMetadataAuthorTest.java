package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNpmMetadataAuthorTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNpmMetadataAuthor value = GitHubWebhookNpmMetadataAuthor.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataAuthor.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookNpmMetadataAuthor value = GitHubWebhookNpmMetadataAuthor.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataAuthor.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataAuthor.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataAuthor.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNpmMetadataAuthorUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataAuthorUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNpmMetadataAuthorUnknownIsGivenOne() {
        final GitHubWebhookNpmMetadataAuthorUnknown value = new GitHubWebhookNpmMetadataAuthorUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataAuthorUnknownHoldsAMap() {
        final GitHubWebhookNpmMetadataAuthorUnknown unknown =
                new GitHubWebhookNpmMetadataAuthorUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataAuthorUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataAuthorUnknownHoldsAList() {
        final GitHubWebhookNpmMetadataAuthorUnknown unknown =
                new GitHubWebhookNpmMetadataAuthorUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataAuthorUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataAuthorUnknownHoldsAFlag() {
        final GitHubWebhookNpmMetadataAuthorUnknown unknown = new GitHubWebhookNpmMetadataAuthorUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataAuthorUnknown[type=Boolean]");
    }
}
