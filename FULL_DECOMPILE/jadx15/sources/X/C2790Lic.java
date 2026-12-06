package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import com.meta.arenafoa.takes.model.ArenaTake;
import com.meta.arenafoa.takes.model.ArenaTakeMarketContext;
import com.meta.arenafoa.takes.model.ArenaTakePositionTotals;
import com.meta.arenafoa.takes.model.ArenaTakeTicket;
import com.meta.arenafoa.takes.model.ArenaTakeTrade;
import java.math.BigDecimal;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2790Lic extends 1NX {
    public int A00;
    public ArenaMarketOutcome A01;
    public ArenaTake A02;

    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea A[PHI: r6
      0x00ea: PHI (r6v18 java.lang.String) = (r6v4 java.lang.String), (r6v19 java.lang.String) binds: [B:49:0x0106, B:39:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x010c A[PHI: r6
      0x010c: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v18 java.lang.String), (r6v18 java.lang.String) binds: [B:49:0x0106, B:41:0x00ec, B:43:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x018d  */
    public 1Jx render(2Gk r50) {
        String strA00;
        String str;
        String str2;
        String str3;
        MCH mch;
        Integer num;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        Integer num2;
        csz.A0q(r50, 0);
        r50.A09(-266491191, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r50, MCS.SURFACE_INSET);
            r50.A09(-266491190, 0);
            int iA06 = 1xk.A06(AbstractC5293Mln.A00(r50, MCS.DIVIDER), 128);
            r50.A09(-266491189, 0);
            MCS mcs = MCS.TEXT_SUCCESS;
            int iA01 = AbstractC5293Mln.A00(r50, mcs);
            float fA00 = Fv3.A00(r50, 2J6.A0E());
            int iA02 = Fv4.A01(r50, 1);
            r50.A09(-266491188, 0);
            9A6 r14 = AbstractC1602L6v.A0g(r50, new NL3(iA00, iA02, iA06, 1, fA00), new Object[]{Integer.valueOf(iA00), Integer.valueOf(iA06), Float.valueOf(fA00), Integer.valueOf(iA02)});
            r50.A09(-266491187, 0);
            Drawable drawableA06 = Fv6.A06(r50, new L7X(r50, iA01, 29), new Object[]{Integer.valueOf(iA01)});
            csz.A0p(drawableA06);
            ArenaTake arenaTake = this.A02;
            ArenaTakeMarketContext arenaTakeMarketContext = arenaTake.A0C;
            C4744Maw c4744Maw = null;
            if (arenaTakeMarketContext == null || (mch = arenaTakeMarketContext.A00) == MCH.RESOLVED || mch == MCH.SETTLED) {
                strA00 = null;
            } else {
                ArenaTakeTicket arenaTakeTicket = arenaTake.A0F;
                if (arenaTakeTicket == null || (num = arenaTakeTicket.A02) == null) {
                    MBQ mbq = arenaTake.A05;
                    if (mbq == MBQ.REFUNDED) {
                        num = 0Rv.A0Y;
                    } else if (mbq == MBQ.WON) {
                        num = 0Rv.A01;
                    } else {
                        num = mbq == MBQ.LOST ? 0Rv.A0C : 0Rv.A00;
                    }
                }
                if (num == 0Rv.A0Y) {
                    strA00 = null;
                } else {
                    ArenaTakeTrade arenaTakeTrade = arenaTake.A0G;
                    if (arenaTakeTrade != null) {
                        numValueOf2 = arenaTakeTrade.A01;
                        numValueOf = arenaTakeTrade.A02;
                    } else if (!arenaTake.A0i || (arenaTakePositionTotals = arenaTake.A0D) == null) {
                        Integer num3 = arenaTake.A0M;
                        numValueOf = null;
                        if (num3 == null || (iIntValue = num3.intValue()) <= 0) {
                            numValueOf2 = null;
                        } else {
                            long j = ((long) iIntValue) * 10;
                            if (j > 2147483647L) {
                                j = 2147483647L;
                            }
                            numValueOf2 = Integer.valueOf((int) j);
                        }
                        Integer num4 = arenaTake.A0J;
                        if ((num4 == null || num4.intValue() <= 0) && ((num4 = arenaTake.A0K) == null || num4.intValue() <= 0)) {
                            num4 = null;
                        }
                        if (numValueOf2 != null && num4 != null) {
                            long jRound = Math.round((((double) numValueOf2.intValue()) * 10000.0d) / ((double) num4.intValue()));
                            if (jRound > 2147483647L) {
                                jRound = 2147483647L;
                            }
                            numValueOf = Integer.valueOf((int) jRound);
                        }
                    } else {
                        num2 = arenaTakePositionTotals.A01;
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            Resources resourcesA08 = Fv7.A08(r50);
                            BigDecimal bigDecimal = C5221Mk0.A01;
                            strA00 = C5221Mk0.A00(new C5221Mk0(HA9.A01(resourcesA08)), iIntValue2);
                        } else {
                            strA00 = null;
                        }
                    }
                    ArenaTakePositionTotals arenaTakePositionTotals = new ArenaTakePositionTotals();
                    arenaTakePositionTotals.A00 = numValueOf2;
                    arenaTakePositionTotals.A01 = numValueOf;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    num2 = arenaTakePositionTotals.A01;
                    if (num2 != null) {
                        int iIntValue3 = num2.intValue();
                        Resources resourcesA09 = Fv7.A08(r50);
                        BigDecimal bigDecimal2 = C5221Mk0.A01;
                        strA00 = C5221Mk0.A00(new C5221Mk0(HA9.A01(resourcesA09)), iIntValue3);
                    } else {
                        strA00 = null;
                    }
                }
            }
            ArenaMarketOutcome arenaMarketOutcome = this.A01;
            if (arenaMarketOutcome == null || (str = arenaMarketOutcome.A0G) == null || QJX.A19(str)) {
                str = arenaTake.A0V;
                if (str == null || QJX.A19(str)) {
                    str = arenaTake.A0W;
                }
                if (arenaMarketOutcome != null) {
                    str2 = arenaMarketOutcome.A0E;
                    if (str2 != null || QJX.A19(str2)) {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
            } else {
                str2 = arenaMarketOutcome.A0E;
                if (str2 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
            }
            r50.A09(-266491186, 0);
            int i = this.A00;
            int iA03 = AbstractC5293Mln.A00(r50, i == 0 ? MCS.BUTTON_SECONDARY_BG : MCS.BUTTON_TERTIARY_BG);
            r50.A09(-266491185, 0);
            int iA04 = AbstractC5293Mln.A00(r50, i == 0 ? MCS.ACCENT : MCS.TEXT_PRIMARY);
            r50.A09(-266491184, 0);
            Fqo fqo = (Fqo) 2Gp.A00(r50, new C6508NKh(str2, 7), new Object[]{str2});
            r50.A07();
            r50.A09(-266491183, 0);
            Drawable drawableA07 = Fv6.A06(r50, new NMK(r50, str, iA04, 6), new Object[]{str, Integer.valueOf(iA04)});
            2JS r32 = 2JS.A04;
            long jA09 = 2J6.A09();
            1S9 r39 = 1S9.A06(jA09);
            20X r5 = 1Rt.A02;
            1Rt r38 = 20Y.A02(r14, Fv6.A0e(2H1.A0M(AbstractC1604L6x.A0H(r5), 1S9.A06(jA09)), 1S9.A06(jA09), jA09));
            ArrayList arrayListA0z = 001.A0z();
            long jA0G = 2J6.A0G();
            String strA01 = AbstractC5002MfB.A00(str);
            CallerContext callerContext = MVR.A00;
            if (arenaMarketOutcome == null || arenaMarketOutcome.A0C == null || (str3 = arenaMarketOutcome.A0E) == null || str3.length() == 0) {
                str2 = null;
            }
            csz.A0n(str);
            String strA12 = 4HW.A12(str);
            if (strA12 != null && strA12.equalsIgnoreCase("yes")) {
                c4744Maw = MWB.A00;
            }
            Integer num5 = 0Rv.A1G;
            MCS mcs2 = MCS.TEXT_PRIMARY;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            long jA0d = 2J6.A0d(2);
            long jA07 = ANS.A07();
            C3193Lp7 c3193Lp7 = new C3193Lp7();
            c3193Lp7.A0O = str;
            c3193Lp7.A00 = 28.0f;
            c3193Lp7.A08 = jA0G;
            c3193Lp7.A02 = iA04;
            c3193Lp7.A01 = iA03;
            c3193Lp7.A0M = strA01;
            c3193Lp7.A03 = iA03;
            c3193Lp7.A04 = iA04;
            c3193Lp7.A0E = callerContext;
            c3193Lp7.A07 = iA04;
            c3193Lp7.A06 = iA04;
            c3193Lp7.A0F = fqo;
            c3193Lp7.A0N = str2;
            c3193Lp7.A0C = drawableA07;
            c3193Lp7.A0I = c4744Maw;
            c3193Lp7.A0P = false;
            c3193Lp7.A0L = num5;
            c3193Lp7.A0H = mcs2;
            c3193Lp7.A05 = 2;
            c3193Lp7.A0D = truncateAt;
            c3193Lp7.A0J = null;
            c3193Lp7.A0K = null;
            c3193Lp7.A0A = jA0d;
            c3193Lp7.A09 = jA07;
            c3193Lp7.A0B = jA07;
            c3193Lp7.A0Q = true;
            c3193Lp7.A0G = r5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            ArrayList arrayList = arrayListA0z;
            arrayList.add(c3193Lp7);
            if (strA00 != null) {
                1S9 r28 = Fv5.A0r();
                1Rt r27 = Fv4.A0X(2QL.A0Q(r5, (1S9) null, (Float) null, ANR.A0i(), (Float) null), r50, strA00, 2132019190);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(AbstractC5293Mln.A02(null, 2Jv.A03(r5), null, mcs, 2ZT.A0J(r50, strA00, 2132030253), num5, Integer.MAX_VALUE, false));
                Fv4.A0v(drawableA06, 2Jv.A03(Fv4.A0S(r5, jA0G)), arrayListA0z2);
                2JV r2 = new 2JV(r27, r28, (1S9) null, (1S9) null, (2JS) null, r32, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                arrayList = arrayListA0z;
                arrayList.add(r2);
            }
            return new 2JV(r38, r39, (1S9) null, (1S9) null, (2JS) null, r32, (2JR) null, (5tT) null, (String) null, arrayList, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
