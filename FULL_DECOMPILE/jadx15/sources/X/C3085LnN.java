package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LnN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3085LnN extends 1NX {
    public float A00;
    public FbUserSession A01;
    public 2Qs A02;
    public MigColorScheme A03;
    public 4aA A04;
    public C2524Lds A05;
    public Function0 A06;
    public boolean A07;

    public 1Jx render(2Gk r9) {
        1PS r5 = Fv3.A0N(r9);
        2Qm r2 = 2Qk.A04(r5, 0);
        r2.A0E();
        r2.A2S(this.A03);
        C2422Lbj c2422Lbj = this.A05.A02;
        0BZ r6 = new 0BZ(r5.A04(), Fv3.A0A(c2422Lbj.A03));
        r6.A05("[[subject]]", SpannableString.valueOf(c2422Lbj.A02));
        int i = this.A05.A02.A00;
        r6.A05("[[expiration]]", SpannableString.valueOf(2ZT.A0L(r9, new Object[]{Integer.valueOf(i)}, 2131886428, i)));
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(2ZT.A0I(r9, 2132033264));
        spannableStringA0I.setSpan(new C1706LAw(this, 2), 0, spannableStringA0I.length(), 33);
        spannableStringA0I.setSpan(new ForegroundColorSpan(this.A03.C4J()), 0, spannableStringA0I.length(), 33);
        spannableStringA0I.setSpan(AbstractC1600L6t.A0J(1), 0, spannableStringA0I.length(), 33);
        r6.A05("[[Change]]", SpannableString.valueOf(spannableStringA0I));
        Fv6.A1Q(r2, AbstractC1600L6t.A0I(QJX.A0Y(4HW.A0H(r6))));
        r2.A2P(this.A02);
        r2.A1A(2132410382);
        r2.A0R(this.A00);
        r2.A2X(true);
        r2.A2V(true);
        boolean z = this.A07;
        2J8 r1 = 2J8.A03;
        if (z) {
            r2.A1Z(r1, 10.0f);
        } else {
            r2.A1e(r1, 2132410395);
        }
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        7Bt.A1M(r2, arrayListA0z);
        return Fv5.A0d(r3, arrayListA0z, false);
    }
}
