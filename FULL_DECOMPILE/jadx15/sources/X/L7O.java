package X;

import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7O implements 5dU {
    public final /* synthetic */ QKI A00;
    public final /* synthetic */ 1PX A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ Function3 A03;

    public L7O(QKI qki, 1PX r2, Object obj, Function3 function3) {
        this.A02 = obj;
        this.A01 = r2;
        this.A00 = qki;
        this.A03 = function3;
    }

    public final void FF7(1PX r5) {
        1Pm.A00();
        Object obj = this.A02;
        Object obj2 = this.A01.A00;
        QKI qki = this.A00;
        if (qki != null) {
            this.A03.invoke(qki, obj, obj2);
        }
    }
}
