package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNpmMetadataBugsTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNpmMetadataBugs value = GitHubWebhookNpmMetadataBugs.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataBugs.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookNpmMetadataBugs value = GitHubWebhookNpmMetadataBugs.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataBugs.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataBugs.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataBugs.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNpmMetadataBugsUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataBugsUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNpmMetadataBugsUnknownIsGivenOne() {
        final GitHubWebhookNpmMetadataBugsUnknown value = new GitHubWebhookNpmMetadataBugsUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataBugsUnknownHoldsAMap() {
        final GitHubWebhookNpmMetadataBugsUnknown unknown =
                new GitHubWebhookNpmMetadataBugsUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataBugsUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataBugsUnknownHoldsAList() {
        final GitHubWebhookNpmMetadataBugsUnknown unknown =
                new GitHubWebhookNpmMetadataBugsUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataBugsUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataBugsUnknownHoldsAFlag() {
        final GitHubWebhookNpmMetadataBugsUnknown unknown = new GitHubWebhookNpmMetadataBugsUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataBugsUnknown[type=Boolean]");
    }
}
