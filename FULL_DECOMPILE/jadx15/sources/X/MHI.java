package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MHI implements 07b {
    CLICK("CLICK"),
    /* JADX INFO: Fake field, exist only in values array */
    CLIENT_PURCHASE_ERROR("CLIENT_PURCHASE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    CLIENT_PURCHASE_SUCCESSFUL("CLIENT_PURCHASE_SUCCESSFUL"),
    /* JADX INFO: Fake field, exist only in values array */
    CONSUMABLE_PURCHASE_CANCELLED("CONSUMABLE_PURCHASE_CANCELLED"),
    /* JADX INFO: Fake field, exist only in values array */
    CONSUMABLE_PURCHASE_ERROR("CONSUMABLE_PURCHASE_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    CONSUMABLE_PURCHASE_INITIATE("CONSUMABLE_PURCHASE_INITIATE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONSUMABLE_PURCHASE_NOT_SUPPORTED_ERROR("CONSUMABLE_PURCHASE_NOT_SUPPORTED_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    CONSUMABLE_PURCHASE_SUCCESSFUL("CONSUMABLE_PURCHASE_SUCCESSFUL"),
    IMPRESSION("IMPRESSION"),
    /* JADX INFO: Fake field, exist only in values array */
    PRICE_IMPRESSION("PRICE_IMPRESSION"),
    /* JADX INFO: Fake field, exist only in values array */
    XGRADE_PURCHASE_ERROR("xgrade_purchase_error"),
    /* JADX INFO: Fake field, exist only in values array */
    XGRADE_PURCHASE_SUCCESSFUL("xgrade_purchase_successful");

    public final String mValue;

    MHI(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
