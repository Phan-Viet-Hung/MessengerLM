package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3259LqB extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("QuicksilverFbIconSpec");
    public FbUserSession A00;
    public 1Rt A01;

    public 1Jx render(2Gk r8) {
        csz.A0q(r8, 0);
        20X r5 = this.A01;
        if (r5 == null) {
            r5 = 1Rt.A02;
        }
        ArrayList arrayListA0z = 001.A0z();
        C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r8.A0D);
        c1843LHwA0F.A0X(ady.A0k);
        c1843LHwA0F.A0V();
        c1843LHwA0F.A0Y(18k.A1Y(18k.A0X(this.A00, 0), 72341564391564421L) ? EnumC4248MHx.SIZE_32 : EnumC4248MHx.SIZE_24);
        c1843LHwA0F.A0a(1js.A09);
        LH3.A09(A02, c1843LHwA0F, arrayListA0z);
        return 7Bs.A0L(r5, arrayListA0z, false);
    }
}
