package io.github.piotr_janczukowicz.github.webhook.registrypackage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookNpmMetadataDistTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookNpmMetadataDist value = GitHubWebhookNpmMetadataDist.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataDist.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookNpmMetadataDist value = GitHubWebhookNpmMetadataDist.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookNpmMetadataDist.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataDist.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataDist.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookNpmMetadataDistUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookNpmMetadataDistUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookNpmMetadataDistUnknownIsGivenOne() {
        final GitHubWebhookNpmMetadataDistUnknown value = new GitHubWebhookNpmMetadataDistUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataDistUnknownHoldsAMap() {
        final GitHubWebhookNpmMetadataDistUnknown unknown =
                new GitHubWebhookNpmMetadataDistUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataDistUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataDistUnknownHoldsAList() {
        final GitHubWebhookNpmMetadataDistUnknown unknown =
                new GitHubWebhookNpmMetadataDistUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataDistUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookNpmMetadataDistUnknownHoldsAFlag() {
        final GitHubWebhookNpmMetadataDistUnknown unknown = new GitHubWebhookNpmMetadataDistUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookNpmMetadataDistUnknown[type=Boolean]");
    }
}
