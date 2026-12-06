package X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTW {
    public static void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, NRZ nrz, ImagineVideoParams imagineVideoParams, Function1 function1) {
        int iAYS = AbstractC1600L6t.A0r().AYS(MGY.A1t, true);
        T0C t0c = T0C.A00;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        Integer num = 0Rv.A00;
        ColorData colorData = new ColorData((DspSpectrumRef) null, (DspSpectrumRef) null, iAYS, iAYS);
        UpZ upZA0d = AbstractC1603L6w.A0d();
        U9o u9o = T1o.A0e;
        AbstractC4944MeE.A00(context, imagineVideoParams, AbstractC5336Mmg.A06(colorData, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, u9o, t0c, null, upZA0d, num, true), interfaceC6707NSb, L7M.A00(interfaceC6707NSb, imagineVideoParams, function1, nrz, 47));
    }
}
