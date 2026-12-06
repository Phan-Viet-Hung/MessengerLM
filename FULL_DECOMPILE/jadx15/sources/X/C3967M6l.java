package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M6l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3967M6l extends M8N {
    public static final String __redex_internal_original_name = "CanvasLauncherFragment";
    public C5236MkG A00;
    public Function0 A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public NTR A05;
    public final 0V3 A08 = C1618L7l.A03(this, 161);
    public final 0V3 A0C = C1618L7l.A03(this, 168);
    public final 0V3 A0D = C6556NMe.A01(this, 1);
    public final 0V3 A09 = MU0.A00(C6567NMp.A08(146));
    public final 0V3 A0B = C1618L7l.A03(this, 164);
    public final String A07 = __redex_internal_original_name;
    public final C5081Mge A06 = new C5081Mge(LifecycleOwnerKt.getLifecycleScope(this));
    public final 0V3 A0A = C1618L7l.A03(this, 162);

    public static final C3967M6l A01(Fragment fragment) {
        C3967M6l c3967M6l;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C3967M6l) || (c3967M6l = (C3967M6l) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be CanvasLauncherFragment");
        }
        return c3967M6l;
    }

    public static final void A02(C3967M6l c3967M6l, Function1 function1) {
        View view = ((Fragment) c3967M6l).mView;
        if (view != null) {
            new MZE().A00(null, view, function1);
        }
    }

    @Override // X.M8N, X.AbstractC3907M3x
    public void A0O(Function0 function0) {
        if (isAdded()) {
            super.A0O(C6570NMs.A00(function0, this, 16));
        }
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        C6024MzY c6024MzYA0J;
        int iA02 = 05s.A02(-337549212);
        super.onDestroy();
        C5236MkG c5236MkG = this.A00;
        if (c5236MkG != null) {
            c5236MkG.A03(getContext());
            this.A00 = null;
        }
        NTR ntr = this.A05;
        if (ntr != null && (c6024MzYA0J = A0J()) != null) {
            c6024MzYA0J.FVu(ntr);
        }
        05s.A08(-2029896505, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(36566490);
        super.onResume();
        0V3 r1 = this.A0C;
        ((InterfaceC6751NTv) r1.getValue()).FRg();
        r1.getValue();
        05s.A08(-1731146321, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AAK((C6232N7k) this.A09.getValue());
        }
        this.A0C.getValue();
        C3916M4g c3916M4g = C3916M4g.A00;
        AbstractC5296Mlq.A04(this, M8A.class);
        NIE.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 34);
        if (this.A00 == null) {
            C5236MkG c5236MkGA00 = C5236MkG.A00(this, 14);
            this.A00 = c5236MkGA00;
            c5236MkGA00.A02(getContext());
        }
        ((NTZ) this.A0A.getValue()).ED9();
        08T.A00(view, C5476MqV.A00);
        C6024MzY c6024MzYA0J2 = A0J();
        if (c6024MzYA0J2 != null) {
            L9A l9a = new L9A(view, 1);
            this.A05 = l9a;
            c6024MzYA0J2.AAK(l9a);
        }
    }
}
