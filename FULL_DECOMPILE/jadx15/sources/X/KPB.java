package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPB implements AFx {
    public final int $t;
    public final Object A00;

    public KPB(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EQY(User user) throws 0S4 {
        if (this.$t != 0) {
            I1G i1g = (I1G) this.A00;
            K5p k5pA00 = K5p.A00(i1g);
            JGJ jgj = JGJ.A0L;
            JGz jGz = JGz.A01;
            0YG r2 = Fv3.A0C(i1g);
            FbUserSession fbUserSession = i1g.A01;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            k5pA00.A06(r2, jGz, fbUserSession, i1g.A04, jgj, (5iq) null, user);
            return;
        }
        I0n i0n = (I0n) this.A00;
        K5p k5pA01 = K5p.A00(i0n);
        JGJ jgj2 = JGJ.A0L;
        JGz jGz2 = JGz.A02;
        0YG r3 = Fv3.A0C(i0n);
        FbUserSession fbUserSession2 = i0n.A02;
        if (fbUserSession2 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        k5pA01.A06(r3, jGz2, fbUserSession2, (ThreadSummary) null, jgj2, (5iq) null, user);
    }

    public void ElK() {
    }

    public void EtA(User user) {
        if (this.$t != 0) {
            I1G.A02((I1G) this.A00, user);
        }
    }
}
