package com.facebook.messaging.msys.thread.arena.fragment;

import X.05s;
import X.081;
import X.19I;
import X.19h;
import X.1DJ;
import X.4uo;
import X.C5795Mvf;
import X.HIm;
import X.MZ4;
import X.PRV;
import X.XcY;
import X.csz;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketBottomSheetFragment extends BaseArenaMarketBottomSheetFragment {
    public static final MZ4 A04 = new MZ4();
    public String A00;
    public final 19I A02 = 19h.A00(100006);
    public final 19I A03 = 19h.A00(131089);
    public final 19I A01 = 19h.A00(98973);

    @Override // com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(658120131);
        super.onCreate(bundle);
        A1F(2, A1k() ? 2132870232 : 2132870233);
        05s.A08(1776327659, iA02);
    }

    @Override // com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getLifecycle().addObserver(new PRV(new C5795Mvf(viewLifecycleOwner, XcY.A00(this).A06(), this), 1DJ.A01(A1n(), 114725), 0));
        ThreadKey threadKey = (ThreadKey) 081.A01(requireArguments(), ThreadKey.class, "ArenaMarketBottomSheetFragment.arg_thread_key");
        if (threadKey != null) {
            ((4uo) 19I.A0F(this.A01)).A02(A1n(), CallerContext.A0A("ArenaMarketBottomSheetFragment"), threadKey).A03(new HIm(view, this, 3));
        }
    }
}
