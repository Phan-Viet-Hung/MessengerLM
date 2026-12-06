package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3U extends AbstractC4255MIe {
    public float A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M3U) && Float.compare(this.A00, ((M3U) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        return 0SF.A0h("RoundedSquare(cornerRadiusDp=", ")", this.A00);
    }
}
