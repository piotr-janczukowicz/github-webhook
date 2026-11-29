package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertDismissalRequestDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertDismissalRequestDataType> {

    GitHubWebhookDependabotAlertDismissalRequestDataTypeTest() {
        super(
                GitHubWebhookDependabotAlertDismissalRequestDataType.class,
                GitHubWebhookDependabotAlertDismissalRequestDataType::of,
                GitHubWebhookDependabotAlertDismissalRequestDataType::value,
                "unknown-value",
                GitHubWebhookDependabotAlertDismissalRequestDataType.UNRECOGNIZED);
    }
}
