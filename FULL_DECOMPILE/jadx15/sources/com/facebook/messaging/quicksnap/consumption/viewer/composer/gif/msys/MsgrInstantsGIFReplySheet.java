package com.facebook.messaging.quicksnap.consumption.viewer.composer.gif.msys;

import X.05s;
import X.0Rv;
import X.19I;
import X.19h;
import X.1EX;
import X.1Jx;
import X.1PS;
import X.3Bd;
import X.3Bf;
import X.3CK;
import X.7Bs;
import X.AbstractC1600L6t;
import X.C2931Lkt;
import X.C3838Lzc;
import X.C4315MKm;
import X.C4355MMf;
import X.C4665MYn;
import X.C5483Mqc;
import X.Dhg;
import X.Fv4;
import X.Gsf;
import X.HL3;
import X.Hlz;
import X.InterfaceC6707NSb;
import X.MYV;
import X.Noy;
import X.QNx;
import X.R6v;
import X.VKQ;
import X.VKR;
import X.csz;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsgrInstantsGIFReplySheet extends MigBottomSheetDialogFragment {
    public MYV A00;
    public C4315MKm A01;
    public C4355MMf A02;
    public final 19I A03 = 19h.A00(247036);
    public final Noy A04 = new Noy(this);

    public static final void A03(MsgrInstantsGIFReplySheet msgrInstantsGIFReplySheet) {
        C4355MMf c4355MMf = msgrInstantsGIFReplySheet.A02;
        if (c4355MMf != null) {
            c4355MMf.A00();
        }
        Dialog dialogA1B = msgrInstantsGIFReplySheet.A1B();
        if (dialogA1B != null) {
            dialogA1B.dismiss();
        } else {
            super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.A1P();
        }
    }

    public void A1O() {
        MYV myv = this.A00;
        if (myv == null) {
            A03(this);
            return;
        }
        if (myv.A01 == 0Rv.A00) {
            myv.A01 = 0Rv.A01;
            Function0 function0 = myv.A02;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public Gsf A1p() {
        return new QNx(90);
    }

    public Hlz A1q(1PS r3) {
        return new HL3(this, 11);
    }

    public boolean A20() {
        return true;
    }

    public boolean A21() {
        return true;
    }

    public 1Jx A23(1PS r7) {
        C4355MMf c4355MMf;
        MYV myv;
        C4315MKm c4315MKm = this.A01;
        if (c4315MKm == null || (c4355MMf = this.A02) == null || (myv = this.A00) == null) {
            return AbstractC1600L6t.A0P();
        }
        InterfaceC6707NSb interfaceC6707NSb = c4315MKm.A01;
        MigColorScheme migColorSchemeA1r = A1r();
        Noy noy = this.A04;
        7Bs.A1O(interfaceC6707NSb, migColorSchemeA1r, noy);
        C2931Lkt c2931Lkt = new C2931Lkt();
        c2931Lkt.A04 = interfaceC6707NSb;
        c2931Lkt.A03 = migColorSchemeA1r;
        c2931Lkt.A02 = c4355MMf;
        c2931Lkt.A01 = myv;
        c2931Lkt.A00 = noy;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2931Lkt;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-2080687483);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        if (this.A01 == null) {
            super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.A1P();
        }
        05s.A08(-1826074767, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1757272565);
        C4355MMf c4355MMf = this.A02;
        if (c4355MMf != null) {
            c4355MMf.A00();
        }
        this.A02 = null;
        super/*X.551*/.onDestroyView();
        05s.A08(1157419634, iA02);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        csz.A0n(dialogInterface);
        C4355MMf c4355MMf = this.A02;
        if (c4355MMf != null) {
            c4355MMf.A00();
        }
        this.A01 = null;
        MYV myv = this.A00;
        this.A00 = null;
        super/*X.09m*/.onDismiss(dialogInterface);
        if (myv != null) {
            Integer num = myv.A01;
            Integer num2 = 0Rv.A0C;
            if (num != num2) {
                myv.A01 = num2;
                C4665MYn c4665MYn = myv.A00;
                myv.A00 = null;
                myv.A02 = null;
                if (c4665MYn != null) {
                    Dhg.A1J(c4665MYn.A05, Unit.INSTANCE);
                    c4665MYn.A00 = null;
                    C5483Mqc c5483Mqc = c4665MYn.A06;
                    if (c5483Mqc.A05 == c4665MYn && c4665MYn.A01 && !c4665MYn.A02) {
                        c4665MYn.A03.A00(R6v.A0L);
                    }
                    if (c5483Mqc.A05 != c4665MYn || c4665MYn.A02) {
                        return;
                    }
                    C5483Mqc.A00(c4665MYn, c5483Mqc);
                }
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        C4315MKm c4315MKm = this.A01;
        if (c4315MKm != null) {
            19I.A0H(this.A03);
            ThreadKey threadKey = c4315MKm.A00;
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = c4315MKm.A01;
            csz.A0q(fbUserSession, 0);
            VKQ vkq = new VKQ(new VKR(contextRequireContext, fbUserSession, threadKey), c4315MKm, 7Bs.A0A(this).getDimensionPixelOffset(2132410627));
            LifecycleCoroutineScope lifecycleCoroutineScopeA09 = Fv4.A09(this);
            3CK r0 = 1EX.A06(false);
            csz.A0f(r0);
            C4355MMf c4355MMf = new C4355MMf();
            c4355MMf.A01 = vkq;
            c4355MMf.A04 = lifecycleCoroutineScopeA09;
            c4355MMf.A03 = r0;
            3Bf r1 = 3Bd.A00(C3838Lzc.A00);
            c4355MMf.A05 = r1;
            c4355MMf.A06 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4355MMf.A01("");
            this.A02 = c4355MMf;
        }
        super.onViewCreated(view, bundle);
    }
}
