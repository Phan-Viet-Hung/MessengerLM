package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MHY implements 07b {
    FRIENDS("friends"),
    CUSTOM("custom"),
    FRIENDS_AND_CONNECTIONS("friends_and_connections"),
    /* JADX INFO: Fake field, exist only in values array */
    META_INTERNAL("meta_internal"),
    PUBLIC("public"),
    CLOSE_FRIENDS("close_friends");

    public final String mValue;

    MHY(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
