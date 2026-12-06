package X;

import android.graphics.RectF;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPO {
    public int A00;
    public int A01;
    public RectF A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPO) {
                MPO mpo = (MPO) obj;
                if (!csz.areEqual(this.A04, mpo.A04) || !csz.areEqual(this.A02, mpo.A02) || this.A01 != mpo.A01 || this.A00 != mpo.A00 || !csz.areEqual(this.A03, mpo.A03) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, (((002.A05(this.A02, 18k.A0A(this.A04)) + this.A01) * 31) + this.A00) * 31) * 31;
    }

    public String toString() {
        String str = this.A04;
        RectF rectF = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        String str2 = this.A03;
        StringBuilder sbA0w = 001.A0w("FaceSwapGenerationParams(sourceImageId=", str);
        sbA0w.append(", targetFaceBox=");
        sbA0w.append(rectF);
        sbA0w.append(", imageWidth=");
        sbA0w.append(i);
        sbA0w.append(", imageHeight=");
        sbA0w.append(i2);
        AbstractC1604L6x.A13(", memuProfileId=", str2, null, sbA0w);
        return 4HX.A0l(", requestId=", (String) null, sbA0w);
    }
}
