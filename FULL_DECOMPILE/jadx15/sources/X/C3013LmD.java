package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3013LmD extends 1NX {
    public int A00;
    public MDP A01;
    public Long A02;
    public List A03;
    public Function1 A04;
    public boolean A05;

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        r36.A09(673811548, 0);
        try {
            InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) AbstractC1601L6u.A0y(r36, AbstractC4595MVu.A01);
            if (interfaceC6749NTt == null) {
                interfaceC6749NTt = C6001MzB.A00;
            }
            r36.A08(923301023);
            try {
                C4407MOi c4407MOiG5m = interfaceC6749NTt.G5m(r36, 0Rv.A15);
                r36.A07();
                r36.A08(923301024);
                C4407MOi c4407MOiG5m2 = interfaceC6749NTt.G5m(r36, 0Rv.A05);
                r36.A07();
                r36.A08(923301025);
                int iG5N = interfaceC6749NTt.G5N(r36, MCS.TEXT_PRIMARY);
                r36.A07();
                r36.A08(923301026);
                int iG5N2 = interfaceC6749NTt.G5N(r36, MCS.SURFACE_INSET);
                r36.A07();
                r36.A08(923301027);
                int iG5N3 = interfaceC6749NTt.G5N(r36, MCS.TEXT_SECONDARY);
                r36.A07();
                r36.A08(923301028);
                int iG5N4 = interfaceC6749NTt.G5N(r36, MCS.SURFACE_PAGE);
                r36.A07();
                MPY mpy = new MPY();
                mpy.A05 = c4407MOiG5m;
                mpy.A04 = c4407MOiG5m2;
                mpy.A03 = iG5N;
                mpy.A02 = iG5N2;
                mpy.A00 = iG5N3;
                mpy.A01 = iG5N4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r36.A07();
                Context context = r36.A0D.A0B;
                r36.A09(673811549, 0);
                fum fumVar = (fum) L7G.A01(r36, context, new Object[]{context}, 109);
                r36.A07();
                r36.A09(673811550, 0);
                Function1 function1 = (Function1) L7G.A01(r36, context, new Object[]{context}, 108);
                20X r8 = Fv3.A0R(r36);
                1Rt r25 = 2H1.A0S(r8, Fv8.A0o());
                ArrayList arrayListA0z = 001.A0z();
                if (this.A05) {
                    arrayListA0z.add(new 2IP(Fv6.A0K(r8, this.A00), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, 001.A0z(), false));
                } else {
                    List list = this.A03;
                    if (!list.isEmpty()) {
                        M3C m3c = new M3C();
                        m3c.A00 = 1.0f;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        1Rt r14 = Fv6.A0K(r8, this.A00);
                        Float fValueOf = Float.valueOf(0.0f);
                        Float fValueOf2 = Float.valueOf(24.0f);
                        Integer numValueOf = Integer.valueOf(mpy.A01);
                        C3668Lwo c3668Lwo = new C3668Lwo();
                        c3668Lwo.A07 = list;
                        c3668Lwo.A03 = m3c;
                        c3668Lwo.A0B = true;
                        c3668Lwo.A0A = true;
                        c3668Lwo.A09 = fumVar;
                        c3668Lwo.A08 = function1;
                        c3668Lwo.A01 = r14;
                        c3668Lwo.A00 = 3.0f;
                        c3668Lwo.A04 = fValueOf;
                        c3668Lwo.A05 = fValueOf2;
                        c3668Lwo.A06 = numValueOf;
                        c3668Lwo.A02 = mpy;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3668Lwo);
                    }
                }
                arrayListA0z.add(new 2IP(Fv5.A0U(r8, 9), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                MDP mdp = this.A01;
                Long l = this.A02;
                Function1 function2 = this.A04;
                csz.A0q(mdp, 0);
                csz.A0f(function2);
                C2788Lia c2788Lia = new C2788Lia();
                c2788Lia.A00 = mdp;
                c2788Lia.A01 = l;
                c2788Lia.A02 = function2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2788Lia);
                return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r36.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r36.A07();
            throw th2;
        }
    }
}
