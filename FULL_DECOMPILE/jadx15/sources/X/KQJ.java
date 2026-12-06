package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQJ implements InterfaceC0758Kp9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Function0 A01;
    public final /* synthetic */ Function0 A02;

    public KQJ(Context context, Function0 function0, Function0 function1) {
        this.A02 = function0;
        this.A00 = context;
        this.A01 = function1;
    }

    @Override // X.InterfaceC0758Kp9
    public void EcH() {
        Context context = this.A00;
        csz.A0p(context);
        Context contextA08 = Dhg.A08(context);
        String strA0i = 18l.A0i(contextA08.getResources(), 2132040516);
        new 05q(contextA08).A00.areNotificationsEnabled();
        HqA.A14(contextA08, strA0i, 0);
        this.A01.invoke();
    }

    @Override // X.InterfaceC0758Kp9
    public void onSuccess() {
        this.A02.invoke();
    }
}
