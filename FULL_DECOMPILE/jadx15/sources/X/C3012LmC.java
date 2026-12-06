package X;

import com.meta.arenafoa.market.models.ArenaCategoryRef;
import com.meta.arenafoa.market.models.ArenaMarket;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3012LmC extends 1NX {
    public MCS A00;
    public MCS A01;
    public ArenaMarket A02;
    public Float A03;
    public String A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    /* JADX WARN: Code duplicated, block: B:62:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d0  */
    public 1Jx render(2Gk r34) {
        String str;
        20X r4;
        Float fValueOf;
        Float f;
        float fFloatValue;
        8f0 c2952LlE;
        ArrayList arrayListA0z;
        String str2;
        csz.A0q(r34, 0);
        ArenaMarket arenaMarket = this.A02;
        2Qp r0 = MVQ.A00;
        String str3 = arenaMarket.A0G;
        String str4 = arenaMarket.A0H;
        String str5 = arenaMarket.A0F;
        String str6 = arenaMarket.A0O;
        if (str6 != null) {
            String str7 = arenaMarket.A0P;
            csz.A0n(str6);
            ArenaCategoryRef arenaCategoryRef = new ArenaCategoryRef();
            arenaCategoryRef.A02 = str6;
            arenaCategoryRef.A03 = str7;
            arenaCategoryRef.A01 = null;
            arenaCategoryRef.A00 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        csz.A0q(str3, 0);
        if (str4 == null || QJX.A19(str4)) {
            str4 = this.A04;
        }
        String str8 = arenaMarket.A0S;
        if (str8 == null || QJX.A19(str8) ? (str8 = arenaMarket.A0P) == null || QJX.A19(str8) : (str2 = arenaMarket.A0R) == null || QJX.A19(str2)) {
            str8 = null;
        }
        String str9 = arenaMarket.A0S;
        if (str9 == null || QJX.A19(str9)) {
            str = arenaMarket.A0H;
            if (str == null || QJX.A19(str)) {
                str = null;
            }
        } else {
            str = arenaMarket.A0R;
            if (str == null || QJX.A19(str)) {
                str = str9;
            }
        }
        try {
            if (str8 != null) {
                if (str == null) {
                }
                r4 = 1Rt.A02;
                fValueOf = Float.valueOf(1.0f);
                1Rt r19 = 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null);
                f = this.A03;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 24.0f;
                }
                r34.A09(-1905766851, 0);
                AbstractC4939Me9.A01(r34, MGS.A0D);
                r34.A07();
                long jA0d = 2J6.A0d(8);
                r34.A09(-1905766850, 0);
                2Gp.A00(r34, new C6515NKp(r34, jA0d, 3), new Object[0]);
                r34.A07();
                1PS r14 = r34.A0D;
                float fA0B = AbstractC1602L6v.A0B(r14, jA0d);
                r34.A09(-1905766849, 0);
                2Qp r13 = (2Qp) 2Gp.A00(r34, new C6552NMa(this, fA0B, 13), new Object[]{false, Float.valueOf(fA0B)});
                r34.A07();
                r34.A09(-1905766848, 0);
                Fqo fqoA0U = AbstractC1602L6v.A0U(r34, new C6508NKh(str5, 6), new Object[]{str5});
                if (str5 != null || str5.length() == 0) {
                    String strA0i = Dhg.A0i(2aC.A07(str4, 3));
                    if (QJX.A19(str4)) {
                        str4 = str3;
                    }
                    int i = AbstractC4594MVt.A00[MQV.A00(str4.hashCode(), 8)];
                    long jA03 = Fv3.A03(fFloatValue);
                    1S9 r15 = 1S9.A06(2J6.A0b(9.0f));
                    MGR mgr = MGR.A03;
                    c2952LlE = new C2952LlE();
                    c2952LlE.A04 = strA0i;
                    c2952LlE.A00 = i;
                    c2952LlE.A01 = jA03;
                    c2952LlE.A02 = r15;
                    c2952LlE.A03 = mgr;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    8f2 r1 = Fv9.A0J(r13, fqoA0U, r14);
                    Fv6.A1B(r1, C3384LsC.A06, fFloatValue);
                    r1.A0B();
                    c2952LlE = r1.A00;
                    csz.A0p(c2952LlE);
                }
                2JS r21 = 2JS.A04;
                1Rt r16 = Fv6.A0M(r4, jA0d);
                arrayListA0z = 001.A0z();
                long jA04 = Fv3.A03(fFloatValue / 2.0f);
                boolean z = this.A05;
                C2951LlD c2951LlD = new C2951LlD();
                c2951LlD.A02 = c2952LlE;
                c2951LlD.A00 = fFloatValue;
                c2951LlD.A01 = jA04;
                c2951LlD.A03 = r4;
                c2951LlD.A04 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2951LlD);
                arrayListA0z.add(new 2IP(2H1.A0E(r4, jA0d), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z.add(AbstractC5293Mln.A03(r19, this.A00, str8, 0Rv.A1G));
                if (str != null) {
                    arrayListA0z.add(AbstractC5293Mln.A03(2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null), this.A01, 2ZT.A0J(r34, str, 2132019145), 0Rv.A15));
                }
                return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            str8 = str;
            if (str == null) {
                str8 = str4;
            }
            AbstractC4939Me9.A01(r34, MGS.A0D);
            r34.A07();
            long jA0d2 = 2J6.A0d(8);
            r34.A09(-1905766850, 0);
            2Gp.A00(r34, new C6515NKp(r34, jA0d2, 3), new Object[0]);
            r34.A07();
            1PS r17 = r34.A0D;
            float fA0B2 = AbstractC1602L6v.A0B(r17, jA0d2);
            r34.A09(-1905766849, 0);
            2Qp r18 = (2Qp) 2Gp.A00(r34, new C6552NMa(this, fA0B2, 13), new Object[]{false, Float.valueOf(fA0B2)});
            r34.A07();
            r34.A09(-1905766848, 0);
            Fqo fqoA0U2 = AbstractC1602L6v.A0U(r34, new C6508NKh(str5, 6), new Object[]{str5});
            if (str5 != null) {
                String strA0i2 = Dhg.A0i(2aC.A07(str4, 3));
                if (QJX.A19(str4)) {
                    str4 = str3;
                }
                int i2 = AbstractC4594MVt.A00[MQV.A00(str4.hashCode(), 8)];
                long jA05 = Fv3.A03(fFloatValue);
                1S9 r110 = 1S9.A06(2J6.A0b(9.0f));
                MGR mgr2 = MGR.A03;
                c2952LlE = new C2952LlE();
                c2952LlE.A04 = strA0i2;
                c2952LlE.A00 = i2;
                c2952LlE.A01 = jA05;
                c2952LlE.A02 = r110;
                c2952LlE.A03 = mgr2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                String strA0i3 = Dhg.A0i(2aC.A07(str4, 3));
                if (QJX.A19(str4)) {
                    str4 = str3;
                }
                int i3 = AbstractC4594MVt.A00[MQV.A00(str4.hashCode(), 8)];
                long jA06 = Fv3.A03(fFloatValue);
                1S9 r111 = 1S9.A06(2J6.A0b(9.0f));
                MGR mgr3 = MGR.A03;
                c2952LlE = new C2952LlE();
                c2952LlE.A04 = strA0i3;
                c2952LlE.A00 = i3;
                c2952LlE.A01 = jA06;
                c2952LlE.A02 = r111;
                c2952LlE.A03 = mgr3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            2JS r22 = 2JS.A04;
            1Rt r112 = Fv6.A0M(r4, jA0d2);
            arrayListA0z = 001.A0z();
            long jA07 = Fv3.A03(fFloatValue / 2.0f);
            boolean z2 = this.A05;
            C2951LlD c2951LlD2 = new C2951LlD();
            c2951LlD2.A02 = c2952LlE;
            c2951LlD2.A00 = fFloatValue;
            c2951LlD2.A01 = jA07;
            c2951LlD2.A03 = r4;
            c2951LlD2.A04 = z2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2951LlD2);
            arrayListA0z.add(new 2IP(2H1.A0E(r4, jA0d2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(AbstractC5293Mln.A03(r19, this.A00, str8, 0Rv.A1G));
            if (str != null) {
                arrayListA0z.add(AbstractC5293Mln.A03(2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null), this.A01, 2ZT.A0J(r34, str, 2132019145), 0Rv.A15));
            }
            return new 2JV(r112, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
        str = null;
        r4 = 1Rt.A02;
        fValueOf = Float.valueOf(1.0f);
        1Rt r113 = 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null);
        f = this.A03;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 24.0f;
        }
        r34.A09(-1905766851, 0);
    }
}
