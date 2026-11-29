package io.github.piotr_janczukowicz.github.webhook.codescanningalert;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeScanningAlertCatalogFixturesTest {

    @Test
    void webhookAlertInstance_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAlertInstance fixture = CodeScanningAlertCatalogFixtures.webhookAlertInstance();

        assertThat(GitHubWebhookAlertInstanceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void webhookAlertInstanceLocation_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAlertInstanceLocation fixture =
                CodeScanningAlertCatalogFixtures.webhookAlertInstanceLocation();

        assertThat(GitHubWebhookAlertInstanceLocationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookAlertInstanceMessage_shouldEqualItsBuilderCopy() {
        final GitHubWebhookAlertInstanceMessage fixture =
                CodeScanningAlertCatalogFixtures.webhookAlertInstanceMessage();

        assertThat(GitHubWebhookAlertInstanceMessageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertAppearedInBranchAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertAppearedInBranchAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertAppearedInBranchAlert();

        assertThat(GitHubWebhookCodeScanningAlertAppearedInBranchAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertAppearedInBranchEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertAppearedInBranchEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertAppearedInBranchEvent();

        assertThat(GitHubWebhookCodeScanningAlertAppearedInBranchEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertClosedByUserAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertClosedByUserAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertClosedByUserAlert();

        assertThat(GitHubWebhookCodeScanningAlertClosedByUserAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertClosedByUserEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertClosedByUserEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertClosedByUserEvent();

        assertThat(GitHubWebhookCodeScanningAlertClosedByUserEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertCreatedAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertCreatedAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertCreatedAlert();

        assertThat(GitHubWebhookCodeScanningAlertCreatedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertCreatedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertCreatedEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertCreatedEvent();

        assertThat(GitHubWebhookCodeScanningAlertCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertFixedAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertFixedAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedAlert();

        assertThat(GitHubWebhookCodeScanningAlertFixedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertFixedAlertRule_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertFixedAlertRule fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedAlertRule();

        assertThat(GitHubWebhookCodeScanningAlertFixedAlertRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertFixedAlertTool_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertFixedAlertTool fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedAlertTool();

        assertThat(GitHubWebhookCodeScanningAlertFixedAlertToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertFixedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertFixedEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertFixedEvent();

        assertThat(GitHubWebhookCodeScanningAlertFixedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertReopenedAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertReopenedAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedAlert();

        assertThat(GitHubWebhookCodeScanningAlertReopenedAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertReopenedByUserAlert_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertReopenedByUserAlert fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserAlert();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserAlertBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertReopenedByUserAlertRule_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertReopenedByUserAlertRule fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserAlertRule();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserAlertRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertReopenedByUserAlertTool_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertReopenedByUserAlertTool fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserAlertTool();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserAlertToolBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertReopenedByUserEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertReopenedByUserEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedByUserEvent();

        assertThat(GitHubWebhookCodeScanningAlertReopenedByUserEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertReopenedEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertReopenedEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertReopenedEvent();

        assertThat(GitHubWebhookCodeScanningAlertReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void webhookCodeScanningAlertUpdatedAssignmentEvent_shouldEqualItsBuilderCopy() {
        final GitHubWebhookCodeScanningAlertUpdatedAssignmentEvent fixture =
                CodeScanningAlertCatalogFixtures.webhookCodeScanningAlertUpdatedAssignmentEvent();

        assertThat(GitHubWebhookCodeScanningAlertUpdatedAssignmentEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
