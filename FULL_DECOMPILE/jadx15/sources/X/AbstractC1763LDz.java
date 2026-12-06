package X;

/* JADX INFO: renamed from: X.LDz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1763LDz extends 3DA {
    public int A0I() {
        return ((LG0) this).A03.size();
    }

    public int getItemCount() {
        return A0I() > 0 ? Integer.MAX_VALUE : 0;
    }
}
