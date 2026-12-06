package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdA implements Callable {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KdA(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        boolean z;
        switch (this.$t) {
            case 0:
                long j = ((JQA) this.A01).A00;
                8Bb r3 = (8Bb) this.A02;
                if (j == r3.A0F) {
                    8DE r0 = 8Bb.A01(r3);
                    boolean zA08 = false;
                    try {
                        zA08 = 8DF.A08(r0.A00, (8DD) this.A00);
                    } catch (RuntimeException e) {
                        0sS.A0H(7Bq.A00(166), "Failed to push dynamic shortcut", e);
                    }
                    z = zA08;
                    break;
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL /* 1 */:
                return ((2Su) 1DJ.A06((InterfaceC6707NSb) this.A00, 65595)).A06((7bS) this.A01);
            default:
                Future future = (Future) this.A00;
                Future future2 = (Future) this.A01;
                try {
                    Iq1 iq1 = (Iq1) 1JE.A0D(future);
                    ThreadKey threadKey = (ThreadKey) 1JE.A0D(future2);
                    Boolean boolValueOf = Boolean.valueOf(Hsi.A02(iq1));
                    if (threadKey == null) {
                        throw 001.A0Q(Nc0.A00(349));
                    }
                    threadKey.A16();
                    return ImmutableList.of(threadKey, boolValueOf);
                } catch (ExecutionException e2) {
                    throw new RuntimeException(e2.getCause());
                }
        }
    }
}
