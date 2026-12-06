package X;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3526LuV extends 1NX {
    public static final long A06 = 2J6.A07();
    public final emx A00;
    public final 1Rt A01;
    public final Function0 A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C3526LuV(emx emxVar, 1Rt r2, Function0 function0, boolean z, boolean z2, boolean z3) {
        csz.A0n(emxVar);
        this.A00 = emxVar;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A01 = r2;
        this.A02 = function0;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    public 1Jx render(2Gk r19) {
        1k9 r8;
        int iA04;
        Integer numA0b;
        Context context;
        csz.A0q(r19, 0);
        C4850Mch c4850Mch = this.A00.A0O;
        boolean z = this.A03;
        float fA02 = Fv5.A02(r19, z ? 16 : 8);
        boolean z2 = this.A05;
        if (!z2 || (context = c4850Mch.A00) == null) {
            1js r1 = 1js.A0M;
            Context context2 = c4850Mch.A00;
            r8 = 1k7.A02;
            iA04 = r8.A04(context2, r1);
        } else {
            r8 = 1k7.A02;
            if (r8.A07(context)) {
                iA04 = -13946826;
            } else {
                1js r2 = 1js.A0M;
                Context context3 = c4850Mch.A00;
                r8 = 1k7.A02;
                iA04 = r8.A04(context3, r2);
            }
        }
        1Rt r7 = null;
        if (!z) {
            numA0b = null;
        } else if (z2) {
            Context context4 = c4850Mch.A00;
            numA0b = (context4 == null || !r8.A07(context4)) ? AbstractC1604L6x.A0b(c4850Mch.A00, 1js.A0l, r8) : null;
        } else {
            numA0b = AbstractC1604L6x.A0b(c4850Mch.A00, 1js.A0l, r8);
        }
        20X r9 = 1Rt.A02;
        1Rt r6 = 2H1.A0W(20Y.A02(C5329MmZ.A00(numA0b, fA02, iA04, numA0b != null ? Fv4.A01(r19, 1) : 0), r9), Fv5.A0l());
        if (this.A04) {
            1Rt r3 = 20Y.A0K(r9, A06);
            C1716LBi c1716LBi = new C1716LBi();
            c1716LBi.A00 = fA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r7 = 20Y.A05(c1716LBi, r3);
        }
        1Rt r10 = r6.A00(r7).A00(this.A01);
        ArrayList arrayListA0z = 001.A0z();
        Object objInvoke = this.A02.invoke();
        if (objInvoke != null) {
            arrayListA0z.add(objInvoke);
        }
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
