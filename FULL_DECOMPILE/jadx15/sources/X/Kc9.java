package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc9 implements Runnable {
    public static final String __redex_internal_original_name = "CarrierSignalConfigFetcher$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC0766KpH A01;
    public final /* synthetic */ JjZ A02;

    public Kc9(FbUserSession fbUserSession, InterfaceC0766KpH interfaceC0766KpH, JjZ jjZ) {
        this.A00 = fbUserSession;
        this.A01 = interfaceC0766KpH;
        this.A02 = jjZ;
    }

    @Override // java.lang.Runnable
    public void run() {
        SettableFuture settableFutureA00 = 34p.A00(1UN.A01(this.A00), HqD.A0K(7Br.A0Q(), new 1cj(Iki.class, "FetchCarrierSignalConfigV2GraphQL", (String) null, "fbandroid", C0558Kkb.A00, 1836759423, 0, 4120031868L, 4120031868L, false), false));
        JjZ jjZ = this.A02;
        7Bs.A1J(jjZ.A00, new I1W(this.A01, jjZ, 8), settableFutureA00);
    }
}
