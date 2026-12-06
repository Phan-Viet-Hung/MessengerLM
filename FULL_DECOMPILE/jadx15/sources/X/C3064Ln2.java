package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ln2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3064Ln2 extends 1NX {
    public 1Rt A00;
    public MGY A01;
    public MGY A02;
    public CharSequence A03;
    public Integer A04;
    public Function0 A05;
    public boolean A06;

    public 1Jx render(2Gk r10) {
        CharSequence charSequence = this.A03;
        Integer num = this.A04;
        MGY mgy = this.A02;
        MGY mgy2 = this.A01;
        csz.A0q(num, 0);
        C6037Mzl c6037Mzl = new C6037Mzl();
        c6037Mzl.A02 = num;
        c6037Mzl.A01 = mgy;
        c6037Mzl.A00 = mgy2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function0 = this.A05;
        boolean z = this.A06;
        1Rt r2 = this.A00;
        if (r2 == null) {
            r2 = null;
        }
        return new C3535Lue(r2, c6037Mzl, charSequence, charSequence, function0, z, false);
    }
}
