package io.github.piotr_janczukowicz.github.webhook.deploymentstatus;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookDeploymentPayloadTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookDeploymentPayload value = GitHubWebhookDeploymentPayload.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookDeploymentPayload.Text("text"));
    }

    @Test
    void of_shouldGiveFields() {
        final GitHubWebhookDeploymentPayload value = GitHubWebhookDeploymentPayload.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitHubWebhookDeploymentPayload.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookDeploymentPayload.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookDeploymentPayload.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookDeploymentPayloadUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookDeploymentPayloadUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookDeploymentPayloadUnknownIsGivenOne() {
        final GitHubWebhookDeploymentPayloadUnknown value = new GitHubWebhookDeploymentPayloadUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookDeploymentPayloadUnknownHoldsAMap() {
        final GitHubWebhookDeploymentPayloadUnknown unknown =
                new GitHubWebhookDeploymentPayloadUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookDeploymentPayloadUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookDeploymentPayloadUnknownHoldsAList() {
        final GitHubWebhookDeploymentPayloadUnknown unknown =
                new GitHubWebhookDeploymentPayloadUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookDeploymentPayloadUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookDeploymentPayloadUnknownHoldsAFlag() {
        final GitHubWebhookDeploymentPayloadUnknown unknown = new GitHubWebhookDeploymentPayloadUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookDeploymentPayloadUnknown[type=Boolean]");
    }
}
