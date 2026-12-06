package X;

/* JADX INFO: renamed from: X.M9i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4037M9i extends MJJ {
    public Exception A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4037M9i) && csz.areEqual(this.A00, ((C4037M9i) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failed(error=", this.A00);
    }
}
