package X;

import android.text.Layout;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LpC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3198LpC extends 1NX {
    public 1Jx render(2Gk r41) {
        2JS r3 = Fv3.A0r(r41, 0);
        2JR r28 = 2JR.A03;
        20X r30 = 1Rt.A02;
        1Rt r5 = Fv7.A0W(r30);
        1Rt r22 = 2QL.A06(AbstractC5343Mmn.A0F(1js.A0c, r41.A0D, r5));
        ArrayList arrayListA0z = 001.A0z();
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new C1834LHb(ady.A0x, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE, 1js.A1g, null, MCA.ON_MEDIA, false));
        Integer num = 0Rv.A0C;
        C5072MgU c5072MgUA00 = C5072MgU.A00(r41, 2132023855);
        1js r8 = 1js.A1j;
        MBF mbf = MBF.ON_MEDIA;
        arrayListA0z2.add(new LHX(Layout.Alignment.ALIGN_NORMAL, null, r8, null, L78.A00((L78) L78.A00.A0L(r3), Fv5.A0l()), c5072MgUA00, null, null, mbf, null, null, null, num, 0Rv.A00, false, true));
        String strA0I = 2ZT.A0I(r41, 2132019611);
        Integer num2 = 0Rv.A0u;
        ady adyVar = ady.AJ6;
        Integer num3 = 0Rv.A01;
        arrayListA0z2.add(new FDSButton(adyVar, null, num2, num3, num3, strA0I, L82.A01(55), false, true, false));
        arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, r3, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r3, r28, (5tT) null, (String) null, arrayListA0z, false);
    }
}
