package X;

import android.content.Intent;
import com.facebook.messaging.aibot.aiplugins.search.activity.AISearchSourceBottomSheetActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA5 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotEmbodimentFragment$onViewCreated$1$1$2$1$1";
    public final /* synthetic */ LFO A00;
    public final /* synthetic */ NQT A01;

    public NA5(LFO lfo, NQT nqt) {
        this.A00 = lfo;
        this.A01 = nqt;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // java.lang.Runnable
    public final void run() throws 0Up {
        LFO lfo = this.A00;
        NQT nqt = this.A01;
        if (nqt instanceof C2531LeF) {
            5z9 r4 = ((C2531LeF) nqt).A00;
            5w3 r3 = ((4yC) 19I.A0F(lfo.A0C)).A00(lfo.getActivity());
            if (r3.DoI("android.permission.RECORD_AUDIO")) {
                Dhg.A1J(r4, 001.A0M());
                return;
            } else {
                r3.AZT(new a5T(r4, 1), "android.permission.RECORD_AUDIO");
                return;
            }
        }
        if (!(nqt instanceof C2532LeG)) {
            throw 18k.A1A();
        }
        NRB nrb = ((C2532LeG) nqt).A00;
        if (!(nrb instanceof N1H)) {
            if (nrb instanceof N1I) {
                Set.A00(lfo.requireContext());
            }
        } else {
            Intent data = new Intent(lfo.requireContext(), (Class<?>) AISearchSourceBottomSheetActivity.class).setData(09E.A04(((N1H) nrb).A00));
            csz.A0a(data);
            18l.A0Q().A0A(lfo.requireContext(), data);
        }
    }
}
