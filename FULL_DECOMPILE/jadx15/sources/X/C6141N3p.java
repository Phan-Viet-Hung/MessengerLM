package X;

/* JADX INFO: renamed from: X.N3p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6141N3p implements NRR {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6141N3p) && this.A00 == ((C6141N3p) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("Consent(cameraPermissionGranted=", this.A00);
    }
}
