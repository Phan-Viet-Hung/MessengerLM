package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.litho.LithoView;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFO extends 38y {
    public static final String __redex_internal_original_name = "AiBotEmbodimentFragment";
    public long A00;
    public FrameLayout A01;
    public LithoView A02;
    public LithoView A03;
    public LithoView A04;
    public C4705MaH A05;
    public C4601MWa A06;
    public String A07;
    public final 19I A08;
    public final 19I A09;
    public final 19I A0A;
    public final 19I A0B;
    public final 19I A0C;
    public final 0V3 A0D;
    public final 0V3 A0E;
    public final 0V3 A0F;
    public final 0V3 A0G;
    public final 0V3 A0H;
    public final 0V3 A0I;
    public final 0V3 A0J;

    public LFO() {
        Integer num = 0Rv.A0C;
        this.A0G = C6557NMf.A01(num, this, 145);
        this.A08 = Fv4.A0G();
        this.A0D = 0Uz.A00(num, new Fws(this, 117));
        this.A0F = 0Uz.A00(num, new Fws(this, 118));
        this.A0I = C6557NMf.A01(num, this, 152);
        0V3 r6 = C6557NMf.A01(num, C6557NMf.A02(this, 146), 147);
        this.A0H = new ViewModelLazy(18k.A1D(LDY.class), C6557NMf.A02(r6, 148), new HqZ(r6, this, 10), new HqZ(r6, 9));
        C6557NMf c6557NMfA02 = C6557NMf.A02(this, 153);
        0V3 r4 = C6557NMf.A01(num, C6557NMf.A02(this, 149), 150);
        this.A0J = Fv6.A0B(r4, C6557NMf.A02(r4, 151), c6557NMfA02, 18k.A1D(LDK.class), 11);
        this.A0C = 19h.A00(32860);
        this.A0B = AbstractC1604L6x.A0D(this.A0G, 131297);
        this.A09 = Fv4.A0J();
        this.A0A = ANR.A0R();
        this.A0E = 0Uz.A00(num, C6566NMo.A07(106));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        int iA02 = 05s.A02(-1046464272);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132803671, viewGroup, false);
        viewInflate.setBackgroundColor(ANS.A0W(this.A09).DCs());
        this.A01 = (FrameLayout) viewInflate.requireViewById(2131429012);
        this.A02 = viewInflate.requireViewById(2131429011);
        this.A03 = viewInflate.requireViewById(2131429133);
        this.A04 = viewInflate.requireViewById(2131429803);
        FrameLayout frameLayout = this.A01;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        csz.A0t(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((5cO) layoutParams).A0k = (7Bs.A0D(requireContext()).widthPixels * 7) / 6;
        FrameLayout frameLayout2 = this.A01;
        if (frameLayout2 != null) {
            Lc4 lc4 = (Lc4) AbstractC1601L6u.A0c(this).A0F.getValue();
            if (lc4.A07) {
                this.A05 = new C4705MaH(this);
                this.A06 = new C4601MWa(this);
                frameLayout2.setVisibility(0);
                MYI myi = (MYI) this.A0E.getValue();
                Context contextRequireContext = requireContext();
                C5148Mhn c5148Mhn = lc4.A02;
                C4705MaH c4705MaH = this.A05;
                if (c4705MaH == null) {
                    throw 001.A0Q("Required value was null.");
                }
                C4601MWa c4601MWa = this.A06;
                if (c4601MWa == null) {
                    throw 001.A0Q("Required value was null.");
                }
                csz.A0q(c5148Mhn, 1);
                myi.A02.A01 = c5148Mhn;
                if (c5148Mhn.A07) {
                    LCB lcb = new LCB(contextRequireContext, null, 0);
                    LayoutInflater.from(contextRequireContext).inflate(2132804251, (ViewGroup) lcb, true);
                    StackedMediaView stackedMediaView = (StackedMediaView) lcb.requireViewById(2131429746);
                    stackedMediaView.A00();
                    lcb.A03 = stackedMediaView;
                    C1713LBf c1713LBf = new C1713LBf(contextRequireContext, null, 0);
                    c1713LBf.A02 = 18k.A13();
                    Resources resources = c1713LBf.getResources();
                    c1713LBf.A01 = (int) (8.0f * resources.getDisplayMetrics().density);
                    c1713LBf.A00 = 16.0f * resources.getDisplayMetrics().density;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lcb.A01 = c1713LBf;
                    c1713LBf.removeAllViews();
                    int iA00 = (int) (4.0f * 18m.A00(contextRequireContext));
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.setMargins(iA00, iA00, iA00, iA00);
                    lcb.addView(c1713LBf, layoutParams2);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    myi.A01 = lcb;
                    lcb.A00 = c4705MaH;
                    lcb.A02 = c5148Mhn;
                    view = lcb;
                } else {
                    LCC lcc = new LCC(contextRequireContext, null, 0);
                    LayoutInflater.from(contextRequireContext).inflate(2132804257, (ViewGroup) lcc, true);
                    StackedMediaView stackedMediaView2 = (StackedMediaView) lcc.requireViewById(2131429746);
                    stackedMediaView2.A00();
                    lcc.A0B = stackedMediaView2;
                    AlphaMaskTextureViewRenderer alphaMaskTextureViewRendererRequireViewById = lcc.requireViewById(2131429014);
                    lcc.A09 = alphaMaskTextureViewRendererRequireViewById;
                    C1612L7f c1612L7fA03 = C1612L7f.A03(lcc, 112);
                    C5281Ml8 c5281Ml8 = new C5281Ml8();
                    c5281Ml8.A01 = lcc;
                    c5281Ml8.A05 = stackedMediaView2;
                    c5281Ml8.A00 = alphaMaskTextureViewRendererRequireViewById;
                    c5281Ml8.A07 = c1612L7fA03;
                    c5281Ml8.A06 = new ConcurrentLinkedQueue();
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lcc.A08 = c5281Ml8;
                    lcc.A04 = Dhk.A0D(lcc, 2131428296);
                    TextView textViewA0D = Dhk.A0D(lcc, 2131428632);
                    lcc.A05 = textViewA0D;
                    lcc.A01 = (ImageView) lcc.requireViewById(2131428354);
                    ViewParent parent = textViewA0D.getParent();
                    csz.A0t(parent, Yor.A00(3));
                    lcc.A03 = (LinearLayout) parent;
                    lcc.A02 = (LinearLayout) lcc.requireViewById(2131430034);
                    lcc.A0C = Arrays.asList((ImageView) lcc.requireViewById(2131430028), (ImageView) lcc.requireViewById(2131430029), (ImageView) lcc.requireViewById(2131430030), (ImageView) lcc.requireViewById(2131430031), (ImageView) lcc.requireViewById(2131430032));
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    myi.A01 = lcc;
                    lcc.A06 = c4705MaH;
                    lcc.A07 = c4601MWa;
                    AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = lcc.A09;
                    alphaMaskTextureViewRenderer.A02(c5148Mhn.A04, c5148Mhn.A06);
                    alphaMaskTextureViewRenderer.A07.getValue();
                    C4732Mak c4732Mak = c5148Mhn.A00;
                    lcc.A0A = c4732Mak;
                    view = lcc;
                    if (c4732Mak.A00) {
                        if (!lcc.A0E) {
                            lcc.A0E = true;
                            CountDownTimerC1696LAm countDownTimerC1696LAm = new CountDownTimerC1696LAm(lcc);
                            lcc.A00 = countDownTimerC1696LAm;
                            countDownTimerC1696LAm.start();
                        }
                        lcc.A02.setVisibility(0);
                        LCC.A00(lcc, 0);
                        view = lcc;
                    }
                }
                AbstractC1601L6u.A1K(frameLayout2, view, -1);
            } else {
                frameLayout2.setVisibility(8);
            }
        }
        Mm9 mm9 = (Mm9) 19I.A0F(this.A0B);
        mm9.A07("voice_view_loaded");
        Mm9.A02(mm9, 0Rv.A00, 283779575);
        05s.A08(-605212302, iA02);
        return viewInflate;
    }

    public void onDestroyView() {
        Window window;
        int iA02 = 05s.A02(800395339);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(128);
        }
        MYI myi = (MYI) this.A0E.getValue();
        iT7 it7 = myi.A02;
        C5154Mht c5154Mht = it7.A02;
        if (c5154Mht != null) {
            C4751Mb3 c4751Mb3 = c5154Mht.A00;
            MCE mce = MCE.IDLE;
            iT7.A00(it7, new C5155Mhu(c4751Mb3, mce, mce, null, null, null, null, false, false));
        }
        ifp ifpVar = myi.A01;
        if (ifpVar != null) {
            ifpVar.FDp();
        }
        myi.A01 = null;
        FrameLayout frameLayout = this.A01;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.A01 = null;
        this.A05 = null;
        this.A06 = null;
        this.A02 = null;
        this.A03 = null;
        this.A04 = null;
        05s.A08(880964860, iA02);
    }

    public void onStop() {
        int iA02 = 05s.A02(191432262);
        super/*androidx.fragment.app.Fragment*/.onStop();
        LDY.A04(AbstractC1601L6u.A0c(this).A0A);
        05s.A08(-2063414678, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(128);
        }
        NIB.A03(view, this, LifecycleOwnerKt.getLifecycleScope(this), 17);
        view.post(new N8D(this));
    }
}
