package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2916Lke extends 1NX {
    public emx A00;
    public CharSequence A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;

    public 1Jx render(2Gk r27) {
        csz.A0q(r27, 0);
        emx emxVar = this.A00;
        1PS r3 = r27.A0D;
        boolean z = this.A04;
        C4850Mch c4850Mch = emxVar.A0O;
        int i = z ? 2132476330 : 2132476601;
        int iA00 = C4850Mch.A00(c4850Mch, 1js.A01);
        long jA0J = 2J6.A0J();
        1P0 r4 = C5329MmZ.A04(emxVar, r3, this.A01, Integer.valueOf(iA00), null, i, jA0J, jA0J);
        2JR r10 = 2JR.A06;
        2JS r9 = 2JS.A04;
        20X r2 = 1Rt.A02;
        1Rt r5 = C6610NOh.A00(r2, this, 48);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new 2IP(2H1.A0O(r2, Fv5.A0u()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r4), false));
        Object objInvoke = this.A02.invoke();
        if (objInvoke != null) {
            arrayListA0z.add(objInvoke);
        }
        return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r9, r10, (5tT) null, (String) null, arrayListA0z, false);
    }
}
