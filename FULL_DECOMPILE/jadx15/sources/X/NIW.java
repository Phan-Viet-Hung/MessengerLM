package X;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NIW extends ct3 implements Function0 {
    public static final NIW A00 = new NIW();

    public NIW() {
        super(0, SystemClock.class, "uptimeMillis", 4HV.A00(403), 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        return Long.valueOf(SystemClock.uptimeMillis());
    }
}
