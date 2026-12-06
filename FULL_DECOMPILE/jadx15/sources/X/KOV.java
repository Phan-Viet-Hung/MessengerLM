package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOV implements InterfaceC0750Kp1 {
    public FbUserSession A00;
    public 19I A01;
    public 19I A02;
    public 19I A03;

    @Override // X.InterfaceC0750Kp1
    public void FL1(ThreadKey threadKey, Function1 function1, long j, long j2) {
        String strA0X = HqF.A0X(this.A03);
        1Dx r2 = 1DJ.A02(this.A00, 199);
        Atv atv = (fpi) r2.orNull();
        if (atv != null) {
            Atv.A02(threadKey, atv, strA0X, String.valueOf(1000 * j2), true);
        }
        ((AGv) 19I.A0F(this.A01)).FLR(strA0X, "mailbox_sdk_dispatch");
        ((J6L) 19I.A0F(this.A02)).A01(new KUL(r2, this, strA0X, 10), new KUL(r2, function1, strA0X, 11), strA0X, j, j2);
    }

    @Override // X.InterfaceC0750Kp1
    public void G1s(ThreadKey threadKey, Function1 function1, long j) {
        String strA0X = HqF.A0X(this.A03);
        1Dx r2 = 1DJ.A02(this.A00, 199);
        Atv atv = (fpi) r2.orNull();
        if (atv != null) {
            Atv.A02(threadKey, atv, strA0X, (String) null, false);
        }
        ((AGv) 19I.A0F(this.A01)).FLR(strA0X, "mailbox_sdk_dispatch");
        ((J6L) 19I.A0F(this.A02)).A00(new KUL(r2, this, strA0X, 12), new KUL(r2, function1, strA0X, 13), strA0X, j);
    }
}
