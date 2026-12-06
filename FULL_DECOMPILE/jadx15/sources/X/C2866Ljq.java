package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ljq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2866Ljq extends 1NX {
    public FbUserSession A00;
    public FvK A01;
    public U6d A02;
    public String A03;

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        r34.A09(-421486299, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r34, L7G.A03(this, 52), new Object[0]);
            r34.A09(-421486298, 0);
            MSX msx = (MSX) L7B.A04(r34, new Object[0], 148);
            r34.A07();
            1PS r4 = r34.A0D;
            1PW r6 = r4.A0E;
            String strA0A = r6.A0A(2132019533);
            if (strA0A == null) {
                strA0A = "";
            }
            2JR r28 = 2JR.A03;
            20X r10 = 1Rt.A02;
            1Rt r22 = C6615NOm.A00(20Y.A0T(Fv7.A0Z(2QL.A0Q(Fv7.A0W(r10), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), strA0A), L89.A00(msx, this, r34, 61)), msx, this, 11);
            ArrayList arrayListA0z = 001.A0z();
            8f2 r5 = 8f0.A05(r4);
            2JS r1 = 2JS.A04;
            r5.A1X(r1);
            r5.A0S(60.0f);
            r5.A0f(60.0f);
            r5.A1E(drawableA07);
            2Ii.A00(r5, 2QL.A06(r10));
            Fv7.A1I(r5, arrayListA0z);
            1Rt r11 = 2QL.A0R(2QL.A06(r10), r1);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0A2 = r6.A0A(2132019533);
            if (strA0A2 == null) {
                strA0A2 = "";
            }
            arrayListA0z2.add(new 7FB((1Rt) null, 2Qs.A08, strA0A2, 0Rv.A1G, 0Rv.A0d, Integer.MAX_VALUE, true));
            arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r28, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
