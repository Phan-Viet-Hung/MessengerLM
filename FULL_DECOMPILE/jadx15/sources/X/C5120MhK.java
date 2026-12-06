package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MhK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5120MhK {
    public final Bitmap A00;
    public final Integer A01;
    public final String A02;

    public C5120MhK(Bitmap bitmap, Integer num, String str) {
        this.A01 = num;
        this.A00 = bitmap;
        this.A02 = str;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "RIGHT";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "CENTER";
            case 3:
                return "CAMERA_ROLL";
            default:
                return "LEFT";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5120MhK) {
                C5120MhK c5120MhK = (C5120MhK) obj;
                if (this.A01 != c5120MhK.A01 || !csz.areEqual(this.A00, c5120MhK.A00) || !csz.areEqual(this.A02, c5120MhK.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (((4HX.A06(num, A00(num)) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        Integer num = this.A01;
        Bitmap bitmap = this.A00;
        String str = this.A02;
        StringBuilder sbA0v = 001.A0v("MEmuPoseData(memuPose=");
        sbA0v.append(A00(num));
        sbA0v.append(", bitmap=");
        sbA0v.append(bitmap);
        return 4HX.A0l(", uploadHandle=", str, sbA0v);
    }
}
