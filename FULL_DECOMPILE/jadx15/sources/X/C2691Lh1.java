package X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2691Lh1 extends 1NX {
    public C6002MzC A00;
    public C4425MPa A01;

    public 1Jx render(2Gk r34) {
        Integer num;
        MCS mcs;
        1i4 r25;
        2JS r15 = Fv3.A0r(r34, 0);
        C6002MzC c6002MzC = this.A00;
        2QH r0 = 2QH.A05;
        1S9 r11 = 1S9.A07(r0);
        20X r2 = 1Rt.A02;
        1Rt r1 = 2Jv.A09(2H1.A0V(r2, 1S9.A07(r0)), "android.widget.RadioButton");
        C4425MPa c4425MPa = this.A01;
        String str = c4425MPa.A03;
        1Rt r10 = C1612L7f.A00(Fv7.A0b(2Jv.A0B(2Jv.A07(r1, str), true), C1612L7f.A03(this, 34)), this, 35);
        ArrayList arrayListA0z = 001.A0z();
        String str2 = c4425MPa.A02;
        Integer num2 = 0Rv.A01;
        MCS mcs2 = MCS.TEXT_PRIMARY;
        arrayListA0z.add(c6002MzC.E8D(new C5147Mhm(null, r2, null, mcs2, str2, num2, Integer.MAX_VALUE, true)));
        arrayListA0z.add(c6002MzC.E8D(new C5147Mhm(null, 2QL.A0Q(r2, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), null, mcs2, str, 0Rv.A0C, Integer.MAX_VALUE, true)));
        if (c4425MPa.A05) {
            num = 0Rv.A0j;
            mcs = MCS.ACCENT;
        } else {
            num = 0Rv.A0u;
            mcs = MCS.ICON_SECONDARY;
        }
        MigColorScheme migColorScheme = c6002MzC.A01;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 5:
                r25 = 1i4.A1p;
                break;
            default:
                r25 = 1i4.A1y;
                break;
        }
        1zw r26 = 1zw.A07;
        2HT r28 = num == 0Rv.A0j ? 2HT.A03 : AbstractC4925Mdv.A00(mcs);
        if (iIntValue != 5) {
            num2 = 0Rv.A00;
        }
        arrayListA0z.add(new 8zP(ImageView.ScaleType.CENTER_INSIDE, r25, r26, r2, r28, migColorScheme, num2));
        return new 2JV(r10, r11, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
