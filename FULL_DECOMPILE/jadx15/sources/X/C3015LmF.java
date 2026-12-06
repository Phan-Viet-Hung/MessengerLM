package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3015LmF extends 1NX {
    public C5198Mja A00;
    public CharSequence A01;
    public Integer A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;

    public 1Jx render(2Gk r9) {
        CharSequence charSequence = this.A01;
        Integer num = this.A02;
        Integer num2 = this.A03;
        csz.A0n(num);
        csz.A0o(num2);
        C6036Mzk c6036Mzk = new C6036Mzk();
        c6036Mzk.A00 = num;
        c6036Mzk.A01 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C3535Lue(1Rt.A02, c6036Mzk, charSequence, charSequence, this.A04, this.A05, false);
    }
}
