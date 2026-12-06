package X;

import android.graphics.Path;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.litho.ComponentTree;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LjV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2845LjV extends 1NX {
    public int A00;
    public 1Rt A01;
    public MigColorScheme A02;
    public Function0 A03;

    public 1Jx render(2Gk r69) {
        csz.A0q(r69, 0);
        r69.A09(-1359601944, 0);
        try {
            int i = this.A00;
            int iA03 = Fv8.A03(r69, C6569NMr.A03(r69, this, 88), new Object[]{Integer.valueOf(i)});
            MigColorScheme migColorScheme = this.A02;
            csz.A0q(migColorScheme, 0);
            int iDCs = migColorScheme.DCs();
            int iFZ9 = migColorScheme.FZ9(1gz.A0I);
            int iFZ10 = migColorScheme.FZ9(1gz.A06);
            if (iFZ9 != iDCs) {
                iFZ10 = iFZ9;
            }
            r69.A09(-1359601943, 0);
            Path path = (Path) NMB.A00(r69, new Object[]{Integer.valueOf(iA03)}, iA03, 8);
            r69.A07();
            r69.A09(-1359601942, 0);
            Function1 function1A02 = C6614NOl.A02(r69, this, 75);
            20X r3 = 1Rt.A02;
            long jA04 = Fv3.A04(i);
            1Rt r6 = Fv4.A0S(r3, jA04);
            2JS r10 = 2JS.A04;
            1Rt r7 = 2QL.A0R(r6, r10);
            if (this.A03 != null) {
                r7 = Fv4.A0V(20Y.A0T(r7, function1A02), r69, 2132020925);
            }
            1Rt r65 = r7.A00(this.A01);
            2JR r46 = 2JR.A03;
            1Rt r51 = 2H1.A0W(20Y.A0G(Fv4.A0S(r3, jA04), iFZ10), Fv5.A0o());
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            1i4 r54 = 1i4.A5p;
            1zw r55 = 1zw.A07;
            2HT r57 = 2HT.A0J;
            1Rt r1 = 20Y.A0E(r3, 0.75f);
            long jA08 = 2J6.A08();
            1Rt r56 = Fv6.A0Q(r1, jA08);
            Integer num = 0Rv.A00;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            arrayListA0z2.add(new 8zP(scaleType, r54, r55, r56, r57, migColorScheme, num));
            String strA0I = 2ZT.A0I(r69, 2132020926);
            20V r21 = 20V.A03;
            2QF r19 = 2QF.A0B;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r14 = 1VA.A03;
            2QN r18 = 2QN.A04;
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r14, (5nA) null, (1Rt) null, (2Qs) null, r18, r19, (5Dq) null, r21, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            String strA0I2 = 2ZT.A0I(r69, 2132035960);
            arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_CENTER, truncateAt, r14, (5nA) null, ANS.A0P(r3, jA08), (2Qs) null, r18, r19, (5Dq) null, 20V.A08, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            1Rt r2 = Fv5.A0X(ANS.A0P(Fv8.A0S(r3, 52), 2J6.A0H()), migColorScheme);
            AU4 au4 = AU3.A00;
            1Rt r41 = 20Y.A0d(Fv6.A0U(r2, 2J6.A0c(26.0f)), true);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new 8zP(scaleType, 1i4.A5i, 1zw.A08, (1Rt) null, r57, migColorScheme, num));
            arrayListA0z.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r10, r46, (5tT) null, (String) null, arrayListA0z3, false));
            return new Qr9(path, new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r10, r46, (5tT) null, (String) null, arrayListA0z, false), (ComponentTree) null, (3bF) null, r65, (RWr) null, false);
        } catch (Throwable th) {
            r69.A07();
            throw th;
        }
    }
}
