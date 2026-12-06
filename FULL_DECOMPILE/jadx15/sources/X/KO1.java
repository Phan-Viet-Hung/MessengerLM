package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO1 implements Q9V {
    public FbUserSession A00;
    public JhG A01;

    public void ENH(NgE ngE, String str, String str2, int i, int i2, int i3, boolean z) {
    }

    public void EgJ(long j) {
    }

    public void EgR(NdS ndS, NgE ngE, Ndq ndq, int i, int i2, int i3, int i4) {
    }

    public /* synthetic */ void Ejs() {
    }

    public /* synthetic */ void Eod(ThreadKey threadKey, NdS ndS, NgE ngE, Ndq ndq, int i, int i2, int i3, int i4, int i5) {
    }

    public /* synthetic */ void Epw(long j, boolean z) {
    }

    public /* synthetic */ void Epx(ThreadKey threadKey, long j) {
        Oug.A00(threadKey, this, j);
    }

    public /* synthetic */ void Epy(long j, boolean z) {
    }

    public void Epz(long j, boolean z) {
    }

    public void F3l(NdS ndS, NgE ngE, Integer num, Integer num2, String str) {
    }

    public void F3r(NdS ndS, NgE ngE, Ndq ndq, int i, int i2, int i3, int i4, int i5) {
        csz.A0q(ndq, 0);
        Ndx ndxA00 = Ndt.A00(ndq);
        if (ndxA00 instanceof Ndx) {
            JhG jhG = this.A01;
            User user = ndxA00.A00;
            csz.A0q(user, 0);
            I0b i0b = jhG.A00;
            I0b.A02(i0b);
            Context contextA0C = HqC.A0C(i0b, i0b.A0A);
            FbUserSession fbUserSessionA02 = 19I.A02(i0b.A08);
            csz.A0f(fbUserSessionA02);
            18w r2 = 18w.A00(246847);
            1EC r1 = new 1EC(contextA0C, 116078);
            KKz kKz = new KKz(i0b);
            0YG r3 = 18l.A0E(i0b);
            3FW r8 = 3FW.A03;
            r2.get();
            eSf esf = new eSf(contextA0C, fbUserSessionA02, user, 0);
            if (!JYT.A00()) {
                esf.A00();
                ((Jqc) r1.get()).A01(r8, fbUserSessionA02, HqA.A0u(user), "privacy_setting", "confirmed", -1);
                kKz.Ehn();
            } else {
                HideContactNuxFragment hideContactNuxFragmentA03 = HideContactNuxFragment.A03(r8, user, "privacy_setting", -1);
                hideContactNuxFragmentA03.A04 = esf;
                hideContactNuxFragmentA03.A03 = kKz;
                hideContactNuxFragmentA03.A1L(r3, AbstractC1599L6s.A00(471));
            }
        }
    }

    public void F4A() {
    }

    public /* synthetic */ boolean F7t(NdS ndS, NgE ngE, Ndq ndq, UserKey userKey, int i, int i2, int i3, int i4, int i5, boolean z) {
        return false;
    }

    public void F8a(NdS ndS, NgE ngE, Ndq ndq, int i, int i2, int i3, int i4, int i5, long j) {
    }

    public void Fu1() {
    }
}
