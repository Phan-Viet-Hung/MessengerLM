package X;

import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LtB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3445LtB extends 1NX {
    public Drawable A00;
    public Drawable A01;
    public 1Rt A02;
    public MGV A03;
    public InterfaceC6699NRt A04;
    public MPE A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    private final 1Rt A03() {
        20X r2 = 1Rt.A02;
        Float fA0i = ANR.A0i();
        1Rt r3 = 2QL.A0Q(r2, (1S9) null, fA0i, fA0i, (Float) null);
        MPE mpe = this.A05;
        return 2QL.A04(Fv7.A0X(2H1.A0G(r3, Fv7.A0x(mpe.A00)), mpe.A01));
    }

    public 1Jx render(2Gk r51) {
        02y r0;
        TlG gvg;
        csz.A0q(r51, 0);
        r51.A09(-1521154395, 0);
        try {
            boolean z = this.A09;
            Drawable drawableA07 = Fv6.A07(r51, new C6568NMq(r51, this, 72), new Object[]{Boolean.valueOf(z)});
            r51.A09(-1521154394, 0);
            Drawable drawable = this.A01;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r51, C6562NMk.A04(this, 159), new Object[]{drawable});
            r51.A09(-1521154393, 0);
            2Vu r13 = Fv5.A0H(r51, C6568NMq.A01(drawableA00, this, 74));
            r51.A09(-1521154392, 0);
            Drawable drawableA08 = Fv6.A07(r51, new C6568NMq(r51, this, 73), new Object[]{this.A04});
            r51.A09(-1521154391, 0);
            String str = this.A06;
            2mN r3 = Fv3.A0X(0SF.A0b("FADE_CONVERSATION_STARTERS_IN", str));
            Fv6.A1G(r3, 2ae.A00);
            Fv3.A1F(new AccelerateDecelerateInterpolator(), r3, 500);
            2mc.A00(r51, r3);
            r51.A07();
            2JS r15 = 2JS.A04;
            20X r4 = 1Rt.A02;
            1Rt r39 = 20Y.A0e(20Y.A0b(4bK.A01(r51.A0D, 20Y.A02(this.A00, 2H1.A0O(2H1.A02(AbstractC1601L6u.A0T(r4, this.A05.A02)), Fv5.A0l())), 0SF.A0b("FADE_CONVERSATION_STARTERS_IN", str)), z), z).A00(this.A02);
            ArrayList arrayListA0z = 001.A0z();
            C4404MOf c4404MOf = (C4404MOf) r13.getValue();
            boolean z2 = c4404MOf.A02;
            PorterDuffColorFilter porterDuffColorFilterA0A = null;
            if (z2) {
                1Rt r1 = Fv6.A0X(A03(), 2J6.A0V());
                if (drawable != null) {
                    r1 = 20Y.A02(drawable, r1);
                }
                r0 = 02y.A00(r1, (Object) null);
            } else {
                r0 = 02y.A00(A03(), 8f6.A00(Fv3.A00(r51, 2J6.A09())));
            }
            1Rt r10 = (1Rt) r0.first;
            8f6 r2 = (8f6) r0.second;
            Fqo fqo = c4404MOf.A01;
            if (fqo instanceof 8f4) {
                if (drawableA08 == null) {
                    drawableA08 = drawableA07;
                }
                gvg = new GVG(drawableA08, ImageView.ScaleType.CENTER_CROP, r10);
            } else {
                if (z2) {
                    porterDuffColorFilterA0A = AbstractC5346Mmq.A0A(r51, this.A09 ? MGY.A2b : MGY.A1c);
                }
                gvg = new TlG(porterDuffColorFilterA0A, c4404MOf.A00, (Drawable) null, ImageView.ScaleType.CENTER_CROP, new C5635Mt5(r13, c4404MOf, this), r2, fqo, (5Tr) null, 2QL.A05(r4).A00(r10), "MetaAiVoiceConversationStarterComponent", 0, false, true, false, false);
            }
            arrayListA0z.add(gvg);
            arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0R(r4, r15), 1QN.A07, null, 1RT.A03, z ? MGY.A2d : MGY.A1M, this.A03, GqK.A00, this.A08, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            return new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r51.A07();
            throw th;
        }
    }
}
