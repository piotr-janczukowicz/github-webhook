package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertDismissedReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertDismissedReason> {

    GitHubWebhookDependabotAlertFixedAlertDismissedReasonTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertDismissedReason.class,
                GitHubWebhookDependabotAlertFixedAlertDismissedReason::of,
                GitHubWebhookDependabotAlertFixedAlertDismissedReason::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertDismissedReason.UNRECOGNIZED);
    }
}
