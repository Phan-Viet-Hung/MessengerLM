package X;

import android.os.Handler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MfX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5023MfX {
    public final LcR A00;
    public final C4669MYr A01;

    public /* synthetic */ C5023MfX(LcR lcR, DefaultConstructorMarker defaultConstructorMarker, int i) {
        LcR lcR2 = new LcR();
        lcR2.A00 = 0.5f;
        lcR2.A01 = 250L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = lcR2;
        Handler handlerA07 = 001.A07();
        C4669MYr c4669MYr = new C4669MYr();
        c4669MYr.A01 = 250L;
        c4669MYr.A02 = handlerA07;
        c4669MYr.A05 = 001.A0z();
        c4669MYr.A04 = new RunnableC6249N8c(c4669MYr);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c4669MYr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5023MfX() {
        LcR lcR = null;
        this(lcR, lcR, 1);
    }
}
