package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2768LiG extends 1NX {
    public FbUserSession A00;
    public EnumC4068MAn A01;
    public Function1 A02;

    public 1Jx render(2Gk r20) {
        2JS r12 = Fv3.A0r(r20, 0);
        2JR r14 = 2JR.A03;
        1Rt r9 = AbstractC5343Mmn.A0F(1js.A2N, r20.A0D, Fv5.A0T(1Rt.A02, 100.0f));
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A00;
        Function1 function1 = this.A02;
        String strA0I = 2ZT.A0I(r20, 2132022606);
        csz.A0q(function1, 0);
        C4301MJy c4301MJy = new C4301MJy();
        c4301MJy.A01 = function1;
        c4301MJy.A00 = strA0I;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0I2 = 2ZT.A0I(r20, this.A01.ordinal() == 0 ? 2132027290 : 2132022348);
        String strA0I3 = 2ZT.A0I(r20, this.A01.ordinal() == 0 ? 2132027289 : 2132022347);
        LHB lhb = new LHB("FDSFailedLoadingState");
        lhb.A02 = num;
        lhb.A00 = c4301MJy;
        lhb.A01 = num;
        lhb.A04 = strA0I2;
        lhb.A03 = strA0I3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(lhb);
        return new 2IP(r9, (1S9) null, (1S9) null, r12, r12, r14, (5tT) null, (String) null, arrayListA0z, false);
    }
}
