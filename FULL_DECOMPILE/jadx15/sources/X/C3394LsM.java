package X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LsM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3394LsM extends 1NX {
    public Handler A00;
    public FbUserSession A01;
    public 8C4 A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;

    public static final String A03(C3394LsM c3394LsM) {
        8C4 r2 = c3394LsM.A02;
        ekA ekaA02 = r2.A02();
        int iA04 = ekaA02 != null ? ekaA02.A04() : 1;
        ekA ekaA03 = r2.A02();
        int iRound = Math.round((iA04 - (ekaA03 != null ? ekaA03.A05() : 0)) / 1000.0f);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iRound / 60), Integer.valueOf(iRound % 60));
        csz.A0a(strLocaleSafe);
        return strLocaleSafe;
    }

    public 1Jx render(2Gk r66) {
        String str;
        58O r0;
        4wA r1;
        csz.A0q(r66, 0);
        ekA ekaA02 = this.A02.A02();
        if (ekaA02 == null || (r0 = ekaA02.A05) == null || (r1 = ((4w8) r0).A05) == null || (str = r1.A0C) == null) {
            str = "";
        }
        r66.A09(-1421786721, 0);
        try {
            C1629L7w c1629L7wA03 = C1629L7w.A03(this, 25);
            Object[] objArr = 1OA.A00;
            2Vu r7 = 2Vk.A01(r66, c1629L7wA03, objArr);
            Boolean bool = (Boolean) Fv4.A0i(r66, r7);
            boolean zBooleanValue = bool.booleanValue();
            r66.A09(-1421786720, 0);
            1iX r22 = (1iX) 2Gp.A00(r66, C6565NMn.A00(this, 8, zBooleanValue), new Object[]{bool});
            r66.A07();
            r66.A09(-1421786719, 0);
            2Vu r19 = ANR.A0U(r66, C1629L7w.A03(this, 27), objArr);
            r66.A09(-1421786718, 0);
            2Vu r18 = ANR.A0U(r66, C1629L7w.A03(this, 26), objArr);
            NBV nbv = new NBV(r7, r19, r18, this);
            r66.A09(-1421786717, 0);
            C6569NMr.A04(r66, nbv, this, new Object[]{this.A00}, 49);
            20X r10 = Fv3.A0R(r66);
            MigColorScheme migColorScheme = this.A03;
            1Rt r5 = Fv5.A0X(r10, migColorScheme);
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r55 = 2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            2JR r50 = 2JR.A08;
            1Rt r11 = 2QL.A0Q(r10, (1S9) null, fValueOf, (Float) null, (Float) null);
            2QH r16 = 2QH.A05;
            1Rt r44 = C6614NOl.A00(Fv6.A0h(r11, Fv8.A0n(), 1S9.A06(Fv6.A05(r16)), Fv6.A05(2QH.A04)), this, 4);
            ArrayList arrayListA0z2 = 001.A0z();
            4Ib r23 = 4Ib.A03;
            String strA0I = zBooleanValue ? 2ZT.A0I(r66, 2132019280) : 2ZT.A0I(r66, 2132019281);
            2LP r6 = new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 5));
            4eH r31 = 4eH.A02;
            2HT r30 = 2HT.A0J;
            arrayListA0z2.add(new 37A(r22, r23, r6, (5nA) null, (1Rt) null, (5Dq) null, (5Dq) null, (5Dq) null, r30, r31, (BGy) null, migColorScheme, strA0I, true));
            2JS r38 = 2JS.A04;
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(Fv6.A0k(1i4.A4h, 1zw.A07, Fv4.A0S(2H1.A0M(r10, 1S9.A07(r16)), 2J6.A0Y()), 57F.A08, migColorScheme));
            20V r8 = 20V.A02;
            2QF r9 = 2QF.A0B;
            2Qm r12 = AbstractC1604L6x.A0N(r66);
            r12.A2S(this.A03);
            r12.A2T(str);
            r12.A2R(r8);
            r12.A2Q(r9);
            arrayListA0z3.add(ANR.A0V(r12));
            2Qm r13 = AbstractC1604L6x.A0N(r66);
            r13.A2S(this.A03);
            r13.A2T(" ⸱ ");
            r13.A2R(r8);
            r13.A2Q(r9);
            arrayListA0z3.add(ANR.A0V(r13));
            String strA0x = Fv3.A0x(r19);
            2Qm r14 = AbstractC1604L6x.A0N(r66);
            r14.A2S(this.A03);
            r14.A2T(strA0x);
            r14.A2R(r8);
            r14.A2Q(r9);
            arrayListA0z3.add(ANR.A0V(r14));
            arrayListA0z2.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z2.add(new 37A(1iX.A0p, r23, new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 6)), (5nA) null, (1Rt) null, (5Dq) null, (5Dq) null, (5Dq) null, r30, r31, (BGy) null, migColorScheme, 2ZT.A0I(r66, 2132019279), true));
            arrayListA0z.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r50, (5tT) null, (String) null, arrayListA0z2, false));
            float fA02 = Fv7.A02(r18);
            C1669L9l c1669L9lA04 = C1670L9m.A04(r66.A0D);
            MigColorScheme migColorScheme2 = this.A03;
            int[] iArr = {migColorScheme2.AtU()};
            C1670L9m c1670L9m = c1669L9lA04.A00;
            c1670L9m.A06 = iArr;
            c1670L9m.A02 = migColorScheme2.C41();
            c1669L9lA04.A24(1.0f);
            c1669L9lA04.A25(fA02);
            c1669L9lA04.A0M();
            c1670L9m.A05 = true;
            c1670L9m.A04 = "";
            arrayListA0z.add(c1669L9lA04.A22());
            return new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r66.A07();
            throw th;
        }
    }
}
