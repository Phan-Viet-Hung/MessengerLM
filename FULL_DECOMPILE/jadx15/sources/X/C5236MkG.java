package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5236MkG {
    public boolean A00;
    public final 09n A01;
    public final M25 A02;
    public final M23 A03;

    public C5236MkG(fum fumVar) {
        09n r0 = 09n.A00();
        csz.A0a(r0);
        this.A01 = r0;
        C5970MyX c5970MyX = new C5970MyX();
        c5970MyX.A00 = fumVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = new M25(new 0Jq[]{c5970MyX});
        C5971MyY c5971MyY = new C5971MyY();
        c5971MyY.A00 = fumVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = new M23(new 0Jq[]{c5971MyY});
    }

    public static C5236MkG A00(Object obj, int i) {
        return new C5236MkG(new NKM(obj, i));
    }

    public static final void A01(BroadcastReceiver broadcastReceiver, Context context) {
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (IllegalArgumentException e) {
            0sS.A0I("MediaDownloadBroadcastReceiver", "Receiver was not registered", e);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0026 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void A02(android.content.Context r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L29
            boolean r0 = r4.A00     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L29
            r3 = 0
            X.M25 r2 = r4.A02     // Catch: java.lang.RuntimeException -> L1b java.lang.Throwable -> L26
            X.0iV.A03(r5, r2)     // Catch: java.lang.RuntimeException -> L1b java.lang.Throwable -> L26
            X.M23 r0 = r4.A03     // Catch: java.lang.RuntimeException -> L17 java.lang.Throwable -> L26
            boolean r3 = X.0iV.A03(r5, r0)     // Catch: java.lang.RuntimeException -> L17 java.lang.Throwable -> L26
            r0 = 1
            r4.A00 = r0     // Catch: java.lang.RuntimeException -> L17 java.lang.Throwable -> L26
            goto L29
        L17:
            r1 = move-exception
            if (r3 == 0) goto L22
            goto L1d
        L1b:
            r1 = move-exception
            goto L25
        L1d:
            X.M23 r0 = r4.A03     // Catch: java.lang.Throwable -> L26
            A01(r0, r5)     // Catch: java.lang.Throwable -> L26
        L22:
            A01(r2, r5)     // Catch: java.lang.Throwable -> L26
        L25:
            throw r1     // Catch: java.lang.Throwable -> L26
        L26:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L26
            throw r0
        L29:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5236MkG.A02(android.content.Context):void");
    }

    public final synchronized void A03(Context context) {
        if (context != null) {
            if (this.A00) {
                this.A00 = false;
                try {
                    A01(this.A02, context);
                    A01(this.A03, context);
                } catch (Throwable th) {
                    A01(this.A03, context);
                    throw th;
                }
            }
        }
    }
}
