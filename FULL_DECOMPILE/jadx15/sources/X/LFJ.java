package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.LithoView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFJ extends 38y {
    public static final String __redex_internal_original_name = "ScenesRPGInfoFragment";
    public LithoView A00;
    public final 19I A01;
    public final 19I A02;
    public final 19I A03;
    public final 0V3 A04;
    public final 0V3 A05;
    public final 0V3 A06;
    public final 0V3 A07;

    public LFJ() {
        Integer num = 0Rv.A0C;
        0V3 r1 = C1629L7w.A02(num, this, 8);
        this.A05 = r1;
        this.A03 = 19h.A00(32859);
        this.A01 = Fv4.A0J();
        this.A02 = AbstractC1604L6x.A0D(r1, 246402);
        this.A04 = C1629L7w.A02(num, this, 5);
        this.A06 = C1629L7w.A02(num, this, 9);
        this.A07 = 0Uz.A00(num, new Hib(this, 37));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(2045527884);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A00 = lithoViewA0K;
        05s.A08(-1230977276, iA02);
        return lithoViewA0K;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1056365349);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A00 = null;
        05s.A08(-955080094, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            08T.A00(lithoView, C5475MqU.A00);
            NIB.A03(lithoView, this, LifecycleOwnerKt.getLifecycleScope(this), 21);
        }
    }
}
