package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9X {
    public final T1n A00;

    public L9X(T1n t1n) {
        this.A00 = t1n;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof L9X) && this.A00 == ((L9X) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("DimmedBackgroundTapToDismissUpdate(dimmedBackgroundTapToDismiss=", this.A00);
    }
}
