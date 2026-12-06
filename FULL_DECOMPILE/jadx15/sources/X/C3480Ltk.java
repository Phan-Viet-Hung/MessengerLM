package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ltk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3480Ltk extends 1NX {
    public 1Rt A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static final C3572LvF A03(65P r9, 1Rt r10, 7HS r11, String str, Function1 function1, long j, boolean z) {
        return new C3572LvF(Fv5.A0W(1Rt.A02, AbstractC5346Mmq.A08(r9, MGW.A1D)), Fv5.A0W(r10, j), r11, MGY.A3e, MGY.A3d, null, str, function1, 1632, z);
    }

    public 1Jx render(2Gk r47) {
        csz.A0q(r47, 0);
        r47.A09(-21838524, 0);
        try {
            AbstractC4917Mdm.A01(r47, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            r47.A07();
            1Rt r10 = this.A00;
            2JR r18 = 2JR.A06;
            ArrayList arrayListA0z = 001.A0z();
            2JR r37 = 2JR.A08;
            20X r12 = 1Rt.A02;
            long jA0E = 2J6.A0E();
            long jA0M = 2J6.A0M();
            1Rt r31 = AbstractC1603L6w.A0M(r12, jA0M, jA0E);
            ArrayList arrayListA0z2 = 001.A0z();
            ArrayList arrayListA0z3 = 001.A0z();
            7HS r21 = 7HS.A22;
            boolean z = this.A09;
            1Rt r20 = Fv6.A0Q(r12, jA0M);
            C6612NOj c6612NOjA03 = C6612NOj.A03(this, 19);
            long jA0A = 2J6.A0A();
            arrayListA0z3.add(A03(r47, r20, r21, null, c6612NOjA03, jA0A, z));
            if (this.A0D) {
                arrayListA0z3.add(A03(r47, Fv6.A0Q(r12, jA0M), 7HS.A1l, null, C6612NOj.A03(this, 20), jA0A, this.A08));
            }
            if (this.A0E) {
                arrayListA0z3.add(A03(r47, Fv6.A0Q(r12, jA0M), 7HS.A1n, null, C6612NOj.A03(this, 21), jA0A, true));
            }
            arrayListA0z2.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z3, false));
            2JR r26 = 2JR.A05;
            ArrayList arrayListA0z4 = 001.A0z();
            if (this.A0B) {
                arrayListA0z4.add(A03(r47, Fv6.A0Q(r12, jA0M), this.A0A ? 7HS.A09 : 7HS.A0A, null, C6612NOj.A03(this, 22), jA0A, true));
            }
            arrayListA0z4.add(A03(r47, r12, 7HS.A1x, "meta_ai_report_button", C6615NOm.A04(r47, this, 86), jA0A, this.A0C));
            arrayListA0z2.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r26, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r37, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r47.A07();
            throw th;
        }
    }
}
