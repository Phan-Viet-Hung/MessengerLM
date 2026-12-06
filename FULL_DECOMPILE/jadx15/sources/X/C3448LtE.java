package X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3448LtE extends 1NX {
    public static final Rect A0A = new Rect(0, 0, 0, 0);
    public static final RectF A0B = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public 5nA A06;
    public 1Rt A07;
    public CharSequence A08;
    public boolean A09;

    public 1Jx render(2Gk r10) {
        csz.A0q(r10, 0);
        AjO ajO = (AjO) 190.A03(131115);
        r10.A09(1811289220, 0);
        try {
            boolean z = this.A09;
            Drawable drawableA07 = Fv6.A07(r10, L7G.A03(this, 82), new Object[]{Boolean.valueOf(z), Integer.valueOf(this.A01)});
            1PS r5 = r10.A0D;
            2RU r2 = 1Rq.A04(r5, 0);
            r2.A1o("android.app.ActionBar$Tab");
            r2.A1l(2ZT.A0I(r10, 2132028632));
            r2.A0E();
            r2.A1D(drawableA07);
            r2.A1I(new 2LP((1PS) null, (Function0) null, C6615NOm.A04(r10, this, 19)));
            r2.A0I();
            r2.A2B(1);
            2Ii.A00(r2, 1Rt.A02.A01(new 38p(2Jx.A0C, C1612L7f.A03(this, 28))));
            r2.A0q(4.0f);
            r2.A20(z);
            r2.A2K(ajO.getTransformation(this.A08, (View) null));
            r2.A2C(this.A03);
            r2.A2F(this.A04);
            r2.A1c(2J8.A02, 16.0f);
            r2.A2H(1ms.A00(r5.A0B, 0Rv.A0N));
            int i = this.A05;
            if (i > 0) {
                r2.A18(i);
            }
            1P0 r3 = r2.A24();
            02y[] r4 = Fv8.A1a();
            1Rt r1 = this.A07;
            if (r1 != null) {
                r3 = Fv7.A0c(r3, r1, 2IW.A00(r5));
            }
            return Fv3.A0Y(r3, r4, (02y[]) null);
        } catch (Throwable th) {
            r10.A07();
            throw th;
        }
    }
}
