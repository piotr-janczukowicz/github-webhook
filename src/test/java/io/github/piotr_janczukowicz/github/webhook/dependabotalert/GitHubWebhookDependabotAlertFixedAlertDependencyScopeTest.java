package io.github.piotr_janczukowicz.github.webhook.dependabotalert;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookDependabotAlertFixedAlertDependencyScopeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookDependabotAlertFixedAlertDependencyScope> {

    GitHubWebhookDependabotAlertFixedAlertDependencyScopeTest() {
        super(
                GitHubWebhookDependabotAlertFixedAlertDependencyScope.class,
                GitHubWebhookDependabotAlertFixedAlertDependencyScope::of,
                GitHubWebhookDependabotAlertFixedAlertDependencyScope::value,
                "unknown-value",
                GitHubWebhookDependabotAlertFixedAlertDependencyScope.UNRECOGNIZED);
    }
}
