package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Low, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(message = "This component is not maintained and has a non flexible API. Consider using\n      [ToggleButton] instead.\n  ")
public final class C3182Low extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Drawable A07;
    public Drawable A08;
    public Drawable A09;
    public Drawable A0A;
    public ImageView.ScaleType A0B;
    public FbUserSession A0C;
    public 5nA A0D;
    public 1Rt A0E;
    public Boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public 1Jx render(2Gk r14) {
        int i;
        csz.A0q(r14, 0);
        r14.A09(-715339138, 0);
        try {
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 66);
            Object[] objArr = 1OA.A00;
            Object value = ANR.A0U(r14, c6557NMfA02, objArr).getValue();
            r14.A09(-715339137, 0);
            2Vu r9 = ANR.A0U(r14, C6557NMf.A02(value, 65), objArr);
            Drawable drawable = this.A0A;
            1G5 r11 = 7Br.A1D();
            Object value2 = this.A0F;
            r11.element = value2;
            boolean zA1T = 001.A1T(this.A0D);
            if (drawable == null) {
                drawable = this.A08;
            }
            if (value2 == null) {
                value2 = r9.getValue();
                r11.element = value2;
            }
            if (001.A1V(value2)) {
                i = zA1T ? this.A01 : this.A00;
            } else {
                i = zA1T ? this.A06 : this.A05;
            }
            1PS r6 = r14.A0D;
            8fu r5 = 8ft.A04(r6);
            if (001.A1V(r11.element)) {
                drawable = this.A08;
            }
            8ft r1 = r5.A00;
            r1.A09 = drawable;
            r1.A02 = this.A03;
            r1.A00 = i;
            r1.A06 = null;
            r1.A0F = null;
            r1.A05 = this.A04;
            r1.A0B = this.A0B;
            r1.A01 = this.A02;
            r1.A08 = null;
            boolean z = this.A0G;
            r5.A1y(z);
            r5.A1u(z);
            r5.A1I((z && zA1T && (!this.A0I || !001.A1V(r11.element))) ? new 2LP((1PS) null, (Function0) null, new C0600Klr(0, r9, this, r11, r14)) : null);
            r5.A1D(001.A1V(r11.element) ? this.A07 : this.A09);
            r5.A1o(this.A0I ? "android.widget.RadioButton" : Fv2.A00(7));
            if (z) {
                r5.A1P(new 2LP((1PS) null, (Function0) null, L89.A00(r11, this, r14, 3)));
            }
            02y[] r3 = Fv9.A1b();
            1Rt r2 = this.A0E;
            2Ib r4 = 2IW.A00(r6);
            1Jx r0 = r5.A22();
            csz.A0a(r0);
            return Fv3.A0Y(Fv7.A0c(r0, r2, r4), (02y[]) null, r3);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
