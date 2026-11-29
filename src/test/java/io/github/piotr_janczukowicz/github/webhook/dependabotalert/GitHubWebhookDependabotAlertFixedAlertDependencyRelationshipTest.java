package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertDependencyRelationshipTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertDependencyRelationship> {

    GitHubWebhookDependabotAlertFixedAlertDependencyRelationshipTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertDependencyRelationship.class,
                GitHubWebhookDependabotAlertFixedAlertDependencyRelationship::of,
                GitHubWebhookDependabotAlertFixedAlertDependencyRelationship::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertDependencyRelationship.UNRECOGNIZED);
    }
}
