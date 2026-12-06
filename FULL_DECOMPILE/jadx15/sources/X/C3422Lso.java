package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;
import com.facebook.fds.text.FDSText;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lso, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3422Lso extends 1NX {
    public static final L7W A08 = new L7W(7);
    public FbUserSession A00;
    public MigColorScheme A01;
    public MIS A02;
    public UserKey A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x0208  */
    /* JADX WARN: Code duplicated, block: B:15:0x023b  */
    /* JADX WARN: Code duplicated, block: B:20:0x029d  */
    /* JADX WARN: Code duplicated, block: B:22:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:23:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:25:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:32:0x02dd  */
    public 1Jx render(2Gk r82) throws 0Up {
        int i;
        String str;
        Object[] objArr;
        MIS mis;
        String strA0I;
        Integer num;
        LHi lHi;
        2JS r0;
        Function0 function0;
        20X r2 = Fv3.A0S(r82, 0);
        1Rt r71 = 2QR.A04(20Y.A0c(r2, false), C6611NOi.A03(this, 105));
        ArrayList arrayListA0z = 001.A0z();
        Function0 function1 = this.A05;
        if (function1 != null) {
            GradientDrawable gradientDrawableA09 = Fv3.A09();
            gradientDrawableA09.setShape(1);
            AbstractC5343Mmn.A0H(gradientDrawableA09, 1js.A1y, r82.A0D);
            2JS r28 = 2JS.A04;
            2JR r29 = 2JR.A03;
            1Rt r24 = C6611NOi.A01(Fv7.A0R(A08, 20Y.A02(gradientDrawableA09, 2H1.A0b(2QL.A02(Fv4.A0S(r2, 2J6.A0A())), Fv5.A0t(), Fv5.A0m()))), function1, 102);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new GW0(1i4.A2I, r2, this.A01, "Close"));
            arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r28, r29, (5tT) null, (String) null, arrayListA0z2, false));
        }
        2JS r45 = 2JS.A04;
        long jA0G = 2J6.A0G();
        1Rt r61 = 2H1.A0l(r2, 1S9.A06(jA0G), 1S9.A06(jA0G));
        ArrayList arrayListA0z3 = 001.A0z();
        1Rt r5 = 20Y.A0c(Fv5.A0U(Fv4.A0Q(r2, 104), 100), false);
        1S9 r4 = 1S9.A06(jA0G);
        long jA0E = 2J6.A0E();
        1Rt r51 = AbstractC1602L6v.A0d(r5, r4, jA0E);
        ArrayList arrayListA0z4 = 001.A0z();
        UserKey userKey = this.A03;
        MigColorScheme migColorScheme = this.A01;
        FbUserSession fbUserSession = this.A00;
        2sW r210 = 2sV.A00;
        long jA0d = 2J6.A0d(66);
        1Rt r8 = 2QL.A06(Fv4.A0S(r2, jA0d));
        long jA07 = ANS.A07();
        1Rt r26 = Fv8.A0T(r8, jA07);
        2qm r30 = 2qm.A09;
        arrayListA0z4.add(new 3HB(fbUserSession, (5nA) null, r26, (5bq) null, r210, (2sZ) null, r30, r30, 2sY.A05, migColorScheme, userKey, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, 0, false, false, false));
        1PS r11 = r82.A0D;
        Context context = r11.A0B;
        Drawable drawable = context.getDrawable(2132476110);
        GradientDrawable gradientDrawableA010 = Fv3.A09();
        gradientDrawableA010.setShape(1);
        AbstractC5343Mmn.A0H(gradientDrawableA010, 1js.A2N, r11);
        1Rt r1 = 20Y.A02(gradientDrawableA010, AbstractC1603L6w.A0L(2QL.A06(Fv8.A0S(r2, 72)), jA07));
        L7W l7w = A08;
        1Rt r41 = Fv7.A0R(l7w, r1);
        ArrayList arrayListA0z5 = 001.A0z();
        Fv7.A18(drawable, Fv7.A0R(l7w, 2H1.A0G(Fv4.A0S(r2, jA0d), Fv6.A0u(3))), arrayListA0z5, true);
        arrayListA0z4.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        arrayListA0z3.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        String strA0I2 = 2ZT.A0I(r82, 2132021014);
        5Hc r27 = 5Hc.A0H;
        1js r25 = 1js.A1h;
        L79 l79 = L78.A00;
        arrayListA0z3.add(new FDSText(r25, (L78) AbstractC1610L7d.A0C(l79, null, 1S9.A06(jA0E), null, 1S9.A06(jA0G)).A0K(), r27, null, null, strA0I2));
        MIS mis2 = this.A02;
        if (!(mis2 instanceof M1K)) {
            if (mis2 instanceof M1L) {
                i = 2132020400;
                M1L m1l = (M1L) mis2;
                objArr = new Object[]{m1l.A04, m1l.A03};
            } else {
                if (!(mis2 instanceof M1J)) {
                    throw 18k.A1A();
                }
                i = 2132020404;
                str = ((M1J) mis2).A01;
            }
            String string = context.getString(i, objArr);
            arrayListA0z3.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A08(l79, Fv5.A0o()), 5Hc.A06, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), string));
            mis = this.A02;
            if (mis instanceof M1K) {
                if (mis instanceof M1L) {
                    strA0I = 4HW.A0x(context, ((M1L) mis).A03, 2132020399);
                } else {
                    if (mis instanceof M1J) {
                        throw 18k.A1A();
                    }
                    strA0I = 2ZT.A0I(r82, 2132020403);
                    num = 0Rv.A0Y;
                }
                Integer num2 = 0Rv.A00;
                lHi = C1836LHj.A00;
                r0 = 2JS.A0C;
                arrayListA0z3.add(new FDSButton(null, (C1836LHj) lHi.A0L(r0), num, num2, num2, strA0I, C6611NOi.A03(this, 103), false, true, false));
                if ((this.A02 instanceof M1L) && (function0 = this.A06) != null) {
                    arrayListA0z3.add(new LHY(MCX.A02, (C1836LHj) AbstractC1610L7d.A07(lHi, Fv5.A0t()).A0L(r0), 0Rv.A01, 2ZT.A0I(r82, 2132020403), C6611NOi.A03(function0, 104), true));
                }
                arrayListA0z.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            strA0I = 2ZT.A0I(r82, 2132020716);
            num = 0Rv.A00;
            Integer num3 = 0Rv.A00;
            lHi = C1836LHj.A00;
            r0 = 2JS.A0C;
            arrayListA0z3.add(new FDSButton(null, (C1836LHj) lHi.A0L(r0), num, num3, num3, strA0I, C6611NOi.A03(this, 103), false, true, false));
            if (this.A02 instanceof M1L) {
                arrayListA0z3.add(new LHY(MCX.A02, (C1836LHj) AbstractC1610L7d.A07(lHi, Fv5.A0t()).A0L(r0), 0Rv.A01, 2ZT.A0I(r82, 2132020403), C6611NOi.A03(function0, 104), true));
            }
            arrayListA0z.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        i = 2132020402;
        str = ((M1K) mis2).A01;
        objArr = new Object[]{str};
        String string2 = context.getString(i, objArr);
        arrayListA0z3.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A08(l79, Fv5.A0o()), 5Hc.A06, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), string2));
        mis = this.A02;
        if (mis instanceof M1K) {
            if (mis instanceof M1L) {
                strA0I = 4HW.A0x(context, ((M1L) mis).A03, 2132020399);
            } else {
                if (mis instanceof M1J) {
                    throw 18k.A1A();
                }
                strA0I = 2ZT.A0I(r82, 2132020403);
                num = 0Rv.A0Y;
            }
            Integer num4 = 0Rv.A00;
            lHi = C1836LHj.A00;
            r0 = 2JS.A0C;
            arrayListA0z3.add(new FDSButton(null, (C1836LHj) lHi.A0L(r0), num, num4, num4, strA0I, C6611NOi.A03(this, 103), false, true, false));
            if (this.A02 instanceof M1L) {
                arrayListA0z3.add(new LHY(MCX.A02, (C1836LHj) AbstractC1610L7d.A07(lHi, Fv5.A0t()).A0L(r0), 0Rv.A01, 2ZT.A0I(r82, 2132020403), C6611NOi.A03(function0, 104), true));
            }
            arrayListA0z.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        strA0I = 2ZT.A0I(r82, 2132020716);
        num = 0Rv.A00;
        Integer num5 = 0Rv.A00;
        lHi = C1836LHj.A00;
        r0 = 2JS.A0C;
        arrayListA0z3.add(new FDSButton(null, (C1836LHj) lHi.A0L(r0), num, num5, num5, strA0I, C6611NOi.A03(this, 103), false, true, false));
        if (this.A02 instanceof M1L) {
            arrayListA0z3.add(new LHY(MCX.A02, (C1836LHj) AbstractC1610L7d.A07(lHi, Fv5.A0t()).A0L(r0), 0Rv.A01, 2ZT.A0I(r82, 2132020403), C6611NOi.A03(function0, 104), true));
        }
        arrayListA0z.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
