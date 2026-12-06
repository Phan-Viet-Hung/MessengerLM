package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNI {
    public int A00;
    public long A01;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MNI) && this.A00 == ((MNI) obj).A00);
    }

    public int hashCode() {
        return Dhl.A02(300L, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0s = 001.A0s(this.A00, "AiBotMessageWordStop(index=");
        sbA0s.append(", timeDelay=");
        sbA0s.append(300L);
        return 002.A0P(sbA0s);
    }
}
