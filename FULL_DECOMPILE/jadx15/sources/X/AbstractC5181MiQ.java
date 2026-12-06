package X;

import android.graphics.Color;

/* JADX INFO: renamed from: X.MiQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5181MiQ {
    public static final 1Rt A00(4MF r10, 5eT r11, 1PS r12, 1Rt r13, float f) {
        csz.A0f(r10);
        G07 g07 = new G07(r12, f, 0);
        C2499LdA c2499LdAA0B = r10.A0B(r11);
        20X r7 = 1Rt.A02;
        long jA03 = Fv3.A03(c2499LdAA0B.A00);
        Color colorValueOf = Color.valueOf(Fv5.A01((1js) c2499LdAA0B.A01, r12));
        csz.A0a(colorValueOf);
        Color colorValueOf2 = Color.valueOf(colorValueOf.red(), colorValueOf.green(), colorValueOf.blue(), colorValueOf.alpha() / 0.039f);
        csz.A0a(colorValueOf2);
        int argb = colorValueOf2.toArgb();
        Color colorValueOf3 = Color.valueOf(Fv5.A01((1js) c2499LdAA0B.A02, r12));
        csz.A0a(colorValueOf3);
        Color colorValueOf4 = Color.valueOf(colorValueOf3.red(), colorValueOf3.green(), colorValueOf3.blue(), colorValueOf3.alpha() / 0.19f);
        csz.A0a(colorValueOf4);
        return r13.A00(20Y.A07(g07, r7, argb, colorValueOf4.toArgb(), jA03));
    }

    public static 1Rt A01(5eT r1, 1PS r2, 1Rt r3, float f) {
        csz.A0o(r2);
        return A00(4MF.A01(r2), r1, r2, r3, f);
    }

    public static void A02(5eT r2, 3DF r3, 1PS r4, float f) {
        2Ii.A00(r3, A00(4MF.A01(r4), r2, r4, 1Rt.A02, f));
    }
}
