package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mf4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4995Mf4 {
    public static final Integer A00 = 0Rv.A09;

    public static final void A00(Context context, FragmentActivity fragmentActivity, InterfaceC6707NSb interfaceC6707NSb, C4713MaP c4713MaP, C4843Mca c4843Mca, String str, C5309Mm7 c5309Mm7) {
        csz.A0f(interfaceC6707NSb);
        AoM aoMA00 = AoL.A00(A00);
        AbstractC4953MeN.A01(aoMA00, "sheet_open");
        aoMA00.A05(c4713MaP);
        aoMA00.A03();
        M98 m98 = new M98(interfaceC6707NSb, 0Rv.A0N, 48);
        m98.A00 = interfaceC6707NSb;
        m98.A02 = c4843Mca;
        m98.A01 = c4713MaP;
        m98.A04 = c5309Mm7;
        m98.A03 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Szl szl = new Szl(Float.valueOf(0.6f), true, false);
        U9o u9o = U9o.A05;
        AbstractC4958MeS.A00(context, fragmentActivity, null, AbstractC5336Mmg.A09(CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, AbstractC5336Mmg.A00(context), AbstractC5336Mmg.A01(context), T1o.A0d, u9o, szl), null, null, m98, 18j.A00(1315), true);
    }
}
