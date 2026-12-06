package X;

import android.text.BidiFormatter;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3153LoT extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C5333Mmd A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[PHI: r19
      0x0078: PHI (r19v2 boolean) = (r19v0 boolean), (r19v3 boolean) binds: [B:25:0x0076, B:23:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    public 1Jx render(2Gk r71) throws 0Up {
        boolean z;
        boolean z2;
        2IP gzb;
        List list;
        csz.A0q(r71, 0);
        boolean z3 = false;
        r71.A09(-162016479, 0);
        try {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A01;
            ML8 ml8 = (ML8) C1629L7w.A01(r71, this, new Object[]{fbUserSession, migColorScheme}, 153);
            r71.A07();
            r71.A09(-162016478, 0);
            long jA04 = 001.A04(L75.A01(r71, 56).getValue());
            Locale localeA14 = Fv8.A14();
            C5333Mmd c5333Mmd = this.A02;
            C4845Mcc c4845MccA07 = c5333Mmd.A07();
            if (c4845MccA07 == null || (list = c4845MccA07.A0I) == null || ((list instanceof Collection) && list.isEmpty())) {
                z = c5333Mmd.A03 instanceof C6012MzM;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (c5333Mmd.A03 instanceof C6012MzM) {
                        }
                    } else if (((MQ7) it.next()).A0A) {
                    }
                }
            }
            boolean zA1T = 001.A1T(c5333Mmd.A08);
            if (c4845MccA07 == null || c4845MccA07.A0K || z) {
                z2 = false;
                if (c4845MccA07 != null) {
                    if (c4845MccA07.A0K || z) {
                        z3 = true;
                    }
                }
            } else {
                z2 = true;
                if (!zA1T) {
                    z2 = false;
                    if (c4845MccA07 != null) {
                        if (c4845MccA07.A0K) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                    }
                } else if (c4845MccA07.A0K) {
                    z3 = true;
                } else {
                    z3 = true;
                }
            }
            20X r5 = 1Rt.A02;
            1Rt r3 = 2QR.A06(2QR.A07(r5, C6614NOl.A03(this, 163), 0.0f, 0.0f), C6614NOl.A03(this, 164), 0.0f, 0.0f);
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r4 = 2QL.A0Q(r3, (1S9) null, fValueOf, fValueOf, (Float) null);
            1gz r12 = 1gz.A0H;
            1Rt r58 = Fv4.A0U(r4, r12, migColorScheme);
            ArrayList arrayListA0z = 001.A0z();
            if (c4845MccA07 == null) {
                arrayListA0z.add(new C3281LqX(ml8, this.A04, 1.0f));
            }
            InterfaceC6677NQx interfaceC6677NQx = c5333Mmd.A02;
            if (interfaceC6677NQx.equals(C6008MzI.A00)) {
                2JS r10 = 2JS.A04;
                2JR r11 = 2JR.A03;
                1Rt r6 = 2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new GVc((1Rt) null, 2HT.A02, migColorScheme, (Float) null));
                gzb = new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z2, false);
            } else if (interfaceC6677NQx.equals(C6007MzH.A00)) {
                gzb = new GZB(fbUserSession, (1i4) null, new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 165)), 2H1.A0W(r5, Fv5.A0m()), 9A8.A03, 8fq.A02, migColorScheme, 2ZT.A0I(r71, 2132030249), (CharSequence) null, true);
            } else {
                if (!(interfaceC6677NQx instanceof C6006MzG)) {
                    throw 18k.A1A();
                }
                1Rt r29 = 2QL.A0Q(r5, (1S9) null, fValueOf, fValueOf, (Float) null);
                ArrayList arrayListA0z3 = 001.A0z();
                if (c4845MccA07 == null) {
                    throw 001.A0P();
                }
                Function1 function1 = this.A0A;
                Function1 function2 = this.A08;
                Function1 function3 = this.A0B;
                Function0 function0 = this.A04;
                String str = this.A03;
                String strA0J = str != null ? 2ZT.A0J(r71, BidiFormatter.getInstance(localeA14).unicodeWrap(str), 2132030251) : 2ZT.A0I(r71, 2132030250);
                C6614NOl c6614NOlA03 = z2 ? C6614NOl.A03(this, 166) : null;
                csz.A0q(ml8, 1);
                csz.A0q(function0, 2);
                csz.A0k(function1);
                csz.A0l(function2);
                csz.A0m(function3);
                C3123Lnz c3123Lnz = new C3123Lnz();
                c3123Lnz.A02 = c4845MccA07;
                c3123Lnz.A01 = ml8;
                c3123Lnz.A05 = function0;
                c3123Lnz.A04 = localeA14;
                c3123Lnz.A00 = jA04;
                c3123Lnz.A03 = strA0J;
                c3123Lnz.A08 = c6614NOlA03;
                c3123Lnz.A07 = function1;
                c3123Lnz.A06 = function2;
                c3123Lnz.A09 = function3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c3123Lnz);
                arrayListA0z.add(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                2QH r9 = 2QH.A05;
                1S9 r61 = 1S9.A07(r9);
                1Rt r60 = 2H1.A0m(Fv4.A0U(2QL.A0Q(r5, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), r12, migColorScheme), 1S9.A07(2QH.A04), 1S9.A07(r9));
                ArrayList arrayListA0z4 = 001.A0z();
                if (z3) {
                    arrayListA0z4.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, 2ZT.A0I(r71, c4845MccA07.A0K ? 2132030248 : 2132030255), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                arrayListA0z4.add(zA1T ? new CRx((1i4) null, new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 167)), 20Y.A0N(AbstractC1604L6x.A0H(r5), Fv6.A0u(2)), 9A8.A03, 8fq.A02, migColorScheme, 2ZT.A0I(r71, 2132030256), (CharSequence) null, true) : new GYs(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 168)), (1Rt) null, 9A8.A03, 8fq.A02, migColorScheme, 2ZT.A0I(r71, 2132030252), (CharSequence) null, true));
                gzb = new 2IP(r60, r61, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
            }
            arrayListA0z.add(gzb);
            2IP r7 = new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            EnumC4217MGs enumC4217MGs = EnumC4217MGs.MARKET_DETAIL;
            C2692Lh2 c2692Lh2 = new C2692Lh2();
            c2692Lh2.A00 = enumC4217MGs;
            c2692Lh2.A01 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2692Lh2;
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
