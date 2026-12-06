package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.MPo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4439MPo {
    public CallerContext A00;
    public C5224Mk3 A01;
    public EnumC4090MBk A02;
    public 1k7 A03;
    public 4MF A04;
    public 1PS A05;
    public String A06;

    public final int A00(1js r2) {
        csz.A0n(r2);
        1k7 r0 = this.A03;
        return r0 != null ? r0.A04(r2) : Fv5.A01(r2, this.A05);
    }

    public final int A01(C5224Mk3 c5224Mk3) {
        csz.A0n(c5224Mk3);
        1js r0 = c5224Mk3.A02;
        if (r0 != null) {
            return A00(r0);
        }
        return 1k7.A03(this.A05.A0B) ? c5224Mk3.A00 : c5224Mk3.A01;
    }

    public final C4697Ma5 A02() {
        C4697Ma5 c4697Ma5 = new C4697Ma5(this.A04, this.A05);
        c4697Ma5.A03 = this.A03;
        c4697Ma5.A00 = this.A00;
        c4697Ma5.A02 = this.A02;
        c4697Ma5.A04 = this.A06;
        C5224Mk3 c5224Mk3 = this.A01;
        if (c5224Mk3 != null) {
            c4697Ma5.A01 = c5224Mk3;
        }
        return c4697Ma5;
    }
}
