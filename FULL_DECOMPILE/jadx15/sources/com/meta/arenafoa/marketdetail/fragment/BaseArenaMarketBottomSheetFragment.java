package com.meta.arenafoa.marketdetail.fragment;

import X.001;
import X.05s;
import X.08T;
import X.0IT;
import X.0MK;
import X.0Rv;
import X.0S4;
import X.0V3;
import X.18k;
import X.18l;
import X.18m;
import X.18v;
import X.195;
import X.19I;
import X.1Jx;
import X.1gz;
import X.4HW;
import X.4NS;
import X.4NT;
import X.551;
import X.5oF;
import X.6Hu;
import X.7Bs;
import X.8zt;
import X.97x;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.C1612L7f;
import X.C1747LDa;
import X.C2762LiA;
import X.C2764LiC;
import X.C2870Lju;
import X.C3153LoT;
import X.C5080Mgd;
import X.C5333Mmd;
import X.C6006MzG;
import X.EnumC4211MGe;
import X.Fv3;
import X.Fv5;
import X.Fv6;
import X.HqA;
import X.HqM;
import X.L7G;
import X.M2F;
import X.MCI;
import X.MHW;
import X.MZt;
import X.NIA;
import X.NIU;
import X.NIY;
import X.Vy4;
import X.XcY;
import X.Yoq;
import X.csz;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.arena.fragment.ArenaMarketBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class BaseArenaMarketBottomSheetFragment extends 551 {
    public int A00;
    public C5333Mmd A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public FbUserSession A05;
    public final 0MK A06 = 18v.A00(4);
    public final 0V3 A07;
    public static final List A09 = 7Bs.A11("com.meta.arena", "com.meta.arena.debug");
    public static final List A08 = Arrays.asList("mobilehome://app-detail/native-detail?shortName=arena_for_android", "fbmobilehome://apps/builds?app=arena_for_android", "https://www.internalfb.com/intern/mobile_builds/arena_for_android/?popular=0");

    public BaseArenaMarketBottomSheetFragment() {
        L7G l7gA03 = L7G.A03(this, 107);
        0V3 r3 = L7G.A02(0Rv.A0C, L7G.A03(this, 104), 105);
        this.A07 = HqM.A00(r3, L7G.A03(r3, 106), l7gA03, 18k.A1D(C1747LDa.class), 157);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A03(BaseArenaMarketBottomSheetFragment baseArenaMarketBottomSheetFragment, C5333Mmd c5333Mmd) throws 0S4 {
        1Jx c2870Lju;
        Window window;
        Dialog dialogA1B = baseArenaMarketBottomSheetFragment.A1B();
        if (dialogA1B != null && (window = dialogA1B.getWindow()) != null) {
            19I.A0H(((ArenaMarketBottomSheetFragment) baseArenaMarketBottomSheetFragment).A03);
            8zt.A01(window, 0, 18m.A0H().FZ9(1gz.A0H));
            0IT.A00(window, false);
        }
        if (c5333Mmd.A07 == 0Rv.A00) {
            ArenaMarketBottomSheetFragment arenaMarketBottomSheetFragment = (ArenaMarketBottomSheetFragment) baseArenaMarketBottomSheetFragment;
            FbUserSession fbUserSessionA1n = arenaMarketBottomSheetFragment.A1n();
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            0V3 r6 = arenaMarketBottomSheetFragment.A07;
            NIY niyA13 = AbstractC1600L6t.A13(r6.getValue(), 8);
            NIU niuA14 = AbstractC1600L6t.A14(r6.getValue(), 39);
            NIU niuA15 = AbstractC1600L6t.A14(r6.getValue(), 40);
            NIU niuA16 = AbstractC1600L6t.A14(arenaMarketBottomSheetFragment, 41);
            NIU niuA17 = AbstractC1600L6t.A14(arenaMarketBottomSheetFragment, 42);
            String str = arenaMarketBottomSheetFragment.A00;
            NIY niyA14 = AbstractC1600L6t.A13(r6.getValue(), 9);
            NIY niyA15 = AbstractC1600L6t.A13(r6.getValue(), 10);
            NIY niyA16 = AbstractC1600L6t.A13(r6.getValue(), 11);
            NIY niyA17 = AbstractC1600L6t.A13(r6.getValue(), 12);
            csz.A0o(migColorSchemeA0H);
            c2870Lju = new C3153LoT();
            c2870Lju.A00 = fbUserSessionA1n;
            c2870Lju.A01 = migColorSchemeA0H;
            c2870Lju.A02 = c5333Mmd;
            c2870Lju.A09 = niyA13;
            c2870Lju.A07 = niuA14;
            c2870Lju.A06 = niuA15;
            c2870Lju.A04 = niuA16;
            c2870Lju.A05 = niuA17;
            c2870Lju.A03 = str;
            c2870Lju.A0C = niyA14;
            c2870Lju.A0A = niyA15;
            c2870Lju.A08 = niyA16;
            c2870Lju.A0B = niyA17;
        } else {
            C1747LDa c1747LDaA0l = AbstractC1601L6u.A0l(baseArenaMarketBottomSheetFragment);
            String str2 = baseArenaMarketBottomSheetFragment.A1n().A02;
            User userC6v = ((5oF) 195.A02(147682)).C6v();
            String strA0v = null;
            if (userC6v != null) {
                if (Fv5.A1b(baseArenaMarketBottomSheetFragment.A1n(), userC6v.A18)) {
                    strA0v = HqA.A0v(userC6v);
                }
            }
            C1612L7f c1612L7fA03 = C1612L7f.A03(baseArenaMarketBottomSheetFragment, 42);
            csz.A0n(c1747LDaA0l);
            c2870Lju = new C2870Lju();
            c2870Lju.A00 = c1747LDaA0l;
            c2870Lju.A01 = str2;
            c2870Lju.A02 = strA0v;
            c2870Lju.A03 = c1612L7fA03;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i = baseArenaMarketBottomSheetFragment.A00;
        MigColorScheme migColorSchemeA0H2 = 18m.A0H();
        FbUserSession fbUserSessionA1n2 = baseArenaMarketBottomSheetFragment.A1n();
        csz.A0n(migColorSchemeA0H2);
        C2762LiA c2762LiA = new C2762LiA();
        c2762LiA.A02 = migColorSchemeA0H2;
        c2762LiA.A00 = i;
        c2762LiA.A01 = c2870Lju;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2764LiC c2764LiC = new C2764LiC();
        c2764LiC.A00 = fbUserSessionA1n2;
        c2764LiC.A02 = migColorSchemeA0H2;
        c2764LiC.A01 = c2762LiA;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        XcY.A00(baseArenaMarketBottomSheetFragment).A07(L7G.A03(c2764LiC, 103));
    }

    public Dialog A1N(Bundle bundle) {
        int height;
        6Hu m2f = new M2F(getContext(), this, A1M());
        97x.A00(m2f);
        Window window = m2f.getWindow();
        if (window == null) {
            throw 001.A0P();
        }
        window.setGravity(87);
        if (A1k()) {
            height = -1;
        } else {
            for (Fragment fragment = ((Fragment) this).mParentFragment; fragment != null; fragment = fragment.mParentFragment) {
                if (fragment.mParentFragment == null) {
                    View view = fragment.mView;
                    if (view != null) {
                        height = view.getHeight();
                        if (4HW.A00(height) <= 0) {
                            break;
                        }
                    }
                }
            }
            height = -1;
        }
        window.setLayout(-1, height);
        return m2f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final FbUserSession A1n() throws 0S4 {
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession != null) {
            return fbUserSession;
        }
        18k.A1I();
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onConfigurationChanged(Configuration configuration) throws 0S4 {
        csz.A0n(configuration);
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        View view = ((Fragment) this).mView;
        if (view != null) {
            view.requestApplyInsets();
        }
        C5333Mmd c5333Mmd = this.A01;
        if (c5333Mmd != null) {
            A03(this, c5333Mmd);
        }
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-1782458956);
        super.onCreate(bundle);
        this.A05 = 18m.A0E().A0J(requireArguments());
        05s.A08(-2070685701, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(-1980269505);
        0V3 r5 = this.A07;
        C1747LDa c1747LDa = (C1747LDa) r5.getValue();
        c1747LDa.A0Q = false;
        if (c1747LDa.A0T) {
            c1747LDa.A0C = 18l.A0f();
            boolean zA1W = 001.A1W(C1747LDa.A02(C1747LDa.A03(c1747LDa)), MHW.ARENA_MARKET_DETAIL);
            c1747LDa.A0R = zA1W;
            c1747LDa.A0X = zA1W;
            c1747LDa.A05 = c1747LDa.A0R ? new MZt(C1747LDa.A02(C1747LDa.A03(c1747LDa)), c1747LDa, c1747LDa.A0C) : null;
            c1747LDa.A02 = new C5080Mgd(L7G.A03(c1747LDa, 95));
            c1747LDa.A0T = false;
        }
        C1747LDa.A0F(c1747LDa, C1747LDa.A03(c1747LDa));
        A03(this, (C5333Mmd) ((C1747LDa) r5.getValue()).A0P.getValue());
        FrameLayout frameLayoutA0A = Fv6.A0A(this);
        18l.A11(frameLayoutA0A, -1);
        AbstractC1601L6u.A1K(frameLayoutA0A, XcY.A00(this).A06(), -1);
        05s.A08(-1875520360, iA02);
        return frameLayoutA0A;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-831577801);
        C1747LDa c1747LDaA0l = AbstractC1601L6u.A0l(this);
        C1747LDa.A0D(c1747LDaA0l);
        c1747LDaA0l.A0N(MCI.DISMISSED);
        c1747LDaA0l.A02.A01(false);
        MZt mZt = c1747LDaA0l.A05;
        if (mZt != null) {
            mZt.A00(C1747LDa.A03(c1747LDaA0l), new CancellationException());
        }
        c1747LDaA0l.A0S = false;
        c1747LDaA0l.A0T = true;
        this.A01 = null;
        super.onDestroyView();
        05s.A08(609256126, iA02);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        C5333Mmd c5333MmdA0b;
        MHW mhwA02;
        EnumC4211MGe enumC4211MGe;
        Integer num;
        String str;
        4NT r8;
        csz.A0n(dialogInterface);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ((Fragment) this).mViewLifecycleOwnerLiveData.getValue();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED)) {
            C1747LDa c1747LDaA0l = AbstractC1601L6u.A0l(this);
            if (!c1747LDaA0l.A0Q) {
                Yoq yoq = c1747LDaA0l.A0O;
                Integer num2 = AbstractC1600L6t.A0b(yoq).A07;
                Integer num3 = 0Rv.A00;
                if (num2 == num3) {
                    enumC4211MGe = EnumC4211MGe.A09;
                    num = 0Rv.A0N;
                    r8 = 4NS.A0N();
                    c5333MmdA0b = C1747LDa.A03(c1747LDaA0l);
                    mhwA02 = C1747LDa.A02(c5333MmdA0b);
                    str = c1747LDaA0l.A0C;
                } else {
                    c5333MmdA0b = AbstractC1600L6t.A0b(yoq);
                    if (c5333MmdA0b.A07 != num3) {
                        mhwA02 = C1747LDa.A02(c5333MmdA0b);
                        enumC4211MGe = mhwA02 == MHW.ARENA_RECEIPT ? EnumC4211MGe.A0B : EnumC4211MGe.A0A;
                        num = 0Rv.A0N;
                        str = c1747LDaA0l.A0D;
                        if (str != null) {
                            r8 = 4NS.A0N();
                        }
                    }
                    c1747LDaA0l.A0N(MCI.DISMISSED);
                    C1747LDa.A0H(c1747LDaA0l, 0Rv.A0C);
                }
                C1747LDa.A07(mhwA02, enumC4211MGe, c1747LDaA0l, c5333MmdA0b, num, str, c5333MmdA0b.A0B, r8);
                c1747LDaA0l.A0N(MCI.DISMISSED);
                C1747LDa.A0H(c1747LDaA0l, 0Rv.A0C);
            }
        }
        super/*X.09m*/.onDismiss(dialogInterface);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onResume() throws 0S4 {
        int iA02 = 05s.A02(317018855);
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (this.A04) {
            this.A03 = false;
        }
        C5333Mmd c5333Mmd = this.A01;
        if (c5333Mmd != null) {
            A03(this, c5333Mmd);
            if (this.A04 && c5333Mmd.A08 == null && (c5333Mmd.A02 instanceof C6006MzG)) {
                AbstractC1601L6u.A0l(this).A0L();
            }
        }
        this.A04 = false;
        05s.A08(-10592788, iA02);
    }

    public void onStart() {
        Window window;
        int iA02 = 05s.A02(1020741828);
        super/*X.09m*/.onStart();
        Dialog dialogA1B = A1B();
        if (dialogA1B != null && (window = dialogA1B.getWindow()) != null) {
            window.setBackgroundDrawable(Fv3.A08(0));
            window.setSoftInputMode(16);
            0IT.A00(window, false);
        }
        05s.A08(-1419807079, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        08T.A00(view, new Vy4(view, this, 4));
        view.requestApplyInsets();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        NIA.A02(viewLifecycleOwner, this, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 17);
    }
}
