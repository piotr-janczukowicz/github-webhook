package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeScanningAlertCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAlertInstanceIsCopied() {
        final GitHubWebhookAlertInstance fixture = CodeScanningAlertCatalogFixtures.webhookAlertInstance();

        assertThat(GitHubWebhookAlertInstanceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAlertInstanceLocationIsCopied() {
        final GitHubWebhookAlertInstanceLocation fixture =
                CodeScanningAlertCatalogFixtures.webhookAlertInstanceLocation();

        assertThat(GitHubWebhookAlertInstanceLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAlertInstanceMessageIsCopied() {
        final GitHubWebhookAlertInstanceMessage fixture =
                CodeScanningAlertCatalogFixtures.webhookAlertInstanceMessage();

        assertThat(GitHubWebhookAlertInstanceMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertAppearedInBranchAlertIsCopied() {
        final GitHubWebhookCodeScanningAlertAppearedInBranchAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertAppearedInBranchAlert();

        assertThat(GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertAppearedInBranchEventIsCopied() {
        final GitHubWebhookCodeScanningAlertAppearedInBranchEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertAppearedInBranchEvent();

        assertThat(GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertClosedByUserAlertIsCopied() {
        final GitHubWebhookCodeScanningAlertClosedByUserAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertClosedByUserAlert();

        assertThat(GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertClosedByUserEventIsCopied() {
        final GitHubWebhookCodeScanningAlertClosedByUserEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertClosedByUserEvent();

        assertThat(GitHubWebhookCodeScanningAlertClosedByUserEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertCreatedAlertIsCopied() {
        final GitHubWebhookCodeScanningAlertCreatedAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertCreatedAlert();

        assertThat(GitHubWebhookCodeScanningAlertCreatedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertCreatedEventIsCopied() {
        final GitHubWebhookCodeScanningAlertCreatedEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertCreatedEvent();

        assertThat(GitHubWebhookCodeScanningAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertFixedAlertIsCopied() {
        final GitHubWebhookCodeScanningAlertFixedAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedAlert();

        assertThat(GitHubWebhookCodeScanningAlertFixedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertFixedAlertRuleIsCopied() {
        final GitHubWebhookCodeScanningAlertFixedAlertRule fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedAlertRule();

        assertThat(GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertFixedAlertToolIsCopied() {
        final GitHubWebhookCodeScanningAlertFixedAlertTool fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedAlertTool();

        assertThat(GitHubWebhookCodeScanningAlertFixedAlertToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertFixedEventIsCopied() {
        final GitHubWebhookCodeScanningAlertFixedEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedEvent();

        assertThat(GitHubWebhookCodeScanningAlertFixedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertReopenedAlertIsCopied() {
        final GitHubWebhookCodeScanningAlertReopenedAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedAlert();

        assertThat(GitHubWebhookCodeScanningAlertReopenedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertReopenedByUserAlertIsCopied() {
        final GitHubWebhookCodeScanningAlertReopenedByUserAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserAlert();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertReopenedByUserAlertRuleIsCopied() {
        final GitHubWebhookCodeScanningAlertReopenedByUserAlertRule fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserAlertRule();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertReopenedByUserAlertToolIsCopied() {
        final GitHubWebhookCodeScanningAlertReopenedByUserAlertTool fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserAlertTool();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertReopenedByUserEventIsCopied() {
        final GitHubWebhookCodeScanningAlertReopenedByUserEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserEvent();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertReopenedEventIsCopied() {
        final GitHubWebhookCodeScanningAlertReopenedEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedEvent();

        assertThat(GitHubWebhookCodeScanningAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCodeScanningAlertUpdatedAssignmentEventIsCopied() {
        final GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertUpdatedAssignmentEvent();

        assertThat(GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
