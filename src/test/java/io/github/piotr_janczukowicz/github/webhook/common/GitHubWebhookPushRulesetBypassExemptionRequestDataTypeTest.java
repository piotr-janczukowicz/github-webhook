package io.github.piotr_janczukowicz.github.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWebhookPushRulesetBypassExemptionRequestDataTypeTest
        extends AbstractOpenStringEnumTest<GitHubWebhookPushRulesetBypassExemptionRequestDataType> {

    GitHubWebhookPushRulesetBypassExemptionRequestDataTypeTest() {
        super(
                GitHubWebhookPushRulesetBypassExemptionRequestDataType.class,
                GitHubWebhookPushRulesetBypassExemptionRequestDataType::of,
                GitHubWebhookPushRulesetBypassExemptionRequestDataType::value,
                "unknown-value",
                GitHubWebhookPushRulesetBypassExemptionRequestDataType.UNRECOGNIZED);
    }
}
