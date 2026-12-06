package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2771LiJ extends 1NX {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;

    public 1Jx render(2Gk r32) {
        20X r3 = Fv3.A0S(r32, 0);
        long jA0G = 2J6.A0G();
        1Rt r21 = 2H1.A0W(r3, 1S9.A06(jA0G));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r10 = Fv6.A0X(r3, jA0G);
        ArrayList arrayListA0z2 = 001.A0z();
        View.OnClickListener onClickListener = this.A01;
        if (onClickListener != null) {
            FbUserSession fbUserSession = this.A02;
            Integer num = 0Rv.A0Y;
            Integer num2 = 0Rv.A0C;
            csz.A0n(fbUserSession);
            C2938Ll0 c2938Ll0 = new C2938Ll0();
            c2938Ll0.A02 = fbUserSession;
            c2938Ll0.A00 = 2132036213;
            c2938Ll0.A04 = num;
            c2938Ll0.A01 = onClickListener;
            c2938Ll0.A03 = num2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2938Ll0);
        }
        View.OnClickListener onClickListener2 = this.A00;
        if (onClickListener2 != null) {
            FbUserSession fbUserSession2 = this.A02;
            Integer num3 = 0Rv.A0Y;
            Integer num4 = 0Rv.A0C;
            csz.A0n(fbUserSession2);
            C2938Ll0 c2938Ll1 = new C2938Ll0();
            c2938Ll1.A02 = fbUserSession2;
            c2938Ll1.A00 = 2132018999;
            c2938Ll1.A04 = num3;
            c2938Ll1.A01 = onClickListener2;
            c2938Ll1.A03 = num4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2938Ll1);
        }
        arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
