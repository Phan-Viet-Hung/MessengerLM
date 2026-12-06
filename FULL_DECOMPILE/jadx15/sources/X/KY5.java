package X;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY5 implements 655 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ K35 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public KY5(K35 k35, String str, String str2, int i) {
        this.A01 = k35;
        this.A03 = str;
        this.A00 = i;
        this.A02 = str2;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        int i = this.A00;
        long[] jArr = K35.A03;
        boolean zA1J = 18m.A1J(i, 2);
        K35 k35 = this.A01;
        Integer num = th instanceof QNy ? 0Rv.A0C : 0Rv.A01;
        String str = this.A03;
        K35.A01(num, str, th, i, zA1J);
        if (zA1J) {
            ((ScheduledExecutorService) 18k.A0n(k35.A02)).schedule(new KcY(k35, this.A02, str, i), jArr[i - 1], TimeUnit.MILLISECONDS);
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Integer num;
        InterfaceC1356Kyp interfaceC1356Kyp;
        L3Z l3zCF6;
        63B r6 = (63B) obj;
        if (r6 == null || (interfaceC1356Kyp = (InterfaceC1356Kyp) r6.Cue()) == null || (l3zCF6 = interfaceC1356Kyp.CF6()) == null || !l3zCF6.Dph()) {
            num = 0Rv.A0N;
        } else if (l3zCF6.DBa()) {
            return;
        } else {
            num = 0Rv.A0Y;
        }
        K35.A01(num, this.A03, (Throwable) null, this.A00, false);
    }
}
