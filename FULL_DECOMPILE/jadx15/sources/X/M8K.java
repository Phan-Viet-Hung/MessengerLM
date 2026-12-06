package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.LithoView;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.foa.screens.EmptyArgs;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.BitSet;
import java.util.HashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8K extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "ImagineVideoFragment";
    public M24 A00;
    public Boolean A01;
    public Boolean A02;
    public Integer A03;
    public Integer A04;
    public final 0V3 A05;
    public final 0V3 A06;

    public M8K() {
        C6558NMg c6558NMgA02 = C6558NMg.A02(this, 166);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6558NMg.A02(C6558NMg.A02(this, 163), 164));
        this.A06 = AbstractC1602L6v.A0R(r3, C6558NMg.A02(r3, 165), c6558NMgA02, 18k.A1D(ImagineVideoViewModel.class), 7);
        this.A05 = C6558NMg.A01(this, 162);
    }

    public static final void A02(M8K m8k) {
        C6024MzY c6024MzYA0J = C3965M6j.A01(m8k).A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AXj(null);
        } else {
            C3965M6j.A01(m8k);
        }
    }

    public static final void A03(M8K m8k, ImagineVideoPromptPiece imagineVideoPromptPiece) {
        FragmentActivity activity = m8k.getActivity();
        if (activity != null) {
            InterfaceC6707NSb interfaceC6707NSbA0o = AbstractC1601L6u.A0o(m8k);
            VNK vnk = new VNK(1.0f, false);
            MEJ mejA09 = m8k.A09();
            T0l t0l = T0l.A04;
            CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
            U9o u9o = T1o.A0e;
            AbstractC4944MeE.A00(activity, EmptyArgs.A00, AbstractC5336Mmg.A04(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, t0l, T1o.A0d, u9o, vnk, mejA09, null, null, true), interfaceC6707NSbA0o, C6570NMs.A00(imagineVideoPromptPiece, m8k, 120));
        }
    }

    public static final void A04(M8K m8k, String str, String str2, java.util.Map map) {
        FragmentActivity activity = m8k.getActivity();
        if (activity != null) {
            InterfaceC6707NSb interfaceC6707NSbA0o = AbstractC1601L6u.A0o(m8k);
            csz.A0o(interfaceC6707NSbA0o);
            Srv srvA00 = UNY.A00(activity, interfaceC6707NSbA0o);
            HashMap mapA12 = 001.A12();
            HashMap mapA13 = 001.A12();
            new BitSet(0);
            mapA12.put("entrypoint", str);
            mapA12.put(QJC.A00(36), str2);
            if (!map.isEmpty()) {
                mapA12.put(4HV.A00(138), map);
            }
            4HY.A0I(new Y7v(m8k, 7), QJC.A00(371), mapA12, mapA13).A00(activity, srvA00);
        }
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return (C5341Mml) ((Yoq) this.A05.getValue()).getValue();
    }

    @Override // X.AbstractC1734LCd
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LithoView lithoViewOnCreateView;
        int i;
        int iA02 = 05s.A02(174896241);
        csz.A0n(layoutInflater);
        if (C3965M6j.A01(this).A09.getValue() == null) {
            0sS.A0E(__redex_internal_original_name, "User session not available.");
            A02(this);
            lithoViewOnCreateView = AbstractC5257Mkj.A01(requireContext(), this, AbstractC1600L6t.A0P(), MEJ.ForceDarkMode);
            i = -563854164;
        } else {
            lithoViewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
            i = -277217195;
        }
        05s.A08(i, iA02);
        return lithoViewOnCreateView;
    }

    public void onDestroyView() {
        int i;
        Window window;
        Context context;
        int iA02 = 05s.A02(-1329553369);
        0Ga r1 = this.A00;
        if (r1 != null && (context = getContext()) != null) {
            context.unregisterReceiver(r1);
        }
        this.A00 = null;
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            i = 374538895;
        } else {
            Integer num = this.A04;
            if (num != null) {
                window.setStatusBarColor(num.intValue());
            }
            Integer num2 = this.A03;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
            0Wi r2 = new 0Wi(window.getDecorView(), window);
            Boolean bool = this.A02;
            if (bool != null) {
                r2.A03(bool.booleanValue());
            }
            Boolean bool2 = this.A01;
            if (bool2 != null) {
                r2.A02(bool2.booleanValue());
            }
            i = 1618323764;
        }
        05s.A08(i, iA02);
    }

    public void onResume() {
        int i;
        int iA02 = 05s.A02(-500360813);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            i = -1173804725;
        } else {
            Window window = activity.getWindow();
            if (window == null) {
                i = -1047903417;
            } else {
                6wt r5 = AbstractC1600L6t.A0r();
                boolean zA1W = 001.A1W(C3965M6j.A01(this).A0K(), MEJ.ForceDarkMode);
                int iAYS = r5.AYS(MGY.A1t, zA1W);
                if (this.A04 == null) {
                    this.A04 = Integer.valueOf(window.getStatusBarColor());
                    this.A03 = Integer.valueOf(window.getNavigationBarColor());
                    0Wd r1 = new 0Wi(window.getDecorView(), window).A00;
                    this.A02 = Boolean.valueOf(r1.A09());
                    this.A01 = Boolean.valueOf(r1.A08());
                }
                window.setStatusBarColor(iAYS);
                window.setNavigationBarColor(iAYS);
                if (zA1W) {
                    0Wi r0 = new 0Wi(window.getDecorView(), window);
                    r0.A03(false);
                    r0.A02(false);
                }
                1G9.A07(new NHp(window, this, null, iAYS, 7), LifecycleOwnerKt.getLifecycleScope(this));
                i = -824203408;
            }
        }
        05s.A08(i, iA02);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Ga, X.M24, android.content.BroadcastReceiver] */
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        if (C3965M6j.A01(this).A09.getValue() == null) {
            0sS.A0E(__redex_internal_original_name, "User session not available.");
            A02(this);
            return;
        }
        Context contextA08 = 18l.A08(view);
        IntentFilter intentFilter = new IntentFilter(0SF.A0b(contextA08.getPackageName(), ".NME_SUB_SUCCESS"));
        NIU niuA14 = AbstractC1600L6t.A14(this.A06.getValue(), 120);
        ?? m24 = new M24(new 0Jq[0]);
        m24.A00 = niuA14;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = m24;
        07q.A06((BroadcastReceiver) m24, contextA08, intentFilter, (Handler) null, (String) null, 4);
        requireActivity().CSy().A04(new LCP(this, 4), this);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        NIF nif = new NIF(this, null, 22);
        1Eu r2 = 1Eu.A00;
        NIF.A06(this, r2, Fv9.A0H(this, r2, nif, lifecycleScope), 23);
        NIF.A06(this, r2, LifecycleOwnerKt.getLifecycleScope(this), 24);
    }
}
