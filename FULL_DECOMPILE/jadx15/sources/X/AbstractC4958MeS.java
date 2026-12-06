package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;

/* JADX INFO: renamed from: X.MeS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4958MeS {
    public static final void A00(Context context, FragmentActivity fragmentActivity, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, NSY nsy, UpZ upZ, NT7 nt7, AbstractC6053N0b abstractC6053N0b, String str, boolean z) {
        NSY nsyA00 = nsy;
        String strA00 = 3dy.A00(str);
        InterfaceC6707NSb interfaceC6707NSbA02 = abstractC6053N0b.A02();
        if (nsy == null) {
            VNK vnk = z ? new VNK(1.0f, false) : T0C.A00;
            int i = abstractC6053N0b.A00;
            Integer num = abstractC6053N0b.A01;
            ColorData colorDataA00 = MUT.A00(context, MGY.A1t);
            Integer numValueOf = Integer.valueOf(i);
            MEJ mej = MEJ.Default;
            U9o u9o = T1o.A0e;
            U9p u9p = T1o.A0b;
            T1n t1n = T1o.A0d;
            nsyA00 = AbstractC4534MTl.A00(null, colorDataA00, null, CdsBottomSheetDimmingBehaviour.Default.A00, cdsBottomSheetTopSpan, u9p, null, T0l.A03, t1n, u9o, (Vkp) vnk, null, mej, null, upZ, null, null, null, null, numValueOf, num, true, true, false, false, false, false);
        }
        AbstractC4944MeE.A00(context, 1Y8.A08(abstractC6053N0b, strA00, C6612NOj.A03(nt7, 89)), nsyA00, interfaceC6707NSbA02, new NMQ(context, fragmentActivity, nt7, abstractC6053N0b, str, 8));
    }

    public static final void A01(Context context, FragmentActivity fragmentActivity, NT7 nt7, AbstractC6053N0b abstractC6053N0b, String str, boolean z) {
        A00(context, fragmentActivity, null, null, null, nt7, abstractC6053N0b, str, z);
    }
}
