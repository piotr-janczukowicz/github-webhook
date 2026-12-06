package io.github.piotr_janczukowicz.github.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWebhookIssueFieldValueValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubWebhookIssueFieldValueValue value = GitHubWebhookIssueFieldValueValue.of("text");

        assertThat(value).isEqualTo(new GitHubWebhookIssueFieldValueValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitHubWebhookIssueFieldValueValue value = GitHubWebhookIssueFieldValueValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitHubWebhookIssueFieldValueValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitHubWebhookIssueFieldValueValue value = GitHubWebhookIssueFieldValueValue.of(2L);

        assertThat(value).isEqualTo(new GitHubWebhookIssueFieldValueValue.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookIssueFieldValueValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookIssueFieldValueValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubWebhookIssueFieldValueValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubWebhookIssueFieldValueValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubWebhookIssueFieldValueValueUnknownIsGivenOne() {
        final GitHubWebhookIssueFieldValueValueUnknown value = new GitHubWebhookIssueFieldValueValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookIssueFieldValueValueUnknownHoldsAMap() {
        final GitHubWebhookIssueFieldValueValueUnknown unknown =
                new GitHubWebhookIssueFieldValueValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookIssueFieldValueValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookIssueFieldValueValueUnknownHoldsAList() {
        final GitHubWebhookIssueFieldValueValueUnknown unknown =
                new GitHubWebhookIssueFieldValueValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookIssueFieldValueValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubWebhookIssueFieldValueValueUnknownHoldsAFlag() {
        final GitHubWebhookIssueFieldValueValueUnknown unknown = new GitHubWebhookIssueFieldValueValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubWebhookIssueFieldValueValueUnknown[type=Boolean]");
    }
}
