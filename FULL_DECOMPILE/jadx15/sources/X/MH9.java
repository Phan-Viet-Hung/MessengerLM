package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MH9 implements 07b {
    SUGGESTED(0),
    /* JADX INFO: Fake field, exist only in values array */
    YOUR_AI(1),
    JTBD(2),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(999);

    public final long mValue;

    MH9(long j) {
        this.mValue = j;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
