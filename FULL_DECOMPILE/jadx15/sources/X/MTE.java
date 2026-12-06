package X;

import android.content.Context;
import android.transition.Fade;
import android.transition.Transition;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTE {
    public static final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, FeedbackBadResultParams feedbackBadResultParams, Function0 function0) {
        ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
        T0C t0c = T0C.A00;
        MEJ mej = feedbackBadResultParams.A03 ? MEJ.ForceDarkMode : MEJ.Default;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A03;
        Transition transition = UpZ.A05;
        UpZ upZ = new UpZ(new Fade(), new Fade(), transition, transition);
        AbstractC4944MeE.A00(context, feedbackBadResultParams, AbstractC5336Mmg.A04(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, T1o.A0e, t0c, mej, upZ, null, true), interfaceC6707NSb, C6570NMs.A00(feedbackBadResultParams, function0, 76));
    }
}
