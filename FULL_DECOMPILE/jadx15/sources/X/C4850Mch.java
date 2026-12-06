package X;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: renamed from: X.Mch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4850Mch {
    public Context A00;

    public static int A00(C4850Mch c4850Mch, 1js r2) {
        return 1k7.A02.A04(c4850Mch.A00, r2);
    }

    public int A01() {
        return A00(this, 1js.A1h);
    }

    public int A02() {
        return A00(this, 1js.A2C);
    }

    public Typeface A03(1PS r4) {
        Typeface typefaceA04 = 6jp.A04(r4.A0B, 4MF.A01(r4), MEL.HEADLINE4);
        if (typefaceA04 != null) {
            return typefaceA04;
        }
        Typeface typeface = Typeface.DEFAULT_BOLD;
        csz.A0b(typeface);
        return typeface;
    }

    public Typeface A04(1PS r4) {
        Typeface typefaceA04 = 6jp.A04(r4.A0B, 4MF.A01(r4), MEL.BODY4);
        if (typefaceA04 != null) {
            return typefaceA04;
        }
        Typeface typeface = Typeface.DEFAULT;
        csz.A0b(typeface);
        return typeface;
    }
}
