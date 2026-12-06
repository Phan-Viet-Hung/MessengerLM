package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Ma1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4694Ma1 {
    public MKA A00;
    public final FbUserSession A01;
    public final 19I A02 = 19H.A00(131415);
    public final M2U A03;
    public final C4614MWo A04;
    public final View.OnAttachStateChangeListener A05;

    /* JADX WARN: Multi-variable type inference failed */
    public C4694Ma1(FbUserSession fbUserSession, M2U m2u) {
        this.A01 = fbUserSession;
        this.A03 = m2u;
        ViewOnAttachStateChangeListenerC5436Mpr viewOnAttachStateChangeListenerC5436Mpr = new ViewOnAttachStateChangeListenerC5436Mpr(this, 2);
        this.A05 = viewOnAttachStateChangeListenerC5436Mpr;
        this.A04 = new C4614MWo(this);
        m2u.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5436Mpr);
    }

    public final void A00(C4851Mci c4851Mci) {
        int iA05;
        csz.A0n(c4851Mci);
        MKA mka = this.A00;
        if (mka != null) {
            C5401Mnl c5401Mnl = c4851Mci.A00;
            int duration = (c5401Mnl == null || !((c4851Mci.A03(mka) || c4851Mci.A02(mka)) && c5401Mnl.A03)) ? 0 : C5401Mnl.A00(c5401Mnl).getDuration();
            MKA mka2 = this.A00;
            if (mka2 == null) {
                throw 001.A0Q("Required value was null.");
            }
            if (c4851Mci.A00 == null || !(c4851Mci.A03(mka2) || c4851Mci.A02(mka2))) {
                iA05 = 0;
            } else {
                C5401Mnl c5401Mnl2 = c4851Mci.A00;
                csz.A0p(c5401Mnl2);
                iA05 = c5401Mnl2.A05();
            }
            MKA mka3 = this.A00;
            if (mka3 == null) {
                throw 001.A0Q("Required value was null.");
            }
            if (c4851Mci.A03(mka3)) {
                this.A03.A0d(duration, iA05);
                return;
            }
            MKA mka4 = this.A00;
            if (mka4 == null) {
                throw 001.A0Q("Required value was null.");
            }
            boolean zA02 = c4851Mci.A02(mka4);
            M2U m2u = this.A03;
            if (zA02) {
                m2u.A0c(duration, iA05);
            } else {
                m2u.A0b();
            }
        }
    }
}
