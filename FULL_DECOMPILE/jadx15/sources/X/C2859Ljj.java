package X;

import android.text.Layout;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ljj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2859Ljj extends 1NX {
    public CharSequence A00;
    public String A01;
    public List A02;
    public Function1 A03;

    public 1Jx render(2Gk r37) {
        20X r8 = Fv3.A0S(r37, 0);
        1Rt r26 = 2H1.A0W(2H1.A02(r8), Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A01;
        if (str != null) {
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A00;
            arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, null, null, C5078Mgb.A00(str, null, num2), null, MBF.ON_SURFACE, null, null, null, num, num2, false, true));
        }
        CharSequence charSequence = this.A00;
        if (charSequence != null) {
            5Hc r30 = 5Hc.A06;
            arrayListA0z.add(new FDSText(1js.A2C, L78.A02(L78.A00, null, null, null, Fv5.A0t(), null, null), r30, null, new C2496Ld7(null, null, null, null, null, null, 0, 524287, 0L, false, false), charSequence));
        }
        for (C2388LbB c2388LbB : this.A02) {
            2JS r15 = 2JS.A04;
            1Rt r10 = C6616NOn.A00(2H1.A0V(2H1.A02(r8), Fv5.A0m()), c2388LbB, this, 116);
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = c2388LbB.A01;
            if (str2 == null) {
                str2 = "";
            }
            arrayListA0z2.add(new FDSText(1js.A1h, null, 5Hc.A06, null, null, str2));
            arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
