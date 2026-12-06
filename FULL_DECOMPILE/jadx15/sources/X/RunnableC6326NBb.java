package X;

import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NBb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6326NBb implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapReactionDetailComponent$render$dispatchReply$timeout$1$1";
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2np A01;
    public final /* synthetic */ Function0 A02;
    public final /* synthetic */ 1xf A03;

    public RunnableC6326NBb(2np r1, 2np r2, Function0 function0, 1xf r4) {
        this.A01 = r1;
        this.A03 = r4;
        this.A00 = r2;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((Set) Fv3.A0u(this.A01)).remove(this);
        if (this.A03.element || !Fv7.A1a(this.A00)) {
            return;
        }
        this.A02.invoke();
    }
}
