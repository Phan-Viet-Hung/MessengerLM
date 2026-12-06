package X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import kotlin.Deprecated;

/* JADX INFO: renamed from: X.Mmg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5336Mmg {
    public static final CdsOpenScreenConfig.BottomSheetMargins A00(Context context) {
        csz.A0n(context);
        if (AbstractC1600L6t.A0r().Aqe(MGU.A04)) {
            return null;
        }
        return new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
    }

    public static final T0l A01(Context context) {
        csz.A0n(context);
        return AbstractC1600L6t.A0r().Aqe(MGU.A02) ? T0l.A03 : T0l.A04;
    }

    public static final NSY A02(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, Hmu hmu, MEJ mej, Boolean bool, Integer num, boolean z) {
        6wt r2 = AbstractC1600L6t.A0r();
        Float fValueOf = r2.Aqe(MGU.A06) ? Float.valueOf(r2.Aal(MGT.A02)) : null;
        float fFvB = r2.FvB(MGX.A03);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, hmu, mej, null, null, fValueOf, Float.valueOf(fFvB), null, null, null, num, z, r2.Aqe(MGU.A07), bool != null ? bool.booleanValue() : r2.Aqe(MGU.A03), false, false, false);
    }

    public static final NSY A03(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, MEJ mej, NR6 nr6, Integer num, Integer num2, boolean z, boolean z2) {
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, mej, nr6, null, null, null, null, null, num, num2, z, z2, false, false, false, false);
    }

    public static final NSY A04(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, MEJ mej, UpZ upZ, Integer num, boolean z) {
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, mej, null, upZ, null, null, null, null, null, num, true, true, z, false, false, false);
    }

    public static final NSY A05(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, NR6 nr6) {
        MEJ mej = MEJ.Default;
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, mej, nr6, null, null, null, null, null, null, null, true, true, true, false, false, true);
    }

    public static final NSY A06(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, NR6 nr6, UpZ upZ, Integer num, boolean z) {
        MEJ mej = MEJ.Default;
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, mej, nr6, upZ, null, null, null, null, null, num, true, true, z, false, false, false);
    }

    public static final NSY A07(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, Integer num) {
        MEJ mej = MEJ.Default;
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, mej, null, null, null, null, null, null, null, num, true, true, false, false, false, false);
    }

    public static final NSY A08(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, T1n t1n, U9o u9o, Vkp vkp) {
        T0l t0l = T0l.A03;
        MEJ mej = MEJ.Default;
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, u9p, null, t0l, t1n, u9o, vkp, null, mej, null, null, null, null, null, null, null, null, true, true, false, false, false, false);
    }

    public static final NSY A09(CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp) {
        return A02(null, cdsBottomSheetDimmingBehaviour, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, MEJ.Default, null, null, false);
    }

    @Deprecated(message = "Use createMetaAiThemedBottomSheetConfig instead to get MetaAI Theming")
    public static final NSY A0A(CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, Hmu hmu, MEJ mej, Float f, Integer num, Integer num2) {
        csz.A0o(mej);
        return AbstractC4534MTl.A00(null, null, null, cdsBottomSheetDimmingBehaviour, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, hmu, mej, null, null, null, f, null, null, num, num2, false, true, true, false, false, false);
    }
}
