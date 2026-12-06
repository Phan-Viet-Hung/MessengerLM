package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lt7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3441Lt7 extends 1NX {
    public final float A00;
    public final FbUserSession A01;
    public final CallerContext A02;
    public final InterfaceC6733NTb A03;
    public final 2Qp A04;
    public final Fqo A05;
    public final Hmn A06;
    public final boolean A07 = true;
    public final Drawable A08;
    public final 1Rt A09;

    public C3441Lt7(Drawable drawable, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC6733NTb interfaceC6733NTb, 2Qp r6, Fqo fqo, 1Rt r8, Hmn hmn, float f) {
        this.A01 = fbUserSession;
        this.A02 = callerContext;
        this.A08 = drawable;
        this.A00 = f;
        this.A05 = fqo;
        this.A03 = interfaceC6733NTb;
        this.A04 = r6;
        this.A06 = hmn;
        this.A09 = r8;
    }

    public 1Jx render(2Gk r9) {
        2Ib r4;
        2Km r0;
        csz.A0q(r9, 0);
        r9.A09(1666929021, 0);
        try {
            2Vu r5 = Fv5.A0H(r9, C1617L7k.A04(this, 78));
            r9.A09(1666929022, 0);
            Function1 function1A0r = Fv4.A0r(r9, L89.A00(r5, this, r9, 47));
            1Rt r3 = this.A09.A01(new 38p(2Jx.A0C, C6608NOf.A01(166)));
            if (4HX.A1X(r5)) {
                8uj r6 = new 8uj(this.A08, 2Qt.A09);
                r4 = 2IW.A00(r9.A0D);
                r0 = new 2Km(r6, ImageView.ScaleType.FIT_XY, 2QL.A07(20Y.A0T(1Rt.A02, function1A0r), this.A00), true);
            } else {
                1PS r1 = r9.A0D;
                r4 = 2IW.A00(r1);
                8f2 r2 = 8f0.A05(r1);
                r2.A23(this.A00);
                r2.A27(this.A05);
                r2.A26(this.A04);
                r2.A25(this.A03);
                r2.A28(this.A02);
                r0 = Fv5.A0C(r2);
            }
            r4.A24(r0);
            2Ii.A00(r4, r3);
            return r4.A23();
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
    }
}
