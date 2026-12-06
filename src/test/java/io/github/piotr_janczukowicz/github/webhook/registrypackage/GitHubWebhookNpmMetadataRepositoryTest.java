package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNpmMetadataRepositoryTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNpmMetadataRepository value = GitHubWebhookNpmMetadataRepository.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataRepository.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookNpmMetadataRepository value = GitHubWebhookNpmMetadataRepository.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataRepository.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataRepository.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataRepository.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNpmMetadataRepositoryUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataRepositoryUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNpmMetadataRepositoryUnknownIsGivenOne() {
        final GitHubWebhookNpmMetadataRepositoryUnknown value = new GitHubWebhookNpmMetadataRepositoryUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataRepositoryUnknownHoldsAMap() {
        final GitHubWebhookNpmMetadataRepositoryUnknown unknown =
                new GitHubWebhookNpmMetadataRepositoryUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataRepositoryUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataRepositoryUnknownHoldsAList() {
        final GitHubWebhookNpmMetadataRepositoryUnknown unknown =
                new GitHubWebhookNpmMetadataRepositoryUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataRepositoryUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataRepositoryUnknownHoldsAFlag() {
        final GitHubWebhookNpmMetadataRepositoryUnknown unknown = new GitHubWebhookNpmMetadataRepositoryUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataRepositoryUnknown[type=Boolean]");
    }
}
