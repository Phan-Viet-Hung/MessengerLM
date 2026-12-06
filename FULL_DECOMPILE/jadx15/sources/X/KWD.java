package X;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWD implements 7Aa {
    public final JMQ A00;
    public final 5zU A01;

    @NeverInline
    public KWD(JMQ jmq) {
        csz.A0n(jmq);
        this.A00 = jmq;
        this.A01 = 1EX.A08();
    }

    public ListenableFuture Asb(Bundle bundle) {
        csz.A0n(bundle);
        5zU r3 = this.A01;
        return 4li.A02(1Eu.A00, new HqR(bundle, this, (5Bx) null, 79), r3);
    }

    public Scg BlH(Bundle bundle) {
        return new 1wR(new Kf7(this, null, 42));
    }

    public /* bridge */ /* synthetic */ void FU5(Object obj) {
    }

    public /* bridge */ /* synthetic */ void add(Object obj) {
        csz.A0n(obj);
        1G9.A07(new cBE(obj, this, (5Bx) null, 21), this.A01);
    }
}
