package com.facebook.messaging.threadview.summary.bottomsheet;

import X.001;
import X.05s;
import X.0MK;
import X.0QM;
import X.0Rv;
import X.0V3;
import X.18j;
import X.18k;
import X.18m;
import X.18w;
import X.1DJ;
import X.1Eu;
import X.1G9;
import X.1Jx;
import X.1PS;
import X.5Bx;
import X.5Hh;
import X.5Jf;
import X.5ga;
import X.5ly;
import X.5ru;
import X.5sC;
import X.5zU;
import X.ANR;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C1617L7k;
import X.C2512LdN;
import X.C3326LrG;
import X.C5235MkF;
import X.C5779MvP;
import X.C6442NGq;
import X.Fb0;
import X.Fuk;
import X.GgE;
import X.Gsf;
import X.HqA;
import X.HqM;
import X.Ixl;
import X.L8I;
import X.LDP;
import X.MWn;
import X.NSS;
import X.QJC;
import X.T02;
import X.VxQ;
import X.Yoq;
import X.csz;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.summary.bottomsheet.viewmodel.MetaAiThreadSummaryViewModel$getOpenThreadSummary$1;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiThreadSummaryBottomSheet extends MigBottomSheetDialogFragment {
    public 1Jx A00;
    public 5Hh A01;
    public Integer A02;
    public boolean A03;
    public 1Jx A04;
    public final 0MK A05 = 18w.A00(115068);
    public final 0MK A06;
    public final 0V3 A07;
    public final 0V3 A08;
    public final 0V3 A09;

    public MetaAiThreadSummaryBottomSheet() {
        Integer num = 0Rv.A0C;
        this.A08 = C1617L7k.A02(num, this, 83);
        this.A07 = C1617L7k.A02(num, this, 79);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        csz.A0q(fbUserSession, 1);
        this.A06 = 1DJ.A01(fbUserSession, 98770);
        C1617L7k c1617L7kA04 = C1617L7k.A04(this, 85);
        0V3 r3 = C1617L7k.A02(num, C1617L7k.A04(this, 80), 81);
        this.A09 = HqM.A00(r3, C1617L7k.A04(r3, 82), c1617L7kA04, 18k.A1D(LDP.class), 104);
    }

    public static final 1Jx A03(MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet) {
        Ixl ixl = metaAiThreadSummaryBottomSheet.A04;
        if (ixl == null) {
            long j = C3326LrG.A04;
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) metaAiThreadSummaryBottomSheet).fbUserSession;
            LDP ldpA0d = AbstractC1601L6u.A0d(metaAiThreadSummaryBottomSheet);
            MigColorScheme migColorSchemeA1r = metaAiThreadSummaryBottomSheet.A1r();
            MWn mWn = new MWn(metaAiThreadSummaryBottomSheet);
            18m.A1A(fbUserSession, ldpA0d, migColorSchemeA1r);
            C3326LrG c3326LrG = new C3326LrG();
            c3326LrG.A00 = fbUserSession;
            c3326LrG.A02 = ldpA0d;
            c3326LrG.A03 = migColorSchemeA1r;
            c3326LrG.A01 = mWn;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            ixl = new Ixl(c3326LrG, new C5779MvP(metaAiThreadSummaryBottomSheet, 3));
        }
        metaAiThreadSummaryBottomSheet.A04 = ixl;
        return ixl;
    }

    public Gsf A1p() {
        return new GgE();
    }

    public void A1t() {
        this.A02 = 0Rv.A0C;
    }

    public void A1u() {
        String str;
        LDP ldpA0d = AbstractC1601L6u.A0d(this);
        Integer num = this.A02;
        if (num == null) {
            num = 0Rv.A01;
        }
        C5235MkF c5235MkFA0k = AbstractC1601L6u.A0k(ldpA0d);
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "click_outside";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "back_button";
                break;
            default:
                str = "drag";
                break;
        }
        C5235MkF.A01(c5235MkFA0k, "bottom_sheet_dismiss_method", str);
        5ru r2 = (5ru) 18k.A0q(ldpA0d.A0D);
        r2.A00.A01(0Rv.A0N, 0L, (Long) null, ldpA0d.A0A, (List) null, 9L, 22L);
    }

    public boolean A1y() {
        return false;
    }

    public 1Jx A23(1PS r2) {
        return A03(this);
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-394897248);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        5sC r0 = (5sC) this.A07.getValue();
        ArrayList arrayListA0z = 001.A0z();
        synchronized (r0.A00) {
            Iterator it = r0.A01.iterator();
            while (it.hasNext()) {
                NSS nss = (NSS) ((WeakReference) it.next()).get();
                if (nss == null) {
                    it.remove();
                } else {
                    arrayListA0z.add(nss);
                }
            }
        }
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            ((NSS) it2.next()).Epo();
        }
        05s.A08(569850637, iA02);
    }

    public void onDestroyView() {
        short s;
        int iA02 = 05s.A02(1366282303);
        LDP ldpA0d = AbstractC1601L6u.A0d(this);
        Fuk fuk = ldpA0d.A0N;
        if (((C2512LdN) fuk.getValue()).A01 != null) {
            s = 3;
        } else {
            s = 2;
            if (((C2512LdN) fuk.getValue()).A05) {
                s = 4;
            }
        }
        C5235MkF c5235MkFA0k = AbstractC1601L6u.A0k(ldpA0d);
        AbstractC1602L6v.A0n(c5235MkFA0k.A01).markerEnd(814300990, c5235MkFA0k.A00, s);
        if (ldpA0d.A0P) {
            MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = ldpA0d.A09;
            synchronized (metaAiThreadSummarySingletonRepository) {
                5Jf r0 = metaAiThreadSummarySingletonRepository.A0F;
                if (r0 != null) {
                    r0.AUe((CancellationException) null);
                }
                metaAiThreadSummarySingletonRepository.A0F = null;
                metaAiThreadSummarySingletonRepository.A0H = null;
                5Jf r1 = metaAiThreadSummarySingletonRepository.A0E;
                if (r1 != null) {
                    r1.AUe((CancellationException) null);
                }
                metaAiThreadSummarySingletonRepository.A0E = null;
                metaAiThreadSummarySingletonRepository.A0G = null;
            }
        }
        super/*X.551*/.onDestroyView();
        05s.A08(-1948943795, iA02);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x018f  */
    /* JADX WARN: Code duplicated, block: B:27:0x019f  */
    public void onViewCreated(View view, Bundle bundle) {
        5Bx r7;
        1Eu r2;
        Integer num;
        Yoq yoq;
        Object value;
        Object value2;
        C2512LdN c2512LdN;
        boolean z;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        0V3 r4 = this.A09;
        LDP ldp = (LDP) r4.getValue();
        Bundle bundleRequireArguments = requireArguments();
        String strA00 = 18j.A00(1393);
        double d = bundleRequireArguments.getDouble(strA00, -1.0d);
        AbstractC1601L6u.A0k(ldp).A00 = ldp.A00;
        C5235MkF c5235MkFA0k = AbstractC1601L6u.A0k(ldp);
        boolean zA1G = ldp.A07.A1G();
        String strA01 = 5ga.A01(ldp.A01);
        String strA02 = 5ly.A00(ldp.A04.DRE());
        String str = ldp.A0A;
        csz.A0g(str);
        if (c5235MkFA0k.A00 == 0) {
            c5235MkFA0k.A00 = 0QM.A00();
            AbstractC1602L6v.A0n(c5235MkFA0k.A01).markerStart(814300990, c5235MkFA0k.A00);
            C5235MkF.A01(c5235MkFA0k, "marker_start_point", "bottom_sheet_open");
        } else {
            C5235MkF.A00(c5235MkFA0k, "bottom_sheet_opened");
        }
        C5235MkF.A01(c5235MkFA0k, "total_chunk_rendered", String.valueOf(0));
        C5235MkF.A01(c5235MkFA0k, "is_e2ee", String.valueOf(zA1G));
        C5235MkF.A01(c5235MkFA0k, "entrypoint", strA01);
        C5235MkF.A01(c5235MkFA0k, "thread_session_id", strA02);
        C5235MkF.A01(c5235MkFA0k, "creation_session_id", str);
        if (18m.A1a(ldp.A0C)) {
            if (18k.A1Y(AbstractC1600L6t.A0U(ldp.A05), 72339459861580123L)) {
                C5235MkF.A00(AbstractC1601L6u.A0k(ldp), "suggested_replies_request_start");
                if (ldp.A02()) {
                    yoq = ldp.A0K;
                    do {
                        value = yoq.getValue();
                    } while (!C2512LdN.A00((C2512LdN) value, value, yoq, true));
                }
                boolean zA02 = ldp.A02();
                1G9.A07(new C6442NGq(ldp, null, d, 1, zA02), ViewModelKt.getViewModelScope(ldp));
            } else {
                List listA11 = ANR.A11(Double.valueOf(d), LDP.A0T);
                if (listA11 != null) {
                    Yoq yoq2 = ldp.A0K;
                    do {
                        value2 = yoq2.getValue();
                        c2512LdN = (C2512LdN) value2;
                        z = c2512LdN.A05;
                    } while (!yoq2.AYl(value2, new C2512LdN(c2512LdN.A03, c2512LdN.A02, c2512LdN.A01, listA11, c2512LdN.A00, z, c2512LdN.A06)));
                } else {
                    C5235MkF.A00(AbstractC1601L6u.A0k(ldp), "suggested_replies_request_start");
                    if (ldp.A02()) {
                        yoq = ldp.A0K;
                        do {
                            value = yoq.getValue();
                        } while (!C2512LdN.A00((C2512LdN) value, value, yoq, true));
                    }
                    boolean zA03 = ldp.A02();
                    1G9.A07(new C6442NGq(ldp, null, d, 1, zA03), ViewModelKt.getViewModelScope(ldp));
                }
            }
        }
        boolean zA1G2 = HqA.A0S(this.A08).A1G();
        LDP ldp2 = (LDP) r4.getValue();
        Bundle bundleRequireArguments2 = requireArguments();
        if (zA1G2) {
            long j = bundleRequireArguments2.getLong(18j.A00(1428));
            int i = requireArguments().getInt(18j.A00(1427));
            5zU viewModelScope = ViewModelKt.getViewModelScope(ldp2);
            r7 = null;
            Fb0 fb0 = new Fb0(ldp2, (5Bx) null, i, 2, j);
            r2 = 1Eu.A00;
            num = 0Rv.A00;
            1G9.A06(r2, fb0, viewModelScope);
        } else {
            long j2 = bundleRequireArguments2.getLong(18j.A00(1382));
            double d2 = requireArguments().getDouble(strA00);
            5zU viewModelScope2 = ViewModelKt.getViewModelScope(ldp2);
            r7 = null;
            MetaAiThreadSummaryViewModel$getOpenThreadSummary$1 metaAiThreadSummaryViewModel$getOpenThreadSummary$1 = new MetaAiThreadSummaryViewModel$getOpenThreadSummary$1(ldp2, null, d2, j2);
            r2 = 1Eu.A00;
            num = 0Rv.A00;
            1G9.A06(r2, metaAiThreadSummaryViewModel$getOpenThreadSummary$1, viewModelScope2);
        }
        VxQ vxQA1B = A1B();
        if (vxQA1B instanceof VxQ) {
            csz.A0t(vxQA1B, QJC.A00(91));
            vxQA1B.A09().A0G(new T02(this, 8));
        }
        ViewModel viewModel = (ViewModel) r4.getValue();
        1G9.A03(num, r2, L8I.A0R(viewModel, r7, 62), ViewModelKt.getViewModelScope(viewModel));
        1G9.A03(num, r2, L8I.A0R(this, r7, 59), LifecycleOwnerKt.getLifecycleScope(this));
        if (this.A01 != null) {
            1G9.A03(num, r2, L8I.A0R(this, r7, 61), LifecycleOwnerKt.getLifecycleScope(this));
        }
    }
}
