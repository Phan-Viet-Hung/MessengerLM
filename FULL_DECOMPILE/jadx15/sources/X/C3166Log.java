package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Log, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3166Log extends 1NX {
    public long A00;
    public 1Rt A01;
    public MGY A02;
    public MGW A03;
    public MGX A04;
    public MGX A05;
    public MGX A06;
    public MGX A07;
    public MGX A08;
    public MGX A09;
    public String A0A;
    public Function0 A0B;
    public Function1 A0C;
    public boolean A0D;

    public 1Jx render(2Gk r43) {
        csz.A0q(r43, 0);
        r43.A09(486525179, 0);
        try {
            MGY mgy = this.A02;
            boolean z = this.A0D;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r43, C6570NMs.A00(r43, this, 113), new Object[]{mgy, Boolean.valueOf(z)});
            MGY mgy2 = z ? MGY.A1k : MGY.A2p;
            2JS r36 = 2JS.A04;
            2JR r37 = 2JR.A03;
            1Rt r8 = AbstractC5346Mmq.A0J(r43, this.A01, this.A03);
            MGX mgx = this.A05;
            1Rt r26 = 2H1.A0U(r8, mgx != null ? AbstractC5346Mmq.A0K(r43, mgx) : null);
            MGX mgx2 = this.A04;
            1S9 r30 = mgx2 != null ? AbstractC5346Mmq.A0K(r43, mgx2) : null;
            MGX mgx3 = this.A06;
            1S9 r32 = mgx3 != null ? AbstractC5346Mmq.A0K(r43, mgx3) : null;
            MGX mgx4 = this.A07;
            1Rt r33 = C6613NOk.A00(20Y.A0T(20Y.A0g(2Jv.A06(2Jv.A09(Fv7.A0R(AbstractC1602L6v.A0w(r43, this.A00), 20Y.A02(drawableA00, 2H1.A0y(r26, (1S9) null, mgx4 != null ? AbstractC5346Mmq.A0K(r43, mgx4) : null, (1S9) null, r30, (1S9) null, r32, (1S9) null, (1S9) null, (1S9) null))), "android.app.ActionBar$Tab"), 2ZT.A0I(r43, 2132029446)), z), C6613NOk.A04(this, 155)), this, 156);
            ArrayList arrayListA0z = 001.A0z();
            String str = this.A0A;
            MGV mgv = MGV.A1b;
            1QN r13 = 1QN.A01;
            20X r6 = 1Rt.A02;
            MGX mgx5 = this.A08;
            1Rt r4 = 2H1.A0L(r6, mgx5 != null ? AbstractC5346Mmq.A0K(r43, mgx5) : null);
            MGX mgx6 = this.A09;
            arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0U(r4, mgx6 != null ? AbstractC5346Mmq.A0K(r43, mgx6) : null), r13, null, 1RT.A03, mgy2, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
