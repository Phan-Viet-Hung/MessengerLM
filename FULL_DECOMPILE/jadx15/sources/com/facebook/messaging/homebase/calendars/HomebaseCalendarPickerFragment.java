package com.facebook.messaging.homebase.calendars;

import X.001;
import X.05s;
import X.0Rv;
import X.0SF;
import X.0sS;
import X.18m;
import X.1DJ;
import X.1Eu;
import X.1G9;
import X.1Gc;
import X.1Jx;
import X.1PS;
import X.5Jf;
import X.C3167Loh;
import X.C5767MvD;
import X.EnumC4063MAi;
import X.Gsf;
import X.J4g;
import X.MYT;
import X.NHX;
import X.NQY;
import X.X9E;
import X.csz;
import X.cue;
import X.cwV;
import X.eq3;
import X.faY;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.homebase.repository.HomebaseRepository;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class HomebaseCalendarPickerFragment extends MigBottomSheetDialogFragment {
    public int A00;
    public HomebaseRepository A02;
    public String A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public 5Jf A07;
    public boolean A08;
    public NQY A01 = C5767MvD.A00;
    public final MYT A09 = new MYT();

    public static final void A03(HomebaseCalendarPickerFragment homebaseCalendarPickerFragment) {
        0sS.A0F("HomebaseGCalFlow", 0SF.A1V("stage=picker_load_begin has_widget=", 001.A1T(homebaseCalendarPickerFragment.A05)));
        String str = homebaseCalendarPickerFragment.A05;
        if (str != null) {
            homebaseCalendarPickerFragment.A01 = C5767MvD.A00;
            1Gc r0 = 1G9.A03(0Rv.A01, 1Eu.A00, new NHX(homebaseCalendarPickerFragment, str, null, 4), LifecycleOwnerKt.getLifecycleScope(homebaseCalendarPickerFragment));
            homebaseCalendarPickerFragment.A07 = r0;
            r0.start();
            A05(homebaseCalendarPickerFragment);
        }
    }

    public static final void A05(HomebaseCalendarPickerFragment homebaseCalendarPickerFragment) {
        if (((Fragment) homebaseCalendarPickerFragment).mView != null) {
            homebaseCalendarPickerFragment.A24().A12(homebaseCalendarPickerFragment.A23(homebaseCalendarPickerFragment.A24().A0B));
        }
    }

    public void A1O() {
        if (this.A07 == null) {
            super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.A1O();
        }
    }

    public Gsf A1p() {
        return new J4g();
    }

    public boolean A1x() {
        if (this.A07 != null) {
            return true;
        }
        MYT myt = this.A09;
        EnumC4063MAi enumC4063MAi = myt.A00;
        EnumC4063MAi enumC4063MAi2 = EnumC4063MAi.SELECTION;
        if (enumC4063MAi == enumC4063MAi2) {
            return false;
        }
        myt.A00 = enumC4063MAi2;
        A05(this);
        return true;
    }

    public boolean A21() {
        return true;
    }

    public 1Jx A23(1PS r18) {
        csz.A0n(r18);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        MigColorScheme migColorSchemeA1r = A1r();
        NQY nqy = this.A01;
        MYT myt = this.A09;
        String str = myt.A01;
        boolean zA1T = 001.A1T(this.A07);
        EnumC4063MAi enumC4063MAi = myt.A00;
        boolean z = myt.A02;
        int i = this.A00;
        faY fay = new faY(this, 14);
        faY fay2 = new faY(this, 15);
        boolean z2 = myt.A03;
        cue cueVar = new cue(this, 80);
        cwV cwv = new cwV(this, 13);
        cwV cwv2 = new cwV(this, 14);
        cwV cwv3 = new cwV(this, 15);
        18m.A1A(fbUserSession, migColorSchemeA1r, nqy);
        C3167Loh c3167Loh = new C3167Loh();
        c3167Loh.A01 = fbUserSession;
        c3167Loh.A04 = migColorSchemeA1r;
        c3167Loh.A02 = nqy;
        c3167Loh.A05 = str;
        c3167Loh.A0D = zA1T;
        c3167Loh.A0B = cueVar;
        c3167Loh.A0A = fay2;
        c3167Loh.A03 = enumC4063MAi;
        c3167Loh.A0E = z2;
        c3167Loh.A0C = z;
        c3167Loh.A08 = cwv;
        c3167Loh.A07 = cwv2;
        c3167Loh.A09 = fay;
        c3167Loh.A06 = cwv3;
        c3167Loh.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3167Loh;
    }

    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = 05s.A02(-160680910);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        ((BaseMigBottomSheetDialogFragment) this).addNestedScrollContainer = false;
        0sS.A0F("HomebaseGCalFlow", 0SF.A1Q("stage=picker_create restored=", " account_match=", " has_callback=", 001.A1T(bundle), X9E.A00(this.A03, ((BaseMigBottomSheetDialogFragment) this).fbUserSession.A02), this.A06 != null));
        if (!X9E.A00(this.A03, ((BaseMigBottomSheetDialogFragment) this).fbUserSession.A02) || (bundle != null && this.A06 == null)) {
            A1P();
            i = 703196134;
        } else {
            this.A02 = (HomebaseRepository) 1DJ.A06(((BaseMigBottomSheetDialogFragment) this).fbUserSession, 115054);
            i = -1499261083;
        }
        05s.A08(i, iA02);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        csz.A0n(dialogInterface);
        super/*X.09m*/.onDismiss(dialogInterface);
        if (this.A04 != null) {
            Function0 function0 = this.A06;
            this.A06 = null;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public void onStart() {
        int i;
        int iA02 = 05s.A02(-1065840017);
        super/*X.09m*/.onStart();
        boolean zA1T = 001.A1T(this.A02);
        NQY nqy = this.A01;
        C5767MvD c5767MvD = C5767MvD.A00;
        0sS.A0F("HomebaseGCalFlow", 0SF.A1Q("stage=picker_start repository_ready=", " loading=", " request_active=", zA1T, csz.areEqual(nqy, c5767MvD), this.A07 != null));
        if (this.A02 == null) {
            i = 160734124;
        } else {
            if (csz.areEqual(this.A01, c5767MvD) && this.A07 == null) {
                A03(this);
            }
            i = -2144751612;
        }
        05s.A08(i, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        LithoView lithoViewA24 = A24();
        ViewGroup.LayoutParams layoutParams = A24().getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        lithoViewA24.setLayoutParams(layoutParams);
        A24().addOnLayoutChangeListener(new eq3(this, 1));
    }
}
