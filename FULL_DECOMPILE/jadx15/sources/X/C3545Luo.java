package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.bottomsheet.FDSBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Luo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3545Luo extends 1NX {
    public FbUserSession A00;
    public 1bk A01;
    public 3ET A02;
    public MigColorScheme A03;
    public Long A04;
    public String A05;
    public Executor A06;
    public static final long A08 = Fv6.A05(2QH.A03);
    public static final long A09 = Fv6.A05(2QH.A04);
    public static final long A0A = Fv6.A05(2QH.A05);
    public static final long A0B = Fv6.A05(2QH.A07);
    public static final ConcurrentHashMap A07 = 7Br.A1A();

    public static final void A03(Activity activity, Context context, FbUserSession fbUserSession, 1bk r14, 3ET r15, MigColorScheme migColorScheme, Long l, String str, Executor executor, Function0 function0, Function3 function3) {
        csz.A0q(activity, 0);
        Fv8.A1R(context, fbUserSession, str, r15, executor);
        csz.A0j(migColorScheme);
        if (function3 != null) {
            A07.put(str, function3);
        }
        1PS r11 = new 1PS(context, (1uG) null, (1Pk) null);
        C3545Luo c3545Luo = new C3545Luo();
        c3545Luo.A00 = fbUserSession;
        c3545Luo.A05 = str;
        c3545Luo.A02 = r15;
        c3545Luo.A06 = executor;
        c3545Luo.A03 = migColorScheme;
        c3545Luo.A01 = r14;
        c3545Luo.A04 = l;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        new FDSBottomSheet(activity, null, null, c3545Luo, r11, 0Rv.A00, null, "", function0 != null ? C6614NOl.A03(function0, 2) : null, null, 0, false, false).A04();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r81) throws 0Up {
        LHX lhx;
        csz.A0q(r81, 0);
        r81.A09(2081711622, 0);
        try {
            C6566NMo c6566NMoA07 = C6566NMo.A07(129);
            Object[] objArr = 1OA.A00;
            2Vu r13 = Fv5.A0I(r81, c6566NMoA07, objArr);
            r81.A09(2081711623, 0);
            2Vu r17 = C6566NMo.A04(r81, objArr, 131);
            r81.A09(2081711624, 0);
            2Vu r23 = C6566NMo.A04(r81, objArr, 130);
            r81.A09(2081711625, 0);
            2Vu r22 = C6566NMo.A03(r81, objArr, 132);
            r81.A09(2081711626, 0);
            2Vu r21 = C6566NMo.A03(r81, objArr, 133);
            r81.A09(2081711627, 0);
            2Vw.A00(r81, new NMU(0, r13, r81, r21, r22, r17, this), new Object[]{Unit.INSTANCE});
            20X r1 = Fv3.A0R(r81);
            1Rt r3 = 2H1.A0W(r1, 1S9.A06(A08));
            1PS r5 = r81.A0D;
            1Rt r70 = AbstractC5343Mmn.A0F(1js.A2N, r5, r3);
            ArrayList arrayListA0z = 001.A0z();
            long j = A0A;
            1Rt r52 = Fv6.A0M(r1, j);
            2JS r57 = 2JS.A04;
            2JR r58 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            Drawable drawableA04 = C5176MiH.A01.A04(r5.A0B, this.A00, MCR.RingBold, null);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
            1Rt r6 = AbstractC1602L6v.A0b(r1);
            long j2 = A0B;
            AbstractC1600L6t.A1L(drawableA04, scaleType, Fv6.A0Q(r6, j2), arrayListA0z2);
            Integer num = 0Rv.A0C;
            String strA0I = 2ZT.A0I(r81, 2132017844);
            Integer num2 = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0I, null, num2);
            L79 l79 = L78.A00;
            L78 l78A02 = L78.A02(l79, null, null, null, null, null, 1S9.A06(j2));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            MBF mbf = MBF.ON_SURFACE;
            arrayListA0z2.add(new LHX(alignment, null, null, null, l78A02, null, c5078MgbA00, null, mbf, null, null, null, num, num2, true, true));
            arrayListA0z.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r57, r58, (5tT) null, (String) null, arrayListA0z2, false));
            if (4HX.A1X(r17)) {
                lhx = new LHX(alignment, null, 1js.A1h, null, L78.A00(l79, 1S9.A06(j)), C5072MgU.A00(r81, 2132017838), null, null, mbf, null, null, null, num, num2, false, false);
            } else {
                String strA0x = Fv3.A0x(r13);
                if (strA0x != null) {
                    arrayListA0z.add(new LHX(alignment, null, 1js.A1h, null, L78.A00(l79, 1S9.A06(j)), new C5072MgU(strA0x, null), null, null, mbf, null, null, null, num, num2, false, false));
                    1Rt r34 = ANS.A0P(r1, j);
                    ArrayList arrayListA0z3 = 001.A0z();
                    1Rt r7 = 2Jv.A09(Fv6.A0N(r1, j2), "android.widget.Button");
                    String strA0I2 = 2ZT.A0I(r81, 2132028151);
                    Object value = r23.getValue();
                    MBG mbg = MBG.GOOD;
                    1Rt r59 = 20Y.A0T(2Jv.A07(r7, 0SF.A0b(strA0I2, value == mbg ? 0SF.A0b(", ", 2ZT.A0I(r81, 2132028150)) : "")), L8U.A00(r23, r22, this, r21, 8));
                    ArrayList arrayListA0z4 = 001.A0z();
                    MigColorScheme migColorScheme = this.A03;
                    1i4 r73 = 1i4.A3w;
                    1zw r74 = 1zw.A07;
                    2QF r76 = 2QF.A0D;
                    1Rt r75 = Fv6.A0Q(r1, j2);
                    Integer num3 = r23.getValue() == mbg ? 0Rv.A01 : num2;
                    ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_INSIDE;
                    arrayListA0z4.add(new 8zP(scaleType2, r73, r74, r75, r76, migColorScheme, num3));
                    Integer num4 = 0Rv.A0N;
                    arrayListA0z4.add(new LHX(alignment, null, r23.getValue() == mbg ? 1js.A01 : 1js.A2C, null, L78.A02(l79, null, null, null, null, null, 1S9.A06(j2)), C5072MgU.A00(r81, 2132028151), null, null, mbf, null, null, null, num4, num2, false, true));
                    arrayListA0z3.add(new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r57, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    1Rt r4 = 2Jv.A09(Fv6.A0N(r1, j2), "android.widget.Button");
                    String strA0I3 = 2ZT.A0I(r81, 2132028149);
                    Object value2 = r23.getValue();
                    MBG mbg2 = MBG.BAD;
                    1Rt r24 = 20Y.A0T(2Jv.A07(r4, 0SF.A0b(strA0I3, value2 == mbg2 ? 0SF.A0b(", ", 2ZT.A0I(r81, 2132028150)) : "")), L8U.A00(r23, r22, this, r21, 9));
                    ArrayList arrayListA0z5 = 001.A0z();
                    arrayListA0z5.add(new 8zP(scaleType2, 1i4.A3v, r74, Fv6.A0Q(r1, j2), r76, migColorScheme, r23.getValue() == mbg2 ? 0Rv.A01 : num2));
                    arrayListA0z5.add(new LHX(alignment, null, r23.getValue() == mbg2 ? 1js.A01 : 1js.A2C, null, L78.A02(l79, null, null, null, null, null, 1S9.A06(j2)), C5072MgU.A00(r81, 2132028149), null, null, mbf, null, null, null, num4, num2, false, true));
                    arrayListA0z3.add(new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r57, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    lhx = new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                } else {
                    1Rt r25 = Fv6.A0N(r1, j);
                    ArrayList arrayListA0z6 = 001.A0z();
                    ANb aNbA00 = ANb.A00(0);
                    ANe aNe = ANe.A04;
                    2QH r9 = 2QH.A05;
                    int iA00 = r9.A00();
                    L78 l78A0O = l79.A0O(80.0f);
                    long j3 = A09;
                    Fv9.A18(l78A0O.A0P(j3), aNbA00, aNe, arrayListA0z6, iA00);
                    Fv9.A18((L78) AbstractC1610L7d.A07(l79.A0O(60.0f).A0P(j3), 1S9.A06(j)), ANb.A00(1), aNe, arrayListA0z6, r9.A00());
                    lhx = new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
                }
            }
            arrayListA0z.add(lhx);
            return new 2IP(r70, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r81.A07();
            throw th;
        }
    }
}
