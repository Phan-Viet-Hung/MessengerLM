package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MQL {
    public String A00;

    public void A00(boolean z) {
        VoiceCardFragment voiceCardFragment = ((C3915M4f) this).A00;
        LDY.A08(VoiceCardFragment.A02(voiceCardFragment), z);
        voiceCardFragment.A0C.getValue();
        View view = ((Fragment) voiceCardFragment).mView;
        if (view != null) {
            view.performHapticFeedback(1);
        }
        Function1 function1A00 = N0U.A00(voiceCardFragment);
        C4046M9r c4046M9r = new C4046M9r();
        c4046M9r.A00 = !z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5212Mjo.A00(c4046M9r, function1A00);
    }

    public void A01(boolean z) {
        VoiceCardFragment voiceCardFragment = ((C3915M4f) this).A00;
        VoiceCardFragment.A02(voiceCardFragment).A0D(z);
        voiceCardFragment.A0C.getValue();
        View view = ((Fragment) voiceCardFragment).mView;
        if (view != null) {
            view.performHapticFeedback(1);
        }
        Function1 function1A00 = N0U.A00(voiceCardFragment);
        C4048M9t c4048M9t = new C4048M9t();
        c4048M9t.A00 = !z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5212Mjo.A00(c4048M9t, function1A00);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MQL) {
            return csz.areEqual(this.A00, ((MQL) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
