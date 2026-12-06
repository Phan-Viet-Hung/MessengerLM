package X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8E extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "PromptPiecePreviewFragment";

    public static final void A02(M8E m8e, Function0 function0) {
        M8X m8x;
        C6024MzY c6024MzY;
        csz.A0n(m8e);
        Fragment fragment = ((Fragment) m8e).mParentFragment;
        if (!(fragment instanceof M8X) || (m8x = (M8X) fragment) == null) {
            throw 001.A0Q("Parent fragment must be PromptPiecePreviewLauncherFragment");
        }
        NR8 nr8A0E = m8x.A0E();
        if (!(nr8A0E instanceof C6024MzY) || (c6024MzY = (C6024MzY) nr8A0E) == null) {
            return;
        }
        c6024MzY.AXj(function0);
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        MEJ mej = MEJ.ForceDarkMode;
        MGY mgy = MGY.A3p;
        MGV mgv = MGV.A0E;
        long jA06 = 2J6.A06();
        QJa qJa = QJa.A00;
        return new C5341Mml(null, null, null, null, mej, null, null, M9I.A00, mgy, MGY.A2d, null, mgv, "", null, null, qJa, null, null, null, jA06, false, false, false, false, false, false, false, false, true, false);
    }
}
