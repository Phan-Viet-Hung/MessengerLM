package X;

import android.app.Application;
import android.content.Context;
import android.transition.Fade;
import android.transition.Transition;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mlw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5301Mlw {
    public static C4008M8f A00;
    public static C3967M6l A01;
    public static final Set A02 = 18r.A0O(new Integer[]{AbstractC1600L6t.A0v(), 4HW.A0l(), AbstractC1600L6t.A0w(), 5});

    public static final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineCanvasParams imagineCanvasParams, NRZ nrz, Function0 function0, Function0 function1, Function1 function2, Function1 function3) {
        ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
        float f = imagineCanvasParams.A00;
        VNJ vnj = f < 1.0f ? new VNJ(f, false) : new Szl((Float) null, false, false);
        U9o u9o = U9o.A05;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        MEJ mej = MEJ.Default;
        Integer num = 0Rv.A00;
        C6020MzU c6020MzU = new C6020MzU(function1, 0);
        Float fValueOf = Float.valueOf(100.0f);
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        CdsBottomSheetDimmingBehaviour.Default r10 = CdsBottomSheetDimmingBehaviour.Default.A00;
        csz.A0o(mej);
        AbstractC4944MeE.A00(context, imagineCanvasParams, AbstractC4534MTl.A00(null, colorDataA00, null, r10, null, u9p, bottomSheetMargins, t0l, t1n, u9o, (Vkp) vnj, c6020MzU, mej, null, null, null, null, null, fValueOf, null, num, true, true, true, false, false, false), interfaceC6707NSb, new NMU(11, imagineCanvasParams, function3, function0, function1, nrz, function2));
    }

    public static final void A01(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineCanvasParams imagineCanvasParams, NRZ nrz, Function0 function0, Function1 function1, Function1 function2) {
        ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
        T0C t0c = T0C.A00;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        Integer num = 0Rv.A00;
        Transition transition = UpZ.A05;
        UpZ upZ = new UpZ(new Fade(), new Fade(), transition, transition);
        U9o u9o = T1o.A0e;
        AbstractC4944MeE.A00(context, imagineCanvasParams, AbstractC5336Mmg.A06(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, u9o, t0c, null, upZ, num, true), interfaceC6707NSb, new C6554NMc(imagineCanvasParams, nrz, function0, function1, function2, 20));
    }

    public static final void A02(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineCanvasParams imagineCanvasParams, NRZ nrz, Function0 function0, Function1 function1, Function1 function2) {
        ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
        Szl szl = new Szl((Float) null, false, false);
        U9o u9o = U9o.A05;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        Integer num = 0Rv.A00;
        AbstractC4944MeE.A00(context, imagineCanvasParams, AbstractC5336Mmg.A07(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, u9o, szl, num), interfaceC6707NSb, new C6554NMc(imagineCanvasParams, nrz, function0, function1, function2, 21));
    }

    public static final void A03(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineCanvasParams imagineCanvasParams, Function0 function0) {
        LifecycleOwner lifecycleOwner;
        LifecycleOwner lifecycleOwnerA00 = 1QE.A00(context);
        if (!(lifecycleOwnerA00 instanceof LifecycleOwner) || (lifecycleOwner = lifecycleOwnerA00) == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        csz.A0t(applicationContext, "null cannot be cast to non-null type android.app.Application");
        MUC.A00((Application) applicationContext, lifecycleOwner, interfaceC6707NSb, EnumC4132MDb.IMAGINE, L8U.A00(imagineCanvasParams, context, function0, interfaceC6707NSb, 46));
    }
}
