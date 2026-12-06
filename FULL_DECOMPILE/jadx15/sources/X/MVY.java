package X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MVY {
    public static C3968M6m A00;

    public static final void A00(Context context, NR6 nr6, InterfaceC6707NSb interfaceC6707NSb, ImagineEditCanvasParams imagineEditCanvasParams, NRZ nrz, Function0 function0, Function1 function1, Function1 function2) {
        csz.A0n(context);
        int iAYS = AbstractC1600L6t.A0r().AYS(MGY.A1t, true);
        T0C t0c = T0C.A00;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        Integer num = 0Rv.A00;
        ColorData colorData = new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, iAYS, iAYS);
        UpZ upZA0d = !imagineEditCanvasParams.A0H ? AbstractC1603L6w.A0d() : null;
        AbstractC4944MeE.A00(context, imagineEditCanvasParams, AbstractC5336Mmg.A06(colorData, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, T1o.A0e, t0c, nr6, upZA0d, num, true), interfaceC6707NSb, new C6554NMc(23, imagineEditCanvasParams, nrz, function1, function0, function2));
    }
}
