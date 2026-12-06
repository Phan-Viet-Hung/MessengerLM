package X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lna, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3098Lna extends 1NX {
    public int A00;
    public emx A01;
    public Integer A02;
    public List A03;
    public java.util.Map A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public boolean A08;

    public 1Jx render(2Gk r10) {
        1Jx c3067Ln5;
        Function1 function1 = this.A05;
        if (function1 != null) {
            emx emxVar = this.A01;
            List list = this.A03;
            Integer num = this.A02;
            long j = C3339LrT.A07;
            18m.A1A(emxVar, list, num);
            c3067Ln5 = new C3339LrT();
            c3067Ln5.A00 = emxVar;
            c3067Ln5.A02 = list;
            c3067Ln5.A01 = num;
            c3067Ln5.A03 = function1;
        } else {
            emx emxVar2 = this.A01;
            List list2 = this.A03;
            C6610NOh c6610NOhA03 = C6610NOh.A03(this, 53);
            int i = this.A00;
            Function1 function2 = this.A07;
            boolean z = this.A08;
            Function1 function3 = this.A06;
            java.util.Map map = this.A04;
            7Bs.A1O(emxVar2, list2, function2);
            csz.A0j(function3);
            csz.A0k(map);
            c3067Ln5 = new C3067Ln5();
            c3067Ln5.A01 = emxVar2;
            c3067Ln5.A02 = list2;
            c3067Ln5.A04 = c6610NOhA03;
            c3067Ln5.A00 = i;
            c3067Ln5.A06 = function2;
            c3067Ln5.A07 = z;
            c3067Ln5.A05 = function3;
            c3067Ln5.A03 = map;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3067Ln5;
    }
}
