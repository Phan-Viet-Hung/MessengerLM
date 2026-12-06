package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDM extends ViewModel {
    public Application A00;
    public 7HZ A01;
    public InterfaceC6707NSb A02;
    public InterfaceC6738NTg A03;
    public MCO A04;
    public Boolean A05;
    public WeakReference A06;
    public Yoq A07;
    public Fuk A08;
    public Fuk A09;
    public Fuk A0A;
    public boolean A0B;

    public static final void A00(LDM ldm) {
        Yoq yoq = ldm.A07;
        ldm.A04 = (MCO) yoq.getValue();
        Dhh.A1I(yoq, MCO.COMPLETED);
    }

    public static final void A01(LDM ldm) {
        csz.A0n(ldm.A02);
        195.A02(81950);
        if (!18k.A1Y(1B2.A09(), 2342161716527052628L) && !18k.A1Y(1B2.A06(), 2378183710318140229L)) {
            A00(ldm);
            return;
        }
        3Bf.A00((Object) null, MCO.VOICE_SELECTOR_STARTED, ldm.A07);
        1G9.A07(new NHT(ldm, null, 7), ViewModelKt.getViewModelScope(ldm));
    }
}
