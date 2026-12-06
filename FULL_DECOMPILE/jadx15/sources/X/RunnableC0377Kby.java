package X;

import java.util.Collections;

/* JADX INFO: renamed from: X.Kby, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0377Kby implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksActionFrxLeaveCommunityImpl$evaluate$closeDialog$1$1";
    public final /* synthetic */ St1 A00;
    public final /* synthetic */ Kn2 A01;
    public final /* synthetic */ boolean A02;

    public RunnableC0377Kby(St1 st1, Kn2 kn2, boolean z) {
        this.A01 = kn2;
        this.A02 = z;
        this.A00 = st1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Kn2 kn2 = this.A01;
        Suo suo = Suo.A02;
        StO.A00(this.A00, new Suo(Collections.singletonList(Boolean.valueOf(this.A02))), kn2);
    }
}
