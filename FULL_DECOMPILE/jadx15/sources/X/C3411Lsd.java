package X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lsd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3411Lsd extends 1NX {
    public final emx A00;
    public final boolean A01;
    public final boolean A02;
    public final int A03;
    public final List A04;
    public final Function1 A05;
    public final Function1 A06;
    public final boolean A07;

    public C3411Lsd(emx emxVar, List list, Function1 function1, Function1 function2, int i, boolean z, boolean z2, boolean z3) {
        18m.A1B(emxVar, list, function1);
        csz.A0i(function2);
        this.A00 = emxVar;
        this.A04 = list;
        this.A03 = i;
        this.A06 = function1;
        this.A07 = z;
        this.A05 = function2;
        this.A01 = z2;
        this.A02 = z3;
    }

    public 1Jx render(2Gk r10) {
        emx emxVar = this.A00;
        List list = this.A04;
        C6610NOh c6610NOhA03 = C6610NOh.A03(this, 59);
        int i = this.A03;
        Function1 function1 = this.A06;
        boolean z = this.A07;
        Function1 function2 = this.A05;
        4NT r0 = 4NS.A0N();
        7Bs.A1O(emxVar, list, function1);
        csz.A0j(function2);
        csz.A0k(r0);
        C3067Ln5 c3067Ln5 = new C3067Ln5();
        c3067Ln5.A01 = emxVar;
        c3067Ln5.A02 = list;
        c3067Ln5.A04 = c6610NOhA03;
        c3067Ln5.A00 = i;
        c3067Ln5.A06 = function1;
        c3067Ln5.A07 = z;
        c3067Ln5.A05 = function2;
        c3067Ln5.A03 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3067Ln5;
    }
}
