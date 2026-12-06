package X;

import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LrZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3345LrZ extends 1NX {
    public final Fqo A00;
    public final Function0 A01;
    public final int A02;
    public final MigColorScheme A03;
    public final String A04;

    public C3345LrZ(Fqo fqo, MigColorScheme migColorScheme, String str, Function0 function0, int i) {
        18n.A1B(fqo, str, function0, migColorScheme);
        this.A00 = fqo;
        this.A04 = str;
        this.A01 = function0;
        this.A03 = migColorScheme;
        this.A02 = i;
    }

    public 1Jx render(2Gk r36) {
        Resources resources = Fv3.A0N(r36).A0B.getResources();
        long dimensionPixelSize = ((long) resources.getDimensionPixelSize(this.A02 == 0 ? 2132410382 : 2132410372)) | 9221401712017801216L;
        long dimensionPixelSize2 = ((long) resources.getDimensionPixelSize(2132410372)) | 9221401712017801216L;
        long jA07 = Fv9.A07(resources, 2132410395);
        long jA08 = Fv9.A07(resources, 2132410376);
        long jA09 = Fv9.A07(resources, 2132410435);
        float dimension = resources.getDimension(2132410415) / resources.getDisplayMetrics().scaledDensity;
        long jA010 = Fv9.A07(resources, 2132410373);
        r36.A09(-843494771, 0);
        try {
            1Oi r7 = (1Oi) 2Gp.A00(r36, new 4D4(jA08, 2, jA07, r36), new Object[0]);
            20X r6 = Fv3.A0R(r36);
            1Rt r30 = Fv4.A0S(r6, jA09);
            2JS r19 = 2JS.A04;
            2JR r20 = 2JR.A03;
            1Rt r25 = 20Y.A0T(2H1.A0Y(r6, 1S9.A06(dimensionPixelSize), 1S9.A06(dimensionPixelSize2)), new FzT(this, 80));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r15 = 2QL.A00(r7, r6);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3248Lq0(MEJ.Default, new NMH(3, jA07, r30, this)));
            arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z2, false));
            arrayListA0z.add(8hY.A0U(r36, ANS.A0P(r6, jA010), this.A04, this.A03.ChL(), 2J6.A0b(dimension)));
            return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
