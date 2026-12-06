package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2825LjB extends 1NX {
    public 1Jx A00;
    public String A01;
    public Function1 A02;

    public 1Jx render(2Gk r6) {
        1Rt r4 = 2H1.A00(1Rt.A02);
        ArrayList arrayListA0z = 001.A0z();
        1Jx r0 = this.A00;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        String str = this.A01;
        Function1 function1 = this.A02;
        csz.A0n(str);
        csz.A0o(function1);
        3OA r1 = new 3OA();
        r1.A00 = str;
        r1.A01 = function1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(r1);
        return Fv7.A0d(r4, arrayListA0z);
    }
}
