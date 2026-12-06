package X;

import android.content.Context;
import android.text.TextUtils;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LpO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3210LpO extends 1NX {
    public ArenaMarketOutcome A00;

    public static final 2JV A03(MCS mcs, MCS mcs2, String str, String str2, String str3) {
        MCS mcs3 = mcs;
        MCS mcs4 = mcs2;
        2JS r12 = 2JS.A04;
        2JR r25 = 2JR.A08;
        20X r4 = 1Rt.A02;
        1Rt r19 = 2H1.A0V(r4, Fv5.A0s());
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A01;
        MCS mcs5 = MCS.TEXT_PRIMARY;
        Float fA0a = AbstractC1604L6x.A0a(AbstractC5293Mln.A04(2H1.A0O(2QL.A0Q(r4, (1S9) null, (Float) null, ANR.A0i(), (Float) null), Fv5.A0m()), str, num), arrayListA0z);
        1Rt r7 = 2QL.A0Q(r4, (1S9) null, (Float) null, fA0a, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num2 = 0Rv.A0C;
        if (mcs3 == null) {
            mcs3 = mcs5;
        }
        arrayListA0z2.add(AbstractC5293Mln.A02(TextUtils.TruncateAt.END, 2QL.A0Q(r4, (1S9) null, (Float) null, fA0a, (Float) null).A00(r4), null, mcs3, str2, num2, 1, true));
        if (str3 != null) {
            if (mcs4 == null) {
                mcs4 = MCS.TEXT_TERTIARY;
            }
            arrayListA0z2.add(AbstractC5293Mln.A03(r4, mcs4, str3, num));
        }
        arrayListA0z.add(new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r12, r25, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r39) {
        int i;
        C5221Mk0 c5221Mk0;
        long j;
        String strA0x;
        csz.A0q(r39, 0);
        ArenaMarketOutcome arenaMarketOutcome = this.A00;
        int iA01 = 18n.A01(arenaMarketOutcome.A08);
        int i2 = arenaMarketOutcome.A01;
        int i3 = (arenaMarketOutcome.A00 * 100) / 10000;
        if (i3 < 1) {
            i3 = 1;
        }
        float f = 100.0f / i3;
        int i4 = arenaMarketOutcome.A03;
        float f2 = (i4 <= 0 || iA01 <= 0) ? 0.0f : i4 / iA01;
        float f3 = f - f2;
        int i5 = i2 - iA01;
        r39.A09(-76223639, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r39, MCS.SURFACE_CARD);
            r39.A09(-76223638, 0);
            AbstractC5293Mln.A01(r39, MCS.BUTTON_PRIMARY_BG);
            r39.A07();
            r39.A09(-76223637, 0);
            AbstractC5293Mln.A01(r39, MCS.BUTTON_SECONDARY_BG);
            r39.A07();
            r39.A09(-76223636, 0);
            AbstractC5293Mln.A01(r39, MCS.ICON_PRIMARY);
            20X r6 = Fv3.A0R(r39);
            1Rt r5 = 20Y.A0G(r6, iA00);
            AU4 au4 = AU3.A00;
            1Rt r7 = Fv6.A0U(r5, 2J6.A0J());
            1S9 r1 = Fv5.A0l();
            long jA0G = 2J6.A0G();
            1Rt r28 = 2H1.A0m(r7, r1, 1S9.A06(jA0G));
            1Rz r8 = Fv3.A0a();
            r8.A00(AbstractC5293Mln.A04(2H1.A0R(r6, Fv5.A0t()), 2ZT.A0I(r39, 2132019123), 0Rv.A0N));
            String strA0x2 = null;
            r8.A00(A03(null, null, 2ZT.A0I(r39, 2132019122), arenaMarketOutcome.A0G, null));
            if (iA01 > 0) {
                r8.A00(A03(null, null, 2ZT.A0I(r39, 2132019112), AbstractC1604L6x.A0e(Fv7.A08(r39), r39, iA01, 2132019111), null));
            }
            if (f2 > 0.0f) {
                String strA0I = 2ZT.A0I(r39, 2132019120);
                Context context = r39.A0D.A0B;
                String strA0J = 2ZT.A0J(r39, HA9.A00(18l.A0A(context), f), 2132019121);
                String strA00 = HA9.A00(18l.A0A(context), Math.abs(f3));
                if (strA00.equals(HA9.A00(18l.A0A(context), 0.0f))) {
                    strA0x = null;
                } else {
                    strA0x = 4HW.A0x(context, strA00, f3 > 0.0f ? 2132019118 : 2132019115);
                }
                r8.A00(A03(null, null, strA0I, strA0J, strA0x));
            }
            if (i2 > 0) {
                Context context2 = r39.A0D.A0B;
                String strA0e = AbstractC1604L6x.A0e(18l.A0A(context2), r39, i2, 2132019126);
                String strA0I2 = 2ZT.A0I(r39, 2132019114);
                MCS mcs = i5 >= 0 ? MCS.TEXT_SUCCESS : MCS.TEXT_ERROR;
                if (iA01 > 0 && i5 != 0) {
                    if (i5 > 0) {
                        i = 2132019117;
                        c5221Mk0 = new C5221Mk0(HA9.A01(18l.A0A(context2)));
                        j = i5;
                    } else {
                        i = 2132019116;
                        c5221Mk0 = new C5221Mk0(HA9.A01(18l.A0A(context2)));
                        j = -i5;
                    }
                    strA0x2 = 4HW.A0x(context2, C5221Mk0.A00(c5221Mk0, j), i);
                }
                r8.A00(A03(mcs, i5 >= 0 ? MCS.TEXT_SUCCESS : MCS.TEXT_ERROR, strA0I2, strA0e, strA0x2));
            }
            return new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2JV(Fv6.A0R(r6, jA0G), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, Fv3.A0a().A00, false), r8), false);
        } catch (Throwable th) {
            r39.A07();
            throw th;
        }
    }
}
