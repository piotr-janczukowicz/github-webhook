package io.github.piotr_janczukowicz.github.webhook.status;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookStatusCommitValueVerificationReasonTest
        extends AbstractOpenStringEnumTest<GitHubWebhookStatusCommitValueVerificationReason> {

    GitHubWebhookStatusCommitValueVerificationReasonTest() {
        super(
                GitHubWebhookStatusCommitValueVerificationReason.class,
                GitHubWebhookStatusCommitValueVerificationReason::of,
                GitHubWebhookStatusCommitValueVerificationReason::value,
                "unknown-value",
                GitHubWebhookStatusCommitValueVerificationReason.UNRECOGNIZED);
    }
}
