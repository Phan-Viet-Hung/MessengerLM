package X;

import android.graphics.Color;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LwY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3652LwY extends 579 {
    public float A00;
    public int A01;
    public 1Rt A02;
    public boolean A03;

    public 2L5 A08(2Ks r11) {
        int iRgb;
        int[] iArr;
        float f;
        csz.A0q(r11, 0);
        int i = this.A01;
        if (this.A03) {
            iRgb = -1;
            iArr = new int[]{1xk.A03(0.05f, i, -1), 1xk.A03(0.09f, i, -1), 0};
            f = 0.12f;
        } else {
            iRgb = Color.rgb(101, 104, 108);
            iArr = new int[]{1xk.A03(0.07f, i, iRgb), 1xk.A03(0.1f, i, iRgb), 0};
            f = 0.17f;
        }
        iArr[2] = 1xk.A03(f, i, iRgb);
        1RY r3 = new 1RY(0, 0);
        1RG r2 = AbstractC1602L6v.A0o(r11, new 1Rc(1SN.A00, C5871Mwu.A00, (Function1) null, 3, false), C6616NOn.A02(iArr, this, 84));
        20X r1 = this.A02;
        if (r1 == null) {
            r1 = 1Rt.A02;
        }
        return AbstractC1600L6t.A0Q(Fv5.A0R(r1, 68.0f), r3, r2);
    }
}
