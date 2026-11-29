package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertDismissalRequestStatusTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertDismissalRequestStatus> {

    GitHubWebhookDependabotAlertDismissalRequestStatusTest() {
        super(
                GitHubWebhookDependabotAlertDismissalRequestStatus.class,
                GitHubWebhookDependabotAlertDismissalRequestStatus::of,
                GitHubWebhookDependabotAlertDismissalRequestStatus::value,
                "unknown-value",
                GitHubWebhookDependabotAlertDismissalRequestStatus.UNRECOGNIZED);
    }
}
