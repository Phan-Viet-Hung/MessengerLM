package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.socialcues.plugins.row.ThreadDetailsSocialCuesRow;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQF implements DYq {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KQF(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public void Ejq() {
        if (this.$t == 0) {
            Qum qum = ((RZH) this.A01).A00;
            CallerContext callerContext = Qum.A11;
            1TJ r1 = qum.A0A;
            if (r1 == null || !r1.A08) {
                return;
            }
            r1.A05 = false;
        }
    }

    public void FGh() {
        switch (this.$t) {
            case 0:
                K59 k59 = (K59) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                K59.A03(JHK.A0C, fbUserSession, k59);
                Qum qum = ((RZH) this.A01).A00;
                CallerContext callerContext = Qum.A11;
                FbUserSession fbUserSession2 = qum.A02;
                if (!qum.A0F && fbUserSession2 != null) {
                    qum.A0F = true;
                    19I.A0H(qum.A0S);
                    RkP.A00(fbUserSession2, 0Rv.A07, (String) null, (java.util.Map) null);
                }
                1TJ r1 = qum.A0A;
                if (r1 != null && r1.A08) {
                    r1.A05 = true;
                    r1.A0A = true;
                    1TJ.A04(r1);
                }
                if (((K1W) 19I.A0F(k59.A05)).A00(fbUserSession, 0Rv.A00)) {
                    K59.A03(JHK.A0D, fbUserSession, k59);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                JR8 jr8 = (JR8) this.A02;
                1F2 r2 = 1EX.A08();
                B7g b7g = (B7g) this.A00;
                19I r5 = (19I) this.A01;
                if (jr8.A04) {
                    if (jr8.A02.compareAndSet(false, true)) {
                        B7e.A02(b7g, HqC.A0g(r5), 49L, 4L);
                    }
                    if (jr8.A03.compareAndSet(false, true)) {
                        Kf6.A02(jr8, r2, 7);
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (18m.A1b(((IqJ) this.A00).A02)) {
                    ThreadDetailsSocialCuesRow threadDetailsSocialCuesRow = (ThreadDetailsSocialCuesRow) this.A02;
                    JGK jgk = (JGK) this.A01;
                    190.A03(115677);
                    ThreadKey threadKey = threadDetailsSocialCuesRow.A06;
                    FbUserSession fbUserSession3 = threadDetailsSocialCuesRow.A02;
                    K5Z k5zA00 = Jxi.A00(fbUserSession3, threadKey);
                    K5Z.A04(fbUserSession3, k5zA00.A05, k5zA00, jgk);
                }
                break;
        }
    }
}
