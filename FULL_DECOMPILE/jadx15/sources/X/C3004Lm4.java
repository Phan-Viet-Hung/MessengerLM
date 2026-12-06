package X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lm4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3004Lm4 extends 1NX {
    public int A00;
    public MigColorScheme A01;
    public GD7 A02;
    public MLD A03;
    public Function1 A04;
    public fum A05;

    public 1Jx render(2Gk r19) {
        csz.A0q(r19, 0);
        r19.A09(1645727702, 0);
        try {
            2np r5 = L7B.A01(r19, 152);
            r19.A09(1645727703, 0);
            2np r13 = L7B.A01(r19, 153);
            r19.A09(1645727704, 0);
            Drawable drawableA07 = Fv6.A07(r19, C1664L9f.A03(r19, this, 84), new Object[]{this.A01});
            boolean zA1Z = AbstractC1603L6w.A1Z(r19.A0D.A0B, 1);
            r19.A09(1645727705, 0);
            int i = this.A00;
            Integer numValueOf = Integer.valueOf(i);
            Boolean boolValueOf = Boolean.valueOf(zA1Z);
            T4r t4r = (T4r) 2Gp.A00(r19, new C6524NKy(15, drawableA07, this, zA1Z), new Object[]{drawableA07, numValueOf, boolValueOf});
            r19.A07();
            r19.A09(1645727706, 0);
            MLD mld = this.A03;
            1PX r7 = mld.A03;
            LA6 la6 = (LA6) 2Gp.A00(r19, new C6524NKy(16, r13, this, zA1Z), new Object[]{r13, r7, numValueOf, boolValueOf});
            r19.A07();
            r19.A09(1645727707, 0);
            C1664L9f.A04(r19, t4r, this, new Object[]{t4r, r7}, 83);
            r19.A07();
            r19.A09(1645727708, 0);
            1PX r12 = 4qk.A00(r19, r7, C1612L7f.A03(this, 7));
            return new 2IM(2QL.A0Q(2QR.A06(2QR.A07(5H5.A05(mld.A01, 2H1.A09(Fv8.A0R(Fv3.A0R(r19), i), 2J6.A0N())), C6615NOm.A04(r5, this, 12), 0.0f, 0.0f), C1612L7f.A03(r5, 6), 0.0f, 0.0f), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), (2JS) null, (2JR) null, new NNW(3, r12, r13, t4r, this, la6, zA1Z));
        } catch (Throwable th) {
            r19.A07();
            throw th;
        }
    }
}
