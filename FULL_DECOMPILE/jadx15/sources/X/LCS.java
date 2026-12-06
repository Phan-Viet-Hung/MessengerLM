package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCS extends W44 {
    public 5nA A00;

    /* JADX WARN: Multi-variable type inference failed */
    public void toggle() {
        5nA r2;
        if (isChecked() || !isEnabled() || (r2 = this.A00) == null) {
            return;
        }
        MXS mxs = new MXS();
        mxs.A00 = this;
        mxs.A01 = true;
        r2.A00(mxs);
    }
}
