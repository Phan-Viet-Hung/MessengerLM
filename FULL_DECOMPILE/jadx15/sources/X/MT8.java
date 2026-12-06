package X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT8 {
    public static final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, CanvasCameraRollParams canvasCameraRollParams, Function1 function1) {
        ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
        Szl szl = new Szl((Float) null, false, false);
        U9o u9o = U9o.A05;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        AbstractC4944MeE.A00(context, canvasCameraRollParams, AbstractC5336Mmg.A07(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, u9o, szl, null), interfaceC6707NSb, C6570NMs.A00(function1, canvasCameraRollParams, 11));
    }
}
