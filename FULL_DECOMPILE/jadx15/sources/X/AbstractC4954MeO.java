package X;

import android.content.Context;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.shared.consentnux.data.MetaAIConsentRepositoryImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4954MeO {
    public static final C4378MNf A00(Context context) {
        String string = context.getString(2132029882);
        MCR mcr = MCR.RingRegular;
        M7M m7m = new M7M();
        m7m.A00 = mcr;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4378MNf c4378MNf = new C4378MNf();
        c4378MNf.A01 = string;
        c4378MNf.A00 = m7m;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4378MNf;
    }

    public static final void A01(Context context, M99 m99, Function0 function0, Function1 function1) {
        N5A n5a = new N5A(function0, function1, 6);
        InterfaceC6707NSb interfaceC6707NSb = m99.A01;
        Fv3.A1D(context);
        csz.A0q(interfaceC6707NSb, 0);
        if (new MetaAIConsentRepositoryImpl(interfaceC6707NSb).BLZ() != 0Rv.A01) {
            18l.A1V(true, function1);
            return;
        }
        VNK vnk = new VNK(1.0f, false);
        U9o u9o = U9o.A05;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        NR6 nr6 = m99.A00;
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        AbstractC4958MeS.A00(context, null, null, AbstractC5336Mmg.A05(null, CdsBottomSheetDimmingBehaviour.Default.A00, u9p, bottomSheetMargins, T0l.A03, t1n, u9o, vnk, nr6), null, n5a, m99, 18j.A00(1183), true);
    }
}
