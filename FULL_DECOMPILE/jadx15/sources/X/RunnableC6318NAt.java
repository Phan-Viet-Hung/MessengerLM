package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NAt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6318NAt implements Runnable {
    public static final String __redex_internal_original_name = "MetaAIConsentNuxLandingFragment$onDestroy$1";
    public final /* synthetic */ Function1 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC6318NAt(boolean z, Function1 function1) {
        this.A00 = function1;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.A00;
        boolean z = this.A01;
        C4371MMx c4371MMx = new C4371MMx();
        c4371MMx.A00 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC1601L6u.A1X(function1, c4371MMx);
    }
}
