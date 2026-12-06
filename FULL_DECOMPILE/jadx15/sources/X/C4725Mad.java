package X;

/* JADX INFO: renamed from: X.Mad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4725Mad {
    public final Boolean A00;

    public C4725Mad(Boolean bool) {
        this.A00 = bool;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4725Mad) && this.A00.equals(((C4725Mad) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("EdgeToEdgeUpdate(edgeToEdgeEnabled=", this.A00);
    }
}
