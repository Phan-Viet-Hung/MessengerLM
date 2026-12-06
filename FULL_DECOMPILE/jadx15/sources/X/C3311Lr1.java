package X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3311Lr1 extends 1NX {
    public MigColorScheme A00;
    public Boolean A01;
    public Function1 A02;
    public boolean A03;

    public static final 2JV A03(1Jx r34, 1Jx r35, 2Gk r36, C3311Lr1 c3311Lr1, int i, boolean z) {
        2JS r33 = 2JS.A04;
        20X r3 = 1Rt.A02;
        1Rt r0 = Fv3.A0U(20Y.A0T(2H1.A0U(Fv5.A0R(Fv4.A0P(r3, 224.0f), 52.0f), Fv8.A0n()), new Fvw(6, c3311Lr1, z)));
        Boolean bool = c3311Lr1.A01;
        if (bool != null) {
            r0 = 20Y.A0g(r0, bool.equals(Boolean.valueOf(z)));
        }
        ArrayList arrayListA0w = 18l.A0w(r34);
        String strA0I = 2ZT.A0I(r36, i);
        20V r13 = 20V.A02;
        2QF r11 = 2QF.A0B;
        MigColorScheme migColorScheme = c3311Lr1.A00;
        Float fValueOf = Float.valueOf(1.0f);
        1Rt r8 = 2QL.A0Q(r3, (1S9) null, fValueOf, fValueOf, (Float) null);
        Fv6.A1a(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r8, (2Qs) null, 2QN.A04, r11, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false), r35, arrayListA0w);
        return new 2JV(r0, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
    }

    public 1Jx render(2Gk r25) {
        C2669Lgf c2669Lgf;
        csz.A0q(r25, 0);
        r25.A09(-1522704690, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r25, new Hib(r25, 134), new Object[0]);
            MigColorScheme migColorScheme = this.A00;
            1i4 r7 = 1i4.A1o;
            1zw r4 = 1zw.A05;
            2HT r9 = 2HT.A0J;
            20X r0 = 1Rt.A02;
            2QH r12 = 2QH.A05;
            C2669Lgf c2669LgfA0k = Fv6.A0k(r7, r4, 2H1.A0I(r0, 1S9.A07(r12)), r9, migColorScheme);
            1Rt r8 = Fv4.A0S(r0, 2J6.A0Y());
            1Rt r14 = 2H1.A0M(r8, 1S9.A07(r12));
            if (drawableA07 != null) {
                r14 = 20Y.A02(drawableA07, r14);
            }
            2IP r13 = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            Boolean bool = this.A01;
            if (18m.A1V(bool, true)) {
                c2669Lgf = c2669LgfA0k;
            } else if (this.A03) {
                1Rt r3 = 2H1.A0I(r0, 1S9.A07(r12));
                c2669Lgf = new C2669Lgf();
                c2669Lgf.A01 = migColorScheme;
                c2669Lgf.A00 = r3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c2669Lgf = null;
            }
            2JV r6 = A03(r13, c2669Lgf, r25, this, 2132020782, true);
            if (bool == null) {
                return r6;
            }
            ArrayList arrayListA0z = 001.A0z();
            8zP r16 = new 8zP(ImageView.ScaleType.FIT_CENTER, 1i4.A3N, 1zw.A07, 2H1.A0M(r8, 1S9.A07(r12)), r9, migColorScheme, 0Rv.A00);
            C2669Lgf c2669Lgf2 = null;
            if (!bool.booleanValue()) {
                c2669Lgf2 = c2669LgfA0k;
            }
            arrayListA0z.add(A03(r16, c2669Lgf2, r25, this, 2132020864, false));
            Fv4.A1J(Fv4.A0P(r0, 224.0f), migColorScheme, arrayListA0z, 0);
            arrayListA0z.add(r6);
            return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
