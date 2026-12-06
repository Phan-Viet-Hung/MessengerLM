package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.LuK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3515LuK extends 1NX {
    public static final CallerContext A04 = CallerContext.A0A("close_friends_feed_reaction_asset");
    public static final 2Qp A05 = Fv3.A0J(new 2Qr(2Qp.A0i), 8f6.A06);
    public final float A00;
    public final 1Rt A01;
    public final String A02;
    public final String A03;

    public C3515LuK(1Rt r2, String str, String str2) {
        csz.A0g(r2);
        this.A02 = str;
        this.A03 = str2;
        this.A00 = 18.0f;
        this.A01 = r2;
    }

    public 1Jx render(2Gk r8) {
        float f;
        C3231Lpj c3231Lpj;
        csz.A0q(r8, 0);
        String str = this.A03;
        if (str != null) {
            f = this.A00;
            c3231Lpj = new C3231Lpj(str, f);
        } else {
            String str2 = this.A02;
            if (str2 == null) {
                return null;
            }
            8f2 r1 = Fv3.A0G(r8);
            Fv4.A1B(r1, str2, (java.util.Map) null);
            r1.A26(A05);
            r1.A28(A04);
            f = this.A00;
            r1.A0f(f);
            r1.A0S(f);
            r1.A0B();
            c3231Lpj = r1.A00;
            csz.A0a(c3231Lpj);
        }
        return Fv5.A0c(this.A01.A00(Fv7.A0X(1Rt.A02, f)), 2JS.A04, 2JR.A03, 18l.A0w(c3231Lpj));
    }
}
