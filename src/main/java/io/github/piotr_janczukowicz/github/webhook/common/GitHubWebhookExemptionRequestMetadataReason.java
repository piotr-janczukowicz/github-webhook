package io.github.piotr_janczukowicz.github.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.GHEC, GitHubWebhookFlavor.GHES})
public enum GitHubWebhookExemptionRequestMetadataReason {
    FIXED_LATER("fixed_later"),
    FALSE_POSITIVE("false_positive"),
    TESTS("tests"),
    REVOKED("revoked"),
    FALSE_POSITIVE_WITH_SPACES("false positive"),
    WON_T_FIX("won't fix"),
    USED_IN_TESTS("used in tests"),
    FIX_STARTED("fix_started"),
    INACCURATE("inaccurate"),
    NO_BANDWIDTH("no_bandwidth"),
    NOT_USED("not_used"),
    TOLERABLE_RISK("tolerable_risk"),
    AMENDMENT("amendment"),
    PRIVATE_PACKAGE("private package"),
    INACCURATE_LICENSE("inaccurate license"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookExemptionRequestMetadataReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookExemptionRequestMetadataReason.class,
                    GitHubWebhookExemptionRequestMetadataReason::value);

    private final String value;

    GitHubWebhookExemptionRequestMetadataReason(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubWebhookExemptionRequestMetadataReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
