package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mmn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5343Mmn {
    public static final int A00(1js r2, MM5 mm5, 2Gk r4) {
        csz.A0o(r2);
        r4.A09(-1452570205, 0);
        try {
            return A02(r2, mm5.A00().A00, r4);
        } finally {
            r4.A07();
        }
    }

    @NeverInline
    public static final int A01(1js r3, 4sq r4, 1PS r5) {
        csz.A0o(r3);
        Context context = r5.A0B;
        if (context == null) {
            throw 001.A0P();
        }
        4MF r1 = (4MF) r5.A0L(4MF.class);
        if (r1 == null || !csz.areEqual(r1.A00, r4)) {
            r1 = 4MF.A00(r4);
        }
        return APm.A00(context, r3, r1);
    }

    public static final int A02(1js r3, 4sq r4, 2Gk r5) {
        csz.A0q(r3, 1);
        Context context = r5.A0D.A0B;
        r5.A09(-2069981133, 0);
        try {
            return 001.A00(A0G(r4, r5, C6616NOn.A02(r3, context, 17), new Object[]{context, r3}));
        } finally {
            r5.A07();
        }
    }

    public static int A03(1js r1, 1PS r2, 2Gk r3) {
        int iA02 = A02(r1, 4sq.A01(r2), r3);
        r3.A07();
        return iA02;
    }

    public static int A04(1js r1, 1PS r2, 2Gk r3) {
        int iA02 = A02(r1, 4sq.A01(r2), r3);
        r3.A07();
        return iA02;
    }

    public static final int A05(4sq r3, 4MH r4, 2Gk r5) {
        Context context = r5.A0D.A0B;
        r5.A09(1870134165, 0);
        try {
            return 001.A00(A0G(r3, r5, C6616NOn.A02(r4, context, 18), new Object[]{context, r4}));
        } finally {
            r5.A07();
        }
    }

    public static int A06(4MH r1, 1PS r2, 2Gk r3) {
        return A05(4sq.A01(r2), r1, r3);
    }

    public static final long A07(MM5 mm5, 5vf r3, 2Gk r4) {
        csz.A0o(r3);
        r4.A09(1044677953, 0);
        try {
            return A09(mm5.A00().A00, r3, r4);
        } finally {
            r4.A07();
        }
    }

    public static final long A08(MM5 mm5, 69D r3, 2Gk r4) {
        csz.A0o(r3);
        r4.A09(1148078967, 0);
        try {
            return A0A(mm5.A00().A00, r3, r4);
        } finally {
            r4.A07();
        }
    }

    public static final long A09(4sq r2, 5vf r3, 2Gk r4) {
        r4.A09(817819349, 0);
        try {
            return ((1S9) A0G(r2, r4, C6610NOh.A03(r3, 94), new Object[]{r3})).A00;
        } finally {
            r4.A07();
        }
    }

    public static final long A0A(4sq r2, 69D r3, 2Gk r4) {
        r4.A09(-1398153249, 0);
        try {
            return ((1S9) A0G(r2, r4, C6610NOh.A03(r3, 95), new Object[]{r3})).A00;
        } finally {
            r4.A07();
        }
    }

    public static long A0B(69D r1, 1PS r2, 2Gk r3) {
        long jA0A = A0A(4sq.A01(r2), r1, r3);
        r3.A07();
        return jA0A;
    }

    public static long A0C(69D r1, 1PS r2, 2Gk r3) {
        long jA0A = A0A(4sq.A01(r2), r1, r3);
        r3.A07();
        return jA0A;
    }

    public static final C1661L9c A0D(MM5 mm5, 5LO r3, 2Gk r4) {
        r4.A09(1922471265, 0);
        try {
            return A0E(mm5.A00().A00, r3, r4);
        } finally {
            r4.A07();
        }
    }

    public static final C1661L9c A0E(4sq r2, 5LO r3, 2Gk r4) {
        r4.A09(-350192971, 0);
        try {
            return (C1661L9c) A0G(r2, r4, C6610NOh.A03(r3, 93), new Object[]{r3});
        } finally {
            r4.A07();
        }
    }

    public static 1Rt A0F(1js r1, 1PS r2, 1Rt r3) {
        return 20Y.A0G(r3, A01(r1, 4sq.A01(r2), r2));
    }

    public static final Object A0G(4sq r4, 2Gk r5, Function1 function1, Object[] objArr) {
        4MF r3 = (4MF) r5.A0D.A0L(4MF.class);
        if (r3 == null || !csz.areEqual(r3.A00, r4)) {
            r3 = null;
        }
        r5.A09(-1614055557, 0);
        try {
            ArrayList arrayListA10 = 001.A10(3);
            arrayListA10.add(Boolean.valueOf(r3 != null));
            arrayListA10.add(r4);
            2pX.A00(objArr, arrayListA10);
            return 2Gp.A00(r5, C6571NMt.A02(r3, function1, r4, 8), arrayListA10.toArray(new Object[arrayListA10.size()]));
        } finally {
            r5.A07();
        }
    }

    public static void A0H(GradientDrawable gradientDrawable, 1js r2, 1PS r3) {
        gradientDrawable.setColor(A01(r2, 4sq.A01(r3), r3));
    }
}
