package com.facebook.presence.status.creation.voice;

import X.05s;
import X.07L;
import X.0Rv;
import X.0S6;
import X.0SC;
import X.0V3;
import X.18k;
import X.18m;
import X.1Jx;
import X.1PS;
import X.4OV;
import X.4gn;
import X.7lj;
import X.AbstractC1600L6t;
import X.C3547Luq;
import X.C6559NMh;
import X.C6611NOi;
import X.DialogInterfaceOnClickListenerC5383MnT;
import X.DialogInterfaceOnClickListenerC5390Mna;
import X.Fuk;
import X.Fv4;
import X.GgE;
import X.Gsf;
import X.HqA;
import X.HqM;
import X.HvU;
import X.L82;
import X.L8I;
import X.LCP;
import X.Vw9;
import X.csz;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusVoiceRecorderSheetFragment extends MigBottomSheetDialogFragment {
    public static final 4OV A03 = 4gn.A00(L82.A01(28), 4OV.A03);
    public Dialog A00;
    public final LCP A01;
    public final 0V3 A02;

    public StatusVoiceRecorderSheetFragment() {
        0V3 r5 = C6559NMh.A01(0Rv.A0C, C6559NMh.A02(this, 141), 142);
        this.A02 = new ViewModelLazy(18k.A1D(StatusVoiceRecorderViewModel.class), C6559NMh.A02(r5, 143), new HqM(r5, this, 145), new HqM(r5, 144));
        this.A01 = new LCP(this);
    }

    public static final void A03(StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment) {
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.A1O();
    }

    public static final void A05(StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment, Function0 function0) {
        Dialog dialog = statusVoiceRecorderSheetFragment.A00;
        if (dialog == null || !dialog.isShowing()) {
            HvU hvUA03 = 7lj.A03(HqA.A02(statusVoiceRecorderSheetFragment, 82008), 18m.A0H());
            hvUA03.A0L(2132038498);
            hvUA03.A0F(DialogInterfaceOnClickListenerC5383MnT.A00, 2132038497);
            DialogInterfaceOnClickListenerC5390Mna.A00(hvUA03, function0, 13, 2132038496);
            Vw9 vw9A0K = hvUA03.A0K();
            statusVoiceRecorderSheetFragment.A00 = vw9A0K;
            vw9A0K.show();
        }
    }

    public void A1O() {
        if (((0SC) this.A01).A00 && isAdded() && !isStateSaved()) {
            A05(this, AbstractC1600L6t.A14(this, 57));
        } else {
            super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.A1O();
        }
    }

    public Gsf A1p() {
        return new GgE();
    }

    public 1Jx A23(1PS r10) {
        0V3 r1 = this.A02;
        Fuk fuk = ((StatusVoiceRecorderViewModel) r1.getValue()).A0D;
        Fuk fuk2 = ((StatusVoiceRecorderViewModel) r1.getValue()).A04.A05;
        C6559NMh c6559NMhA02 = C6559NMh.A02(this, 135);
        C6559NMh c6559NMhA03 = C6559NMh.A02(this, 136);
        C6611NOi c6611NOiA03 = C6611NOi.A03(this, 98);
        C6559NMh c6559NMhA04 = C6559NMh.A02(this, 137);
        C6559NMh c6559NMhA05 = C6559NMh.A02(this, 139);
        C6559NMh c6559NMhA06 = C6559NMh.A02(this, 140);
        csz.A0n(fuk);
        csz.A0o(fuk2);
        C3547Luq c3547Luq = new C3547Luq();
        c3547Luq.A07 = fuk;
        c3547Luq.A06 = fuk2;
        c3547Luq.A04 = c6559NMhA02;
        c3547Luq.A02 = c6559NMhA03;
        c3547Luq.A05 = c6611NOiA03;
        c3547Luq.A01 = c6559NMhA04;
        c3547Luq.A03 = c6559NMhA05;
        c3547Luq.A00 = c6559NMhA06;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3547Luq;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-1340414257);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        StatusVoiceRecorderViewModel statusVoiceRecorderViewModel = (StatusVoiceRecorderViewModel) this.A02.getValue();
        if (bundle == null) {
            statusVoiceRecorderViewModel.A04();
        } else if (!statusVoiceRecorderViewModel.A01) {
            A1P();
        }
        05s.A08(-1633279051, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(911390827);
        Dialog dialog = this.A00;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.A00 = null;
        super/*X.551*/.onDestroyView();
        05s.A08(1050208843, iA02);
    }

    public void onPause() {
        int iA02 = 05s.A02(750699575);
        super/*androidx.fragment.app.Fragment*/.onPause();
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            ((StatusVoiceRecorderViewModel) this.A02.getValue()).A03();
        }
        05s.A08(-111276478, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        0S6 r1;
        07L r2;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        0S6 r3 = A1B();
        if ((r3 instanceof 0S6) && (r1 = r3) != null && (r2 = r1.CSy()) != null) {
            r2.A04(this.A01, getViewLifecycleOwner());
        }
        L8I.A0T(this, Fv4.A09(this), 84);
    }
}
