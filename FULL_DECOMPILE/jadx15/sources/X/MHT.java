package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MHT implements 07b {
    SHARE_TO_FACEBOOK(0),
    COPY_LINK(1),
    SHARE_LINK(2),
    SEND_MESSAGE(3);

    public final long mValue;

    MHT(long j) {
        this.mValue = j;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
