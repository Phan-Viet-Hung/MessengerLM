package X;

import android.content.res.Configuration;
import android.graphics.drawable.RippleDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.Lnc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3100Lnc extends 1NX {
    public float A00;
    public int A01;
    public FbUserSession A02;
    public 1i4 A03;
    public 19I A04;
    public 5nA A05;
    public MigColorScheme A06;
    public String A07;
    public boolean A08;

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public 1Jx render(2Gk r10) {
        boolean z;
        1PS r2 = Fv3.A0N(r10);
        1PW r0 = r2.A0E;
        float f = this.A00;
        float fA01 = AbstractC1600L6t.A01(r0.A03(f));
        int iFZ9 = this.A06.FZ9(2BO.A0B);
        boolean z2 = this.A08;
        int i = this.A01;
        RippleDrawable rippleDrawableA01 = z2 ? 2QY.A01(fA01, i, iFZ9, iFZ9) : 2QY.A01(fA01, iFZ9, i, i);
        Configuration configuration = r2.A04().getConfiguration();
        if (configuration != null) {
            z = (configuration.uiMode & 48) == 32;
        }
        return new 2Km(2KU.A02(18l.A0A(r2.A0B), 19I.A07(this.A04).A0B(this.A03, 0), (z2 || z) ? -1 : 0), ImageView.ScaleType.CENTER, 20Y.A0T(2Jv.A07(20Y.A0b(20Y.A02(rippleDrawableA01, Fv7.A0X(1Rt.A02, f)), !z2), this.A07), new NIS(this.A05, 2)), true);
    }
}
