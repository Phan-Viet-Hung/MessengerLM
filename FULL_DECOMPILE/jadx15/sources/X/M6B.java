package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6B extends AbstractC4951MeL {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M6B) && this.A00 == ((M6B) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("AllowMEmuCapture(cameraPermissionGranted=", this.A00);
    }
}
