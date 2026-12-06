package X;

import android.content.Context;
import java.util.Locale;

/* JADX INFO: renamed from: X.NAz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6324NAz implements Runnable {
    public static final String __redex_internal_original_name = "BasicDateTimeFormat$registerTimeZoneChangeReceiverOn$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 2qc A01;
    public final /* synthetic */ Locale A02;

    public RunnableC6324NAz(Context context, 2qc r2, Locale locale) {
        this.A01 = r2;
        this.A02 = locale;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00 = new 2qd(this.A00, this.A02);
    }
}
