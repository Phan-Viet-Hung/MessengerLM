package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.dsp.core.ColorData;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4527MTe {
    public static final void A00(Context context, MessengerScheduleMessageSender messengerScheduleMessageSender, InterfaceC6707NSb interfaceC6707NSb, C5305Mm2 c5305Mm2, C4431MPg c4431MPg, String str, String str2, fum fumVar, boolean z) {
        Context context2 = context instanceof FragmentActivity ? context : null;
        N0Q n0q = new N0Q();
        n0q.A01 = interfaceC6707NSb;
        n0q.A03 = c4431MPg;
        n0q.A05 = str;
        n0q.A00 = messengerScheduleMessageSender;
        n0q.A06 = fumVar;
        n0q.A02 = c5305Mm2;
        n0q.A07 = z;
        n0q.A04 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        M7Q m7q = new M7Q();
        m7q.A00 = 18k.A10(context2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        VNK vnk = new VNK(1.0f, false);
        ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
        U9o u9o = T1o.A0e;
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        T0l t0l = T0l.A03;
        AbstractC4944MeE.A00(context, n0q, AbstractC5336Mmg.A08(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, u9p, t1n, u9o, vnk), interfaceC6707NSb, C6571NMt.A02(interfaceC6707NSb, m7q, n0q, 131));
    }
}
