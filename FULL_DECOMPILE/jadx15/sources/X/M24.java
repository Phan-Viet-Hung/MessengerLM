package X;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M24 extends 0Ga {
    public Function0 A00;

    public void onReceive(Context context, Intent intent) {
        int iA01 = 05s.A01(951221706);
        csz.A0n(context);
        csz.A0o(intent);
        if (0SF.A0b(context.getPackageName(), ".NME_SUB_SUCCESS").equals(intent.getAction())) {
            this.A00.invoke();
        }
        05s.A0D(704350300, iA01, intent);
    }
}
