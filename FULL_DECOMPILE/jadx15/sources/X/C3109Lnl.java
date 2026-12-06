package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3109Lnl extends 1NX {
    public int A00;
    public 1Rt A01;
    public C4731Maj A02;
    public C1739LCk A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public fum A07;
    public Yod A08;

    public 1Jx render(2Gk r70) {
        String str;
        C4799Mbq c4799Mbq;
        csz.A0q(r70, 0);
        r70.A09(-243209676, 0);
        try {
            M4I m4i = (M4I) C1618L7l.A01(r70, this, new Object[]{this.A08}, 49);
            r70.A07();
            r70.A09(-243209675, 0);
            i9f i9fVar = (i9f) C1618L7l.A01(r70, m4i, new Object[]{m4i}, 52);
            r70.A07();
            r70.A09(-243209674, 0);
            Boolean bool = (Boolean) C1618L7l.A01(r70, m4i, new Object[]{m4i != null ? m4i.A00 : null}, 50);
            boolean zBooleanValue = bool.booleanValue();
            r70.A07();
            r70.A09(-243209673, 0);
            MEK mek = (MEK) C1618L7l.A01(r70, m4i, new Object[]{m4i != null ? m4i.A00 : null}, 51);
            r70.A07();
            String str2 = (m4i == null || (c4799Mbq = m4i.A00) == null) ? null : c4799Mbq.A01;
            r70.A09(-243209672, 0);
            java.util.Map map = (java.util.Map) C1664L9f.A01(r70, i9fVar, this, new Object[]{i9fVar}, 155);
            r70.A07();
            r70.A09(-243209671, 0);
            2np r8 = Fv3.A0Q(r70, C1618L7l.A04(this, 53));
            r70.A09(-243209670, 0);
            int i = this.A00;
            Integer numValueOf = Integer.valueOf(i);
            M4O m4o = (M4O) C1664L9f.A01(r70, i9fVar, this, new Object[]{numValueOf, i9fVar}, 154);
            r70.A07();
            r70.A09(-243209669, 0);
            2Vw.A00(r70, new NLX(m4i, i9fVar, this, mek, str2, 5, zBooleanValue), new Object[]{numValueOf, i9fVar, bool, mek, str2});
            r70.A07();
            r70.A09(-243209668, 0);
            2Vw.A00(r70, C6571NMt.A02(r8, m4o, this, 90), new Object[]{numValueOf});
            r70.A07();
            r70.A09(-243209667, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r70, C1618L7l.A04(r70, 54), new Object[0]);
            r70.A09(1050434715, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r70, C1618L7l.A04(r70, 47), new Object[0]);
            r70.A09(1050434716, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A02(r70, C1618L7l.A04(m4o, 55), new Object[]{m4o != null ? ((MYH) m4o).A00 : null});
            r70.A07();
            r70.A09(1050434717, 0);
            Drawable drawableA03 = AbstractC5189MiZ.A00(r70, C1618L7l.A04(r70, 48), new Object[0]);
            1Rt r3 = this.A01;
            ArrayList arrayListA0z = 001.A0z();
            C6615NOm c6615NOmA04 = C6615NOm.A04(map, this, 38);
            L82 l82A01 = L82.A01(93);
            C1612L7f c1612L7fA03 = C1612L7f.A03(this, 81);
            csz.A0q(i9fVar, 0);
            csz.A0q(r3, 1);
            C3129Lo5 c3129Lo5 = new C3129Lo5();
            c3129Lo5.A04 = i9fVar;
            c3129Lo5.A03 = r3;
            c3129Lo5.A00 = i;
            c3129Lo5.A08 = c6615NOmA04;
            c3129Lo5.A02 = null;
            c3129Lo5.A01 = 2147483646;
            c3129Lo5.A09 = true;
            c3129Lo5.A06 = l82A01;
            c3129Lo5.A07 = c1612L7fA03;
            c3129Lo5.A05 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3129Lo5);
            if (mek == MEK.Loading || mek == MEK.RefreshLoading) {
                arrayListA0z.add(new iDD(Fv5.A0Q(AbstractC1600L6t.A0S(), 100.0f)));
            }
            20X r9 = 1Rt.A02;
            1Rt r13 = 2QL.A06(r9);
            long jA0G = 2J6.A0G();
            1Rt r25 = 20Y.A0S(C1612L7f.A00(AbstractC1602L6v.A0Z(drawableA00, 2QL.A0I(r13, 1S9.A06(2J6.A0L()), 1S9.A06(jA0G)), 2J6.A0A()), this, 82), "search");
            2JS r19 = 2JS.A04;
            2JR r30 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3429Lsv(adx.A0F, null, EnumC4247MHw.SIZE_24, EnumC4249MHy.OUTLINE, null, 0Rv.A0Y, 2ZT.A0I(r70, 2132037378), null, true));
            1Rt r58 = 20Y.A0R(Fv6.A0O(2QL.A08(2H1.A08(AbstractC1601L6u.A0X(r9, new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r19, r30, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), 100.0f), Fv8.A0o()), 2J6.A0K()), "composer");
            2JR r63 = 2JR.A05;
            ArrayList arrayListA0z3 = 001.A0z();
            ArrayList arrayListA0z4 = 001.A0z();
            if (m4o == null || (str = m4o.A04) == null) {
                str = "";
            }
            String strA0J = 2ZT.A0J(r70, str, 2132018557);
            MGV mgv = MGV.A03;
            MGY mgy = MGY.A0d;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            1Rt r10 = 2H1.A0M(2QL.A0Q(r9, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), Fv5.A0u());
            long jA0E = 2J6.A0E();
            1Rt r27 = C6615NOm.A01(20Y.A0S(20Y.A02(drawableA01, 2H1.A0t(r10, 1S9.A06(jA0E), 1S9.A06(jA0G), 1S9.A06(2J6.A0I()))), "ai_persona_start_text"), m4o, this, 39);
            1QN r28 = 1QN.A07;
            1RT r31 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z4.add(new C3489Ltt(truncateAt, null, r27, r28, null, r31, mgy, mgv, gqK, strA0J, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            Float fValueOf = Float.valueOf(0.0f);
            1Rt r11 = 2QL.A0Q(r9, (1S9) null, (Float) null, fValueOf, (Float) null);
            if (drawableA02 == null) {
                drawableA02 = drawableA03;
            }
            1Rt r47 = C6615NOm.A01(20Y.A0S(Fv6.A0X(20Y.A02(drawableA02, r11), jA0E), "ai_persona_start_voice"), m4o, this, 40);
            ArrayList arrayListA0z5 = 001.A0z();
            7HS r12 = (m4o == null || !m4o.A0C) ? 7HS.A1M : 7HS.A1u;
            long jA0J = 2J6.A0J();
            1Rt r14 = Fv4.A0S(r9, jA0J);
            MGY mgy2 = MGY.A2f;
            AbstractC1601L6u.A1R(r14, r12, AbstractC5346Mmq.A0N(r70, mgy2, null), arrayListA0z5);
            arrayListA0z5.add(new C3489Ltt(null, null, 2H1.A0I(2QL.A0Q(r9, (1S9) null, (Float) null, fValueOf, (Float) null), Fv6.A0u(4)), 1QN.A01, null, r31, mgy2, mgv, gqK, 2ZT.A0I(r70, 2132018556), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z4.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z3.add(new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            1Rt r20 = 20Y.A0R(2H1.A0F(2QL.A0R(r9, r19), Fv5.A0t()), "paginationDots");
            ArrayList arrayListA0z6 = 001.A0z();
            1Rt r5 = 2H1.A09(r9, jA0J);
            int size = i9fVar.size();
            int iA06 = AbstractC5346Mmq.A06(r70, MGY.A2M, null);
            int iA07 = AbstractC5346Mmq.A06(r70, MGY.A2N, null);
            C4435MPk c4435MPk = new C4435MPk();
            c4435MPk.A05 = 2;
            c4435MPk.A04 = 4;
            c4435MPk.A03 = 6;
            c4435MPk.A01 = 4;
            c4435MPk.A00 = iA06;
            c4435MPk.A02 = iA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C2903LkR c2903LkR = new C2903LkR();
            c2903LkR.A01 = size;
            c2903LkR.A00 = i;
            c2903LkR.A03 = c4435MPk;
            c2903LkR.A02 = r5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z6.add(c2903LkR);
            arrayListA0z3.add(new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            arrayListA0z.add(new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r63, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
