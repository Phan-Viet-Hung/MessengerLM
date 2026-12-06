package X;

import android.content.Context;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N31 implements InterfaceC6712NSg {
    public Context A00;
    public InterfaceC6707NSb A01;
    public C4006M8d A02;
    public ImagineCreateParams A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;

    @Override // X.InterfaceC6712NSg
    public void E8U() {
        Context context = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        Szl szl = new Szl((Float) null, false, false);
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        T0l t0l = T0l.A04;
        ImagineCreateParams imagineCreateParams = this.A03;
        csz.A0q(imagineCreateParams, 0);
        MEJ mej = imagineCreateParams.A0S ? MEJ.ForceDarkMode : MEJ.Default;
        Integer num = 0Rv.A00;
        AbstractC4944MeE.A00(context, imagineCreateParams, AbstractC5336Mmg.A03(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, T1o.A0e, szl, mej, null, null, num, true, false), interfaceC6707NSb, C6556NMe.A02(this, 18));
    }
}
