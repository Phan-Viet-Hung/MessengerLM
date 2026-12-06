package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M6n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3969M6n extends M8N {
    public static final String __redex_internal_original_name = "UnifiedIntentLauncherFragment";
    public C5236MkG A00;
    public Function0 A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public NTR A06;
    public final String A08 = __redex_internal_original_name;
    public final 0V3 A09 = C6558NMg.A01(this, 147);
    public final 0V3 A0I = C6558NMg.A01(this, 158);
    public final 0V3 A0J = C6558NMg.A01(this, 160);
    public final 0V3 A0H = C6558NMg.A01(this, 156);
    public final C5081Mge A07 = new C5081Mge(LifecycleOwnerKt.getLifecycleScope(this));
    public final 0V3 A0C = C6558NMg.A01(this, 150);
    public final 0V3 A0D = C6558NMg.A01(this, 151);
    public final 0V3 A0A = C6558NMg.A01(this, 148);
    public final 0V3 A0E = C6558NMg.A01(this, 152);
    public final 0V3 A0F = C6558NMg.A01(this, 153);
    public final 0V3 A0B = C6558NMg.A01(this, 149);
    public int A05 = -1;
    public final 0V3 A0G = MU0.A00(C6564NMm.A05(69));

    public static final C3969M6n A01(Fragment fragment) {
        C3969M6n c3969M6n;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C3969M6n) || (c3969M6n = (C3969M6n) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be UnifiedIntentLauncherFragment");
        }
        return c3969M6n;
    }

    public static final String A02(C3969M6n c3969M6n, String str) {
        String strA1C;
        try {
            ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) c3969M6n.A0D.getValue();
            Bitmap bitmapA00 = imagineEditCanvasRepository.A02.A00(str);
            strA1C = bitmapA00 != null ? AbstractC5322MmR.A06(imagineEditCanvasRepository.A00, bitmapA00, str) : null;
        } catch (Throwable th) {
            strA1C = 4HW.A1C(th);
        }
        return strA1C instanceof 04K ? null : strA1C;
    }

    public static final void A03(Activity activity, int i) {
        try {
            activity.setRequestedOrientation(i);
        } catch (IllegalStateException e) {
            if (!18j.A00(1360).equals(e.getMessage())) {
                throw e;
            }
            0sS.A0O(__redex_internal_original_name, e, "Skipped setRequestedOrientation on translucent activity");
        }
    }

    public static final void A04(C3969M6n c3969M6n, Function1 function1) {
        View view = ((Fragment) c3969M6n).mView;
        if (view != null) {
            new MZE().A00(null, view, function1);
        }
    }

    public final void A0Q() {
        C5318MmN c5318MmN = (C5318MmN) this.A0B.getValue();
        InterfaceC6738NTg interfaceC6738NTg = c5318MmN.A04;
        ImagineEditCanvasParams imagineEditCanvasParams = c5318MmN.A03;
        interfaceC6738NTg.EBV(EnumC4237MHm.EDIT, AbstractC5295Mlp.A00(imagineEditCanvasParams.A03), imagineEditCanvasParams.A0E);
        A0O(null);
    }

    public final void A0R() {
        InputMethodManager inputMethodManagerA05 = HqF.A05(this);
        View view = ((Fragment) this).mView;
        inputMethodManagerA05.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(193349423);
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.A05 = activity.getRequestedOrientation();
            A03(activity, 1);
        }
        05s.A08(1567104325, iA02);
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(716466579);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            A03(activity, this.A05);
        }
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.FVu((C6232N7k) this.A0G.getValue());
            NTR ntr = this.A06;
            if (ntr != null) {
                c6024MzYA0J.FVu(ntr);
            }
        }
        C5236MkG c5236MkG = this.A00;
        if (c5236MkG != null) {
            c5236MkG.A03(getContext());
            this.A00 = null;
        }
        Function0 function0 = this.A02;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDestroy();
        05s.A08(1225210060, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) throws 0Up {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A0I.getValue();
        AbstractC5296Mlq.A04(this, M8M.class);
        NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 20);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AAK((C6232N7k) this.A0G.getValue());
        }
        if (this.A00 == null) {
            C5236MkG c5236MkGA00 = C5236MkG.A00(this, 28);
            this.A00 = c5236MkGA00;
            c5236MkGA00.A02(getContext());
        }
        0V3 r4 = this.A0B;
        C5318MmN c5318MmN = (C5318MmN) r4.getValue();
        InterfaceC6738NTg interfaceC6738NTg = c5318MmN.A04;
        ImagineEditCanvasParams imagineEditCanvasParams = c5318MmN.A03;
        EnumC4245MHu enumC4245MHuA00 = AbstractC5295Mlp.A00(imagineEditCanvasParams.A03);
        String str = imagineEditCanvasParams.A0E;
        EnumC4237MHm enumC4237MHm = EnumC4237MHm.EDIT;
        interfaceC6738NTg.EDA(enumC4237MHm, enumC4245MHuA00, str);
        C5318MmN c5318MmN2 = (C5318MmN) r4.getValue();
        InterfaceC6738NTg interfaceC6738NTg2 = c5318MmN2.A04;
        ImagineEditCanvasParams imagineEditCanvasParams2 = c5318MmN2.A03;
        interfaceC6738NTg2.EDB(enumC4237MHm, AbstractC5295Mlp.A00(imagineEditCanvasParams2.A03), imagineEditCanvasParams2.A0E);
        if (AbstractC5295Mlp.A00(c5318MmN2.A03.A03) == EnumC4245MHu.A14) {
            C5318MmN.A04(c5318MmN2, "unknown_imagine_source");
        }
        08T.A00(view, C5477MqW.A00);
        C6024MzY c6024MzYA0J2 = A0J();
        if (c6024MzYA0J2 != null) {
            L9A l9a = new L9A(view, 6);
            this.A06 = l9a;
            c6024MzYA0J2.AAK(l9a);
        }
    }
}
