package X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3104Lng extends 1NX {
    public FbUserSession A00;
    public MediaViewerTheme A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public 1Jx render(2Gk r77) {
        csz.A0q(r77, 0);
        r77.A09(-447643004, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r77, C1617L7k.A04(this, 105), new Object[0]);
            Integer num = this.A01.A05;
            int iIntValue = num != null ? num.intValue() : this.A02.AvQ();
            20X r1 = 1Rt.A02;
            1Rt r66 = 2QL.A06(2QL.A0Q(r1, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null));
            2JS r70 = 2JS.A07;
            2JR r71 = 2JR.A05;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r11 = 20Y.A02(drawableA07, r1);
            long jA09 = 2J6.A09();
            1Rt r0 = 20Y.A0d(2H1.A0v(r11, 1S9.A06(jA09), 1S9.A06(jA09), 1S9.A06(jA09), 1S9.A06(this.A08 ? jA09 : 2J6.A0B())), true);
            String str = this.A03;
            1Rt r55 = 2Jv.A07(r0, str);
            2JR r61 = 2JR.A03;
            2JS r10 = 2JS.A04;
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r44 = C6616NOn.A00(2QR.A07(2H1.A0h(r1, 1S9.A06(jA09), Fv5.A0l()), L8W.A03(this, 105), 0.0f, 0.0f), r77, this, 115);
            ArrayList arrayListA0z3 = 001.A0z();
            C2625Lfw c2625Lfw = new C2625Lfw();
            c2625Lfw.A00 = iIntValue;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c2625Lfw);
            20V r24 = 20V.A05;
            MigColorScheme migColorScheme = this.A02;
            2QF r22 = 2QF.A0F;
            arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, Fv6.A0T(2QL.A0R(r1, r10), 2J6.A0a()), (2Qs) null, 2QN.A04, r22, (5Dq) null, r24, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z2.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, r61, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, r70, r71, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r77.A07();
            throw th;
        }
    }
}
