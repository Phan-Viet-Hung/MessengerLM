package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2992Lls extends 1NX {
    public Vll A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r36) throws 0Up {
        String str;
        String strA0I;
        C3231Lpj c3231Lpj;
        csz.A0q(r36, 0);
        r36.A09(-2080838219, 0);
        try {
            Function0 function0A11 = Fv3.A11(r36, C1629L7w.A03(this, 35));
            long jA0T = 2J6.A0T();
            2JS r19 = 2JS.A04;
            20X r3 = 1Rt.A02;
            long jA0S = 2J6.A0S();
            1S9 r2 = 1S9.A06(jA0S);
            if (this.A04) {
                jA0S = jA0T;
            }
            1Rt r14 = 2H1.A0h(r3, r2, 1S9.A06(jA0S));
            1S9 r15 = 1S9.A06(jA0T);
            ArrayList arrayListA0z = 001.A0z();
            Function0 function0 = this.A02;
            if (function0 != null) {
                2JR r26 = 2JR.A03;
                long jA0Z = 2J6.A0Z();
                1Rt r21 = C6614NOl.A00(Fv4.A0V(Fv3.A0U(20Y.A0Q(Fv4.A0S(r3, jA0Z), (1S9) null, (1S9) null, Fv6.A0r(), 1S9.A06(2J6.A0Y()), (1S9) null, Fv6.A0o(), (1S9) null)), r36, 2132020950), function0, 10);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(Fv5.A0g(1i4.A5p, 1zw.A07, Fv4.A0S(r3, jA0Z), 2HT.A0K, this.A01));
                arrayListA0z.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, r19, r26, (5tT) null, (String) null, arrayListA0z2, false));
            }
            Function1 function1 = this.A03;
            if (function1 != null) {
                MigColorScheme migColorScheme = this.A01;
                TcJ tcJ = this.A00;
                boolean z = this.A05;
                boolean z2 = tcJ instanceof TcJ;
                if (z2) {
                    str = tcJ.A00;
                    strA0I = str != null ? 2ZT.A0I(r36, Xfy.A00(str)) : 2ZT.A0I(r36, 2132020927);
                } else if (csz.areEqual(tcJ, V9J.A00)) {
                    str = "❤";
                } else {
                    if (tcJ != null) {
                        throw 18k.A1A();
                    }
                }
                2JR r27 = 2JR.A03;
                1Rt r22 = 20Y.A0W(20Y.A0V(C6614NOl.A00(Fv7.A0Z(20Y.A0Q(Fv4.A0S(r3, 2J6.A0Z()), (1S9) null, (1S9) null, Fv6.A0r(), Fv6.A0o(), (1S9) null, 1S9.A05(20.0f), (1S9) null), strA0I), function0A11, 11), new L7L(1, function1, migColorScheme, z)), new VyE(94));
                ArrayList arrayListA0z3 = 001.A0z();
                if (z2) {
                    c3231Lpj = new C3231Lpj(tcJ.A00, 20.0f);
                } else if (csz.areEqual(tcJ, V9J.A00)) {
                    c3231Lpj = new C3231Lpj("❤", 20.0f);
                } else {
                    if (tcJ != null) {
                        throw 18k.A1A();
                    }
                    2KG r1 = 2KB.A04(r36.A0D);
                    r1.A25(z ? 2132476488 : 2132476468);
                    r1.A23(migColorScheme.FZ9(2HT.A0K));
                    r1.A0f(16.0f);
                    r1.A0S(16.0f);
                    r1.A0B();
                    c3231Lpj = r1.A00;
                    csz.A0a(c3231Lpj);
                }
                arrayListA0z3.add(c3231Lpj);
                arrayListA0z.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, r19, r27, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2JV(r14, r15, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
