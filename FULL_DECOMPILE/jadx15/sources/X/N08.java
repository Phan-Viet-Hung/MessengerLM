package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N08 implements NR5 {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof N08) && this.A00 == ((N08) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return 0SF.A0j("Custom(durationMs=", ")", this.A00);
    }
}
