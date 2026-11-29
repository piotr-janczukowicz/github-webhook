package io.github.piotr_janczukowicz.github.webhook.marketplacepurchase;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.webhook.Flavors;
import io.github.piotr_janczukowicz.github.webhook.GitHubWebhookFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubWebhookFlavor.CLOUD, GitHubWebhookFlavor.GHEC})
public enum GitHubWebhookMarketplacePurchasePlanPriceModel {
    FREE("FREE"),
    FLAT_RATE("FLAT_RATE"),
    PER_UNIT("PER_UNIT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubWebhookMarketplacePurchasePlanPriceModel> VALUE_INDEX =
            EnumUtils.index(
                    GitHubWebhookMarketplacePurchasePlanPriceModel.class,
                    GitHubWebhookMarketplacePurchasePlanPriceModel::value);

    private final String value;

    GitHubWebhookMarketplacePurchasePlanPriceModel(final String value) {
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
    public static GitHubWebhookMarketplacePurchasePlanPriceModel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
