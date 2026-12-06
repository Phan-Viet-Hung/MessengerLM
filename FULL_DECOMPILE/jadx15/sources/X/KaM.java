package X;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaM implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingJoinChannelHandler$joinChannel$3";
    public final /* synthetic */ K5A A00;
    public final /* synthetic */ Ioq A01;

    public KaM(K5A k5a, Ioq ioq) {
        this.A00 = k5a;
        this.A01 = ioq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JS9 js9;
        K5A k5a = this.A00;
        Ioq ioq = this.A01;
        synchronized (k5a) {
            if (ioq.equals(k5a.A09)) {
                js9 = k5a.A0A;
                2Ec r3 = Fv6.A0E(k5a.A04);
                MutableLiveData mutableLiveData = k5a.A00;
                Jnk jnk = new Jnk();
                jnk.A06 = false;
                jnk.A05 = true;
                jnk.A02 = "join_timeout";
                HqB.A0t(mutableLiveData, r3, jnk);
                K5A.A02(k5a);
            } else {
                js9 = null;
            }
        }
        K5A.A04(k5a, js9, "join_timeout");
    }
}
