package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.MiX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5187MiX {
    public static final Drawable A00(65P r1, String str, int i) {
        csz.A0n(r1);
        csz.A0o(str);
        Integer numA02 = A02(str);
        if (numA02 == null) {
            return null;
        }
        Drawable drawableA0C = AbstractC1601L6u.A0C(r1, numA02.intValue());
        drawableA0C.setTint(i);
        return drawableA0C;
    }

    public static final 9A6 A01(65P r3, int i, long j) {
        9A6 r2 = Fv6.A0j();
        r2.setColor(i);
        r2.setCornerRadius(AbstractC1600L6t.A08(r3.Ctt(), 1, j));
        return r2;
    }

    public static final Integer A02(String str) {
        C4744Maw c4744Maw;
        csz.A0n(str);
        csz.A0n(str);
        String strA12 = 4HW.A12(str);
        if (strA12 == null || !strA12.equalsIgnoreCase("yes")) {
            String strA13 = 4HW.A12(str);
            if (strA13 == null || !strA13.equalsIgnoreCase("no")) {
                return null;
            }
            c4744Maw = MWB.A0A;
        } else {
            c4744Maw = MWB.A00;
        }
        return Integer.valueOf(c4744Maw.A01);
    }
}
