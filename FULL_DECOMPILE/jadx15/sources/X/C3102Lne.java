package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3102Lne extends 1NX {
    public C2444LcB A00;
    public MigColorScheme A01;
    public Locale A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r11) throws 0Up {
        1Jx c3546Lup;
        C2444LcB c2444LcB = this.A00;
        int iOrdinal = c2444LcB.A02.ordinal();
        if (iOrdinal == 1) {
            MigColorScheme migColorScheme = this.A01;
            Locale locale = this.A02;
            boolean z = this.A07;
            boolean z2 = this.A05;
            boolean z3 = this.A06;
            Function0 function0 = this.A04;
            Function0 function1 = this.A03;
            csz.A0q(migColorScheme, 1);
            csz.A0f(locale);
            c3546Lup = new C3546Lup();
            c3546Lup.A00 = c2444LcB;
            c3546Lup.A01 = migColorScheme;
            c3546Lup.A02 = locale;
            c3546Lup.A07 = z;
            c3546Lup.A05 = z2;
            c3546Lup.A06 = z3;
            c3546Lup.A04 = function0;
            c3546Lup.A03 = function1;
        } else if (iOrdinal == 2) {
            MigColorScheme migColorScheme2 = this.A01;
            Locale locale2 = this.A02;
            boolean z4 = this.A07;
            boolean z5 = this.A05;
            boolean z6 = this.A08;
            boolean z7 = this.A06;
            Function0 function2 = this.A04;
            Function0 function3 = this.A03;
            csz.A0o(migColorScheme2);
            csz.A0q(locale2, 2);
            c3546Lup = new C3596Lvd();
            c3546Lup.A00 = c2444LcB;
            c3546Lup.A01 = migColorScheme2;
            c3546Lup.A02 = locale2;
            c3546Lup.A07 = z4;
            c3546Lup.A05 = z5;
            c3546Lup.A08 = z6;
            c3546Lup.A06 = z7;
            c3546Lup.A04 = function2;
            c3546Lup.A03 = function3;
        } else {
            if (iOrdinal != 0) {
                throw 18k.A1A();
            }
            MigColorScheme migColorScheme3 = this.A01;
            Locale locale3 = this.A02;
            boolean z8 = this.A07;
            boolean z9 = this.A05;
            boolean z10 = this.A06;
            Function0 function4 = this.A04;
            Function0 function5 = this.A03;
            CallerContext callerContext = C3552Luv.A08;
            csz.A0o(migColorScheme3);
            csz.A0q(locale3, 2);
            c3546Lup = new C3552Luv();
            c3546Lup.A00 = c2444LcB;
            c3546Lup.A01 = migColorScheme3;
            c3546Lup.A02 = locale3;
            c3546Lup.A07 = z8;
            c3546Lup.A05 = z9;
            c3546Lup.A06 = z10;
            c3546Lup.A04 = function4;
            c3546Lup.A03 = function5;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3546Lup;
    }
}
