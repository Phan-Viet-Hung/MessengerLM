package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MHZ implements 07b {
    REQUEST_EXECUTION("request_execution"),
    FIRST_RESPONSE_TOKEN_VPV("first_response_token_vpv"),
    LAST_RESPONSE_TOKEN_VPV("last_response_token_vpv"),
    LAST_RESPONSE_TOKEN_RECEIVED("last_response_token_received"),
    RESPONSE_VPV("response_vpv");

    public final String mValue;

    MHZ(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
