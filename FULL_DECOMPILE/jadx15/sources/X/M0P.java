package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0P extends MIO {
    public long A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M0P) && this.A00 == ((M0P) obj).A00);
    }

    public int hashCode() {
        long j = this.A00;
        return (int) (j ^ (j >>> 32));
    }
}
