package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2933Lkv extends 1NX {
    public RAH A00;
    public MigColorScheme A01;
    public CharSequence A02;
    public CharSequence A03;
    public Function0 A04;

    public 1Jx render(2Gk r55) {
        csz.A0q(r55, 0);
        r55.A09(-962880507, 0);
        try {
            2Vu r6 = L75.A01(r55, 114);
            2JS r42 = 2JS.A04;
            2JR r49 = 2JR.A03;
            20X r3 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r38 = C6616NOn.A00(2Jv.A07(20Y.A0Q(2H1.A0W(r3, Fv5.A0l()), (1S9) null, Fv5.A0s(), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null), this.A02), r6, this, 97);
            ArrayList arrayListA0z2 = 001.A0z();
            int iA04 = Fv7.A04(r6);
            RAH rah = this.A00;
            csz.A0f(rah);
            C3643LwP c3643LwP = new C3643LwP();
            c3643LwP.A00 = iA04;
            c3643LwP.A01 = 48;
            c3643LwP.A02 = rah;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3643LwP);
            CharSequence charSequence = this.A03;
            20V r18 = 20V.A05;
            2QF r16 = 2QF.A0C;
            MigColorScheme migColorScheme = this.A01;
            1Rt r13 = 2Jv.A03(ANS.A0P(r3, 2J6.A0c(6.833334f)));
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r13, (2Qs) null, 2QN.A04, r16, (5Dq) null, r18, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r42, r49, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
