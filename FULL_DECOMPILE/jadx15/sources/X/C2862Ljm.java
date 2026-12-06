package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ljm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2862Ljm extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public boolean A03;

    public 1Jx render(2Gk r7) {
        Drawable drawableA04;
        2Qm r3 = 2Qk.A04(Fv3.A0N(r7), 0);
        Fv4.A1T(r3, r7, 2132033010);
        r3.A2F();
        boolean z = this.A03;
        r3.A2Q(z ? 2QF.A0I : 2QF.A07);
        MigColorScheme migColorScheme = this.A01;
        r3.A2S(migColorScheme);
        if (z) {
            float fA04 = AbstractC1601L6u.A04(r7, 108.0f);
            int iCh2 = migColorScheme.Ch2();
            int iCh5 = migColorScheme.Ch5();
            drawableA04 = 2QY.A01(fA04, iCh2, iCh5, iCh5);
        } else {
            drawableA04 = 2QY.A04(Fv4.A01(r7, 108), migColorScheme.BX5());
        }
        r3.A1D(drawableA04);
        r3.A0p(16.0f);
        r3.A0q(10.0f);
        r3.A25();
        r3.A1x(z);
        r3.A2N(ANR.A0T(new Fvs(this, 33)));
        return ANR.A0V(r3);
    }
}
