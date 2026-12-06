package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.facepile.FDSFacepile;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2770LiI extends 1NX {
    public int A00;
    public CharSequence A01;
    public List A02;

    public 1Jx render(2Gk r28) {
        2JS r21 = Fv3.A0r(r28, 0);
        r28.A09(222872626, 0);
        try {
            1S9 r17 = 1S9.A06(AbstractC5343Mmn.A0B(69D.A10, r28.A0D, r28));
            20X r16 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            Integer num = 0Rv.A0C;
            List list = this.A02;
            int i = this.A00;
            CallerContext callerContext = CallerContext.A08;
            Integer num2 = 0Rv.A01;
            Integer num3 = 0Rv.A00;
            1js r2 = 1js.A2N;
            C5600MsW c5600MsW = new C5600MsW();
            c5600MsW.A00 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(FDSFacepile.A03(callerContext, null, c5600MsW, null, null, num, num2, num3, num3, list, 3, i));
            CharSequence charSequence = this.A01;
            arrayListA0z.add(new FDSText(1js.A2C, null, 5Hc.A08, null, null, charSequence));
            return new 2JV(r16, r17, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
