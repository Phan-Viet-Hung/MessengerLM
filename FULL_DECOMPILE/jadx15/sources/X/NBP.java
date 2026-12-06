package X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBP implements Runnable {
    public static final String __redex_internal_original_name = "BasicDateTimeFormat$registerTimeZoneChangeReceiverOn$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 2qc A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Locale A03;

    @NeverInline
    public NBP(Context context, 2qc r2, String str, Locale locale) {
        this.A01 = r2;
        this.A03 = locale;
        this.A00 = context;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2qc r4 = this.A01;
        Locale locale = this.A03;
        Context context = this.A00;
        2qc.A00(context, r4, locale);
        if (csz.areEqual(TimeZone.getDefault().getID(), this.A02)) {
            return;
        }
        001.A07().post(new RunnableC6324NAz(context, r4, locale));
    }
}
