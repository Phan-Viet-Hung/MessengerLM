package X;

/* JADX INFO: renamed from: X.N3z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6151N3z implements NRR {
    public final NRT A00;

    public C6151N3z(NRT nrt) {
        this.A00 = nrt;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6151N3z) && this.A00.equals(((C6151N3z) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Uploading(uploadingState=", this.A00);
    }

    public C6151N3z() {
        this(N4D.A00);
    }
}
