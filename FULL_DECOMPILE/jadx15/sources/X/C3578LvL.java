package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.LvL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3578LvL extends 1NX {
    public static final CallerContext A0G = CallerContext.A0A("AiBotPickerChatHistoryItemComponent");
    public int A00;
    public int A01;
    public long A02;
    public Uri A03;
    public 7HZ A04;
    public MH9 A05;
    public FbUserSession A06;
    public MQP A07;
    public MigColorScheme A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;

    private final 2Qk A03(65P r3, 2QF r4, 20V r5, String str) {
        if (str == null) {
            return null;
        }
        2Qm r1 = AbstractC1604L6x.A0N(r3);
        r1.A2S(this.A08);
        r1.A2T(str);
        r1.A2R(r5);
        r1.A2Q(r4);
        r1.A0E();
        r1.A2J(1);
        r1.A0W(70.0f);
        r1.A24();
        Fv5.A1N(r1, 2QH.A09);
        r1.A0B();
        return r1.A01;
    }

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        18w r2 = 18w.A00(100295);
        20X r0 = 1Rt.A02;
        2JS r7 = 2JS.A04;
        1Rt r9 = 2QR.A07(C6616NOn.A00(Fv7.A0W(20Y.A0c(2H1.A0F(2QL.A0R(r0, r7), Fv8.A0n()), false)), r2, this, 29), C6616NOn.A02(r2, this, 30), 0.0f, 0.0f);
        1Rz r4 = Fv3.A0a();
        2Qt r3 = 2Qt.A01;
        2Qr r1 = new 2Qr(2Qp.A0i);
        r1.A08(r3);
        2Qp r5 = Fv3.A0J(r1, 8f6.A05);
        8f2 r6 = Fv3.A0G(r20);
        r6.A24(this.A03);
        r6.A0R(0.0f);
        r6.A0O(1.0f);
        r6.A26(r5);
        r6.A28(A0G);
        r6.A0S(70.0f);
        r6.A0f(70.0f);
        r6.A1X(r7);
        2QH r8 = 2QH.A04;
        r6.A0m(ANR.A01(r8));
        r6.A0h(ANR.A01(r8));
        r4.A00(Fv5.A0C(r6));
        r4.A00(A03(r20, 2QF.A0B, 20V.A03, this.A0F));
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(A03(r20, 2QF.A0D, 20V.A04, this.A0A), r4), false);
    }
}
