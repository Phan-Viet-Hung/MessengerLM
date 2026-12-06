package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO2 implements Q9V {
    public FbUserSession A00;
    public JjG A01;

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

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void F3r(NdS ndS, NgE ngE, Ndq ndq, int i, int i2, int i3, int i4, int i5) throws 0S4 {
        JjG jjG;
        User userA01;
        csz.A0n(ndq);
        Ndx ndxA02 = ndq.A02();
        if (ndxA02 instanceof Ndx) {
            jjG = this.A01;
            userA01 = ndxA02.A00;
        } else {
            if (!(ndxA02 instanceof OQM)) {
                return;
            }
            jjG = this.A01;
            userA01 = PHC.A01(((OQM) ndxA02).A00);
        }
        csz.A0n(userA01);
        I0N i0n = jjG.A00.A08;
        K5p k5pA00 = K5p.A00(i0n);
        FbUserSession fbUserSession = i0n.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        k5pA00.A0A(Fv3.A0C(i0n), fbUserSession, JGJ.A02, JG8.A02, (InterfaceC0761KpC) null, (InterfaceC0697KoA) null, (InterfaceC0792Kph) null, userA01);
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
