package X;

/* JADX INFO: renamed from: X.N3r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6143N3r implements NRR {
    public final NRP A00;
    public final NRS A01;
    public final boolean A02;
    public final boolean A03;

    public C6143N3r(NRP nrp, NRS nrs, boolean z, boolean z2) {
        this.A00 = nrp;
        this.A01 = nrs;
        this.A02 = z;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6143N3r) {
                C6143N3r c6143N3r = (C6143N3r) obj;
                if (!this.A00.equals(c6143N3r.A00) || !this.A01.equals(c6143N3r.A01) || this.A02 != c6143N3r.A02 || this.A03 != c6143N3r.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 2n6.A03(this.A02, 002.A05(this.A01, 18k.A07(this.A00))));
    }

    public String toString() {
        NRP nrp = this.A00;
        NRS nrs = this.A01;
        boolean z = this.A02;
        boolean z2 = this.A03;
        StringBuilder sbA0t = 001.A0t(nrp, "LiveCapture(liveCaptureState=");
        sbA0t.append(", detectorState=");
        sbA0t.append(nrs);
        sbA0t.append(", faceTracked=");
        sbA0t.append(z);
        return 7Bt.A0w(", requestCameraPermission=", sbA0t, z2);
    }
}
