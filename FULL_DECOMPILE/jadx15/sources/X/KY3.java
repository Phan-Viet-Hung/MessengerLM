package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY3 implements 655 {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    public KY3(int i, Object obj, boolean z) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                KBM kbm = (KBM) this.A00;
                if (!kbm.A08) {
                    if (!KBM.A02(kbm)) {
                        KBM.A00(kbm);
                    } else {
                        KBM.A01(kbm);
                        kbm.A04.EdK();
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(th);
                break;
            default:
                csz.A0n(th);
                0sS.A0H("MontageXpostSettingsManager", "error updating montage share settings", th);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00db  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        switch (this.$t) {
            case 0:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                csz.A0n(threadSummary);
                KBM kbm = (KBM) this.A00;
                if (!kbm.A08 && KBM.A02(kbm)) {
                    boolean z2 = this.A01;
                    if (KBM.A03(threadSummary)) {
                        ImmutableList immutableList = threadSummary.A16;
                        csz.A0a(immutableList);
                        boolean z3 = immutableList instanceof Collection;
                        if (!z3 || !immutableList.isEmpty()) {
                            Iterator it = immutableList.iterator();
                            while (it.hasNext()) {
                                ThreadParticipant threadParticipantA0c = 7Br.A0c(it);
                                csz.A0p(threadParticipantA0c);
                                UserKey userKey = threadParticipantA0c.A05.A0F;
                                UserKey userKey2 = kbm.A05.A0p;
                                if (csz.areEqual(userKey, userKey2) && !threadParticipantA0c.A0I && !threadParticipantA0c.A0J) {
                                    FbUserSessionImpl fbUserSessionImpl = kbm.A03;
                                    UserKey userKeyA0U = 4HW.A0U(fbUserSessionImpl.A02);
                                    if (!z3 || !immutableList.isEmpty()) {
                                        Iterator it2 = immutableList.iterator();
                                        while (it2.hasNext()) {
                                            ThreadParticipant threadParticipantA0c2 = 7Br.A0c(it2);
                                            csz.A0p(threadParticipantA0c2);
                                            if (csz.areEqual(threadParticipantA0c2.A05.A0F, userKeyA0U) && !threadParticipantA0c2.A0I && !threadParticipantA0c2.A0J && threadParticipantA0c2.A03() != 0Rv.A0C) {
                                                7hc r3 = HqD.A0T();
                                                JuM juM = (JuM) 18n.A0Q(kbm.A00, 115360);
                                                2hV r2 = r3.A04(threadSummary, userKey2);
                                                csz.A0n(fbUserSessionImpl);
                                                if (!HqC.A1Y(fbUserSessionImpl, threadSummary, juM.A05)) {
                                                    z = r2 != 2hV.A02;
                                                }
                                                if ((z2 || r3.A0C(threadSummary)) && z) {
                                                    KBM.A01(kbm);
                                                    kbm.A04.EP6(threadSummary);
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    KBM.A01(kbm);
                    kbm.A04.EdK();
                } else if (!kbm.A08) {
                    KBM.A00(kbm);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int iA01 = 18n.A01((Number) obj);
                K5y k5y = (K5y) this.A00;
                int i = k5y.A00 + iA01;
                k5y.A00 = i;
                if (i < k5y.A03 && k5y.A01 < k5y.A02) {
                    boolean z4 = this.A01;
                    AOH aohA09 = k5y.A09();
                    long j = k5y.A0I.A01;
                    if (z4) {
                        aohA09.A03(j);
                    } else {
                        aohA09.A02(j);
                    }
                    k5y.A01++;
                } else {
                    k5y.A0A();
                }
                break;
            default:
                Jqt jqt = (Jqt) this.A00;
                Zyp zyp = jqt.A00;
                boolean z5 = this.A01;
                boolean z6 = zyp.A02;
                String str = zyp.A00;
                boolean z7 = zyp.A01;
                csz.A0g(str);
                jqt.A00 = new Zyp(str, z6, z5, z5, z7);
                break;
        }
    }
}
