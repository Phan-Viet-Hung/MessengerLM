package com.facebook.messaging.quicksnap.consumption.archive.reactiondetail;

import X.001;
import X.02y;
import X.04K;
import X.05s;
import X.08j;
import X.09m;
import X.0DO;
import X.0OO;
import X.0OP;
import X.0R4;
import X.0Rv;
import X.0V3;
import X.0YG;
import X.18k;
import X.18l;
import X.18m;
import X.18v;
import X.195;
import X.19H;
import X.19I;
import X.1B2;
import X.1Dr;
import X.1FV;
import X.1Jx;
import X.1PS;
import X.1g4;
import X.1g5;
import X.1qo;
import X.39F;
import X.4HW;
import X.4HX;
import X.5TW;
import X.5yS;
import X.7Bq;
import X.7Hn;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.Ahz;
import X.C1617L7k;
import X.C1623L7q;
import X.C3615Lvw;
import X.C5991Myy;
import X.C6608NOf;
import X.HnO;
import X.HqC;
import X.L7H;
import X.L88;
import X.L93;
import X.LCW;
import X.Nc0;
import X.QmA;
import X.RJs;
import X.SRY;
import X.SUn;
import X.ViewOnAttachStateChangeListenerC5436Mpr;
import X.csz;
import X.hVi;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.BaseMigColorScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsgrQuicksnapReactionDetailBottomSheetFragment extends MigBottomSheetDialogFragment {
    public Function0 A00;
    public L93 A01;
    public HnO A02;
    public boolean A03;
    public final 19I A04 = 19H.A00(163979);
    public final List A05;
    public final 0V3 A06;
    public final 0V3 A07;
    public final 0V3 A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final C5991Myy A0C;
    public final boolean A0D;

    /* JADX WARN: Code duplicated, block: B:20:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e5  */
    public MsgrQuicksnapReactionDetailBottomSheetFragment() {
        boolean z;
        boolean z2;
        boolean zA1Y;
        19H.A02(164811);
        boolean zA1Y2 = 18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) this).fbUserSession), 72341439851995850L);
        this.A0A = zA1Y2;
        19H.A02(164811);
        this.A09 = 18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) this).fbUserSession), 72341439848587953L);
        this.A07 = C1617L7k.A03(this, 15);
        this.A0C = new C5991Myy(this);
        this.A06 = C1617L7k.A03(this, 14);
        this.A05 = 001.A0z();
        this.A08 = C1617L7k.A03(this, 16);
        if (zA1Y2) {
            195.A02(164811);
            boolean zA1Y3 = 18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) this).fbUserSession), 72341439853896402L);
            5yS r2 = 1B2.A06();
            if (zA1Y3) {
                1Dr r4 = 1Dr.A0A;
                if (!18k.A1W(r4, r2, 72341439855141596L)) {
                    zA1Y = 18k.A1W(r4, 1B2.A06(), 72341439855207133L);
                    if (zA1Y) {
                        z = false;
                    }
                }
            } else if (!18k.A1Y(r2, 72341439855141596L)) {
                zA1Y = 18k.A1Y(1B2.A06(), 72341439855207133L);
                if (zA1Y) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        this.A0B = z;
        if (18m.A1a(this.A07) && z) {
            19H.A02(164811);
            5yS r3 = 18l.A0M(((BaseMigBottomSheetDialogFragment) this).fbUserSession);
            1Dr r5 = 1Dr.A0A;
            z2 = 18k.A1W(r5, r3, 72341439855141596L) && 18k.A1W(r5, 18l.A0M(((BaseMigBottomSheetDialogFragment) this).fbUserSession), 72341439855076059L);
        }
        this.A0D = z2;
    }

    public static final 7Hn A03(Bundle bundle) {
        String string;
        7Hn r1;
        if (bundle != null && (string = bundle.getString("entrypoint")) != null) {
            try {
                r1 = 7Hn.valueOf(string);
            } catch (Throwable th) {
                r1 = 4HW.A1C(th);
            }
            if (r1 instanceof 04K) {
                r1 = null;
            }
            7Hn r2 = r1;
            if (r2 != null) {
                return r2;
            }
        }
        return 7Hn.A06;
    }

    public static final QmA A05(MsgrQuicksnapReactionDetailBottomSheetFragment msgrQuicksnapReactionDetailBottomSheetFragment) {
        String string;
        Bundle bundle = ((Fragment) msgrQuicksnapReactionDetailBottomSheetFragment).mArguments;
        Long lA0A = (bundle == null || (string = bundle.getString("quicksnap_id")) == null) ? null : 39F.A0A(string);
        Bundle bundle2 = ((Fragment) msgrQuicksnapReactionDetailBottomSheetFragment).mArguments;
        return new QmA((7Hn) null, lA0A, bundle2 != null ? bundle2.getString(Nc0.A00(42)) : null);
    }

    private final void A06(Window window) {
        List list = this.A05;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (18k.A1B(it).first == window) {
                    return;
                }
            }
        }
        list.add(4HX.A0v(window, window.getAttributes().softInputMode));
        window.setSoftInputMode(48);
    }

    private final void A07(0YG r5) {
        Dialog dialogA1B;
        Window window;
        for (09m r2 : HqC.A1B(r5)) {
            if (r2.isAdded()) {
                if ((r2 instanceof 09m) && (dialogA1B = r2.A1B()) != null && dialogA1B.isShowing() && (window = dialogA1B.getWindow()) != null) {
                    A06(window);
                }
                A07(18l.A0E(r2));
            }
        }
    }

    public static final void A08(0YG r6, 7Hn r7, MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction, String str, String str2, String str3) {
        csz.A0f(str);
        csz.A0g(str2);
        if (r6.A0a("MsgrQuicksnapReactionDetailBottomSheetFragment") != null || r6.A0B) {
            return;
        }
        MsgrQuicksnapReactionDetailBottomSheetFragment msgrQuicksnapReactionDetailBottomSheetFragment = new MsgrQuicksnapReactionDetailBottomSheetFragment();
        Bundle bundleA06 = 001.A06();
        bundleA06.putString("reactor_id", msgrQuicksnapArchiveReaction.A00);
        bundleA06.putString("reactor_name", msgrQuicksnapArchiveReaction.A01);
        bundleA06.putStringArrayList(7Bq.A00(266), 001.A11(msgrQuicksnapArchiveReaction.A03));
        bundleA06.putString("profile_picture_uri", msgrQuicksnapArchiveReaction.A02);
        bundleA06.putString("quicksnap_id", str);
        bundleA06.putString("preview_uri", str2);
        bundleA06.putString("entrypoint", r7.name());
        bundleA06.putString(Nc0.A00(42), str3);
        msgrQuicksnapReactionDetailBottomSheetFragment.setArguments(bundleA06);
        08j r0 = new 08j(r6);
        r0.A0Q(msgrQuicksnapReactionDetailBottomSheetFragment, "MsgrQuicksnapReactionDetailBottomSheetFragment");
        r0.A07();
    }

    public static final void A09(MsgrQuicksnapReactionDetailBottomSheetFragment msgrQuicksnapReactionDetailBottomSheetFragment, boolean z) {
        if (msgrQuicksnapReactionDetailBottomSheetFragment.A03 != z) {
            msgrQuicksnapReactionDetailBottomSheetFragment.A03 = z;
            msgrQuicksnapReactionDetailBottomSheetFragment.A24().A12(msgrQuicksnapReactionDetailBottomSheetFragment.A23(msgrQuicksnapReactionDetailBottomSheetFragment.A24().A0B));
        }
    }

    public boolean A20() {
        return this.A0A;
    }

    public 1Jx A23(1PS r39) {
        hVi hvi;
        csz.A0q(r39, 0);
        Bundle bundle = ((Fragment) this).mArguments;
        MigColorScheme migColorSchemeA1r = A1r();
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        5TW r4 = (5TW) 195.A02(147515);
        boolean zA1a = 18m.A1a(this.A08);
        boolean z = this.A0A;
        boolean z2 = this.A09;
        boolean zA1a2 = 18m.A1a(this.A07);
        boolean z3 = this.A03 && 18m.A1a(this.A06);
        boolean z4 = true;
        if (z) {
            18v r17 = 18v.A00(164811);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            1g5 r0 = 1g4.A00;
            Rect rectA00 = 1g5.A00().AZ5(fragmentActivityRequireActivity).A00();
            0OP r1 = 0OO.A00(fragmentActivityRequireActivity.getWindow().getDecorView());
            0DO r2 = r1 != null ? r1.A00.A0F(519) : null;
            int iHeight = (rectA00.height() - (r2 != null ? r2.A03 : 0)) - (r2 != null ? r2.A00 : 0);
            boolean z5 = this.A0B;
            if (z5) {
                1qo r22 = (1qo) r17.get();
                FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
                Resources resourcesA0A = 18l.A0A(fragmentActivityRequireActivity);
                L88 l88 = new L88(iHeight, 10);
                int iWidth = rectA00.width();
                r17.get();
                hvi = RJs.A00(fragmentActivityRequireActivity, resourcesA0A, fbUserSession2, r22, l88, iWidth, 18k.A1W(1Dr.A0A, 18k.A0X(((BaseMigBottomSheetDialogFragment) this).fbUserSession, 0), 72341439859729144L));
            } else {
                r17.get();
                Integer num = 18k.A1W(1Dr.A0A, 18k.A0X(((BaseMigBottomSheetDialogFragment) this).fbUserSession, 0), 72341439853896402L) ? 0Rv.A01 : 0Rv.A00;
                RectF rectF = hVi.A1B;
                hvi = new hVi(18l.A0A(fragmentActivityRequireActivity), num, 0Rv.A00, iHeight, rectA00.width(), true, false, false, false, false, false, true, false, false, false, false);
            }
            if (!z5) {
            }
            boolean z6 = this.A0D;
            boolean z7 = this.A03;
            SUn sUn = new SUn(this, 22);
            SUn sUn2 = new SUn(this, 23);
            18m.A1C(migColorSchemeA1r, fbUserSession, r4);
            C3615Lvw c3615Lvw = new C3615Lvw();
            c3615Lvw.A00 = bundle;
            c3615Lvw.A03 = migColorSchemeA1r;
            c3615Lvw.A01 = fbUserSession;
            c3615Lvw.A04 = r4;
            c3615Lvw.A0A = zA1a;
            c3615Lvw.A0B = z;
            c3615Lvw.A07 = z2;
            c3615Lvw.A09 = zA1a2;
            c3615Lvw.A08 = z3;
            c3615Lvw.A02 = hvi;
            c3615Lvw.A0C = z4;
            c3615Lvw.A0E = z6;
            c3615Lvw.A0D = z7;
            c3615Lvw.A05 = sUn;
            c3615Lvw.A06 = sUn2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3615Lvw;
        }
        hvi = null;
        z4 = false;
        boolean z8 = this.A0D;
        boolean z9 = this.A03;
        SUn sUn3 = new SUn(this, 22);
        SUn sUn4 = new SUn(this, 23);
        18m.A1C(migColorSchemeA1r, fbUserSession, r4);
        C3615Lvw c3615Lvw2 = new C3615Lvw();
        c3615Lvw2.A00 = bundle;
        c3615Lvw2.A03 = migColorSchemeA1r;
        c3615Lvw2.A01 = fbUserSession;
        c3615Lvw2.A04 = r4;
        c3615Lvw2.A0A = zA1a;
        c3615Lvw2.A0B = z;
        c3615Lvw2.A07 = z2;
        c3615Lvw2.A09 = zA1a2;
        c3615Lvw2.A08 = z3;
        c3615Lvw2.A02 = hvi;
        c3615Lvw2.A0C = z4;
        c3615Lvw2.A0E = z8;
        c3615Lvw2.A0D = z9;
        c3615Lvw2.A05 = sUn3;
        c3615Lvw2.A06 = sUn4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3615Lvw2;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-1567054072);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        ((BaseMigBottomSheetDialogFragment) this).overrideColorScheme = (BaseMigColorScheme) 19I.A0F(this.A04);
        05s.A08(-801139180, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(278029801);
        L93 l93 = this.A01;
        if (l93 != null) {
            C5991Myy c5991Myy = this.A0C;
            csz.A0n(c5991Myy);
            l93.A00.remove(c5991Myy);
        }
        this.A01 = null;
        HnO hnO = this.A02;
        if (hnO != null) {
            hnO.destroy();
        }
        this.A02 = null;
        this.A03 = false;
        super/*X.551*/.onDestroyView();
        05s.A08(218787710, iA02);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        csz.A0n(dialogInterface);
        super/*X.09m*/.onDismiss(dialogInterface);
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
        this.A00 = null;
    }

    public void onStart() {
        Window window;
        int iA02 = 05s.A02(-1855265398);
        super/*X.09m*/.onStart();
        AbstractC1604L6x.A0r(this);
        A07(18k.A0N(requireActivity()));
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            A06(window);
        }
        05s.A08(1364042554, iA02);
    }

    public void onStop() {
        int iA02 = 05s.A02(-1530621916);
        List list = this.A05;
        csz.A0n(list);
        Iterator it = new SRY(list).iterator();
        while (it.hasNext()) {
            02y r0 = 18k.A1B(it);
            ((Window) r0.first).setSoftInputMode(AbstractC1602L6v.A0D(r0));
        }
        list.clear();
        super/*X.09m*/.onStop();
        05s.A08(-880106802, iA02);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    public void onViewCreated(View view, Bundle bundle) {
        boolean zIsVisible;
        View view2;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        if (this.A0B && Build.VERSION.SDK_INT >= 30) {
            if (view.isAttachedToWindow()) {
                Object parent = view.getParent();
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    LCW lcw = new LCW(1);
                    lcw.A00 = view2;
                    lcw.A01 = new int[2];
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    0R4.A01(view2, lcw);
                }
            } else {
                view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5436Mpr(view, 1));
            }
        }
        if (this.A0A) {
            boolean z = false;
            if (Build.VERSION.SDK_INT < 35 || requireContext().getApplicationInfo().targetSdkVersion < 35) {
                if (Build.VERSION.SDK_INT >= 30) {
                    this.A02 = new Ahz(A24(), C6608NOf.A01(132), C6608NOf.A01(133), L7H.A02(this, 25), true);
                } else {
                    C1623L7q c1623L7q = new C1623L7q(A24(), C6608NOf.A01(134), L7H.A02(this, 26));
                    this.A02 = c1623L7q;
                    zIsVisible = c1623L7q.A00;
                }
                if (zIsVisible) {
                    z = true;
                }
                A09(this, z);
            }
            L93 l93 = (L93) 1FV.A01(18l.A08(A24()), 131121);
            this.A01 = l93;
            if (l93 != null) {
                C5991Myy c5991Myy = this.A0C;
                csz.A0n(c5991Myy);
                l93.A00.add(c5991Myy);
            }
            WindowInsets rootWindowInsets = A24().getRootWindowInsets();
            if (rootWindowInsets != null) {
                zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime());
                if (zIsVisible) {
                    z = true;
                }
            }
            A09(this, z);
        }
    }
}
