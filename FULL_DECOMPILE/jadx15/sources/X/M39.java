package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M39 extends M3A {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ 6Bf A02;
    public final /* synthetic */ Function1 A03;
    public final /* synthetic */ 1xf A04;

    public M39(FbUserSession fbUserSession, ThreadKey threadKey, 6Bf r3, Function1 function1, 1xf r5) {
        this.A04 = r5;
        this.A03 = function1;
        this.A01 = threadKey;
        this.A02 = r3;
        this.A00 = fbUserSession;
    }

    public /* bridge */ /* synthetic */ void A01(Object obj, int i) {
        A02((WlN) obj, i);
    }
}
