package X;

import com.facebook.common.callercontext.CallerContext;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ma5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4697Ma5 {
    public CallerContext A00;
    public C5224Mk3 A01;
    public EnumC4090MBk A02;
    public 1k7 A03;
    public String A04;
    public final 4MF A05;
    public final 1PS A06;

    public C4697Ma5(4MF r3, 1PS r4) {
        csz.A0n(r4);
        csz.A0o(r3);
        this.A06 = r4;
        this.A05 = r3;
        this.A01 = new C5224Mk3(1js.A2N);
    }

    public final C4439MPo A00() {
        String str = this.A04;
        if (str == null) {
            throw 001.A0P();
        }
        C4439MPo c4439MPo = new C4439MPo();
        c4439MPo.A05 = this.A06;
        c4439MPo.A00 = this.A00;
        c4439MPo.A06 = str;
        c4439MPo.A02 = this.A02;
        c4439MPo.A03 = this.A03;
        c4439MPo.A01 = this.A01;
        c4439MPo.A04 = this.A05;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4439MPo;
    }
}
