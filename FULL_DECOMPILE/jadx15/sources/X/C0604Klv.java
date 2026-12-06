package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0604Klv extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0604Klv(Object obj, int i, int i2, long j) {
        super(1);
        this.$t = i2;
        this.A01 = j;
        this.A00 = i;
        this.A02 = obj;
    }

    public static void A00(0dB r3, C0604Klv c0604Klv) {
        r3.A0E("limit", Long.valueOf(c0604Klv.A01));
        int i = c0604Klv.A00;
        if (i == Integer.MIN_VALUE) {
            r3.A0F("limit_type", (String) null);
        } else {
            r3.A00.A8A("limit_type", Integer.valueOf(i));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        0dB r7;
        5iX r1;
        switch (this.$t) {
            case 4:
                r7 = (0dB) obj;
                A00(r7, this);
                r1 = 4Sn.A00((ThreadKey) this.A02);
                break;
            case 5:
                if (!001.A1V(obj) && (i = this.A00) > 1) {
                    7LI r3 = (7LI) this.A02;
                    long j = this.A01;
                    if (7LI.A0F(r3, j)) {
                        7LI.A05(r3, i - 1, j);
                    }
                }
                return Unit.INSTANCE;
            default:
                r7 = (0dB) obj;
                A00(r7, this);
                r1 = H01.A00((ThreadKey) this.A02);
                break;
        }
        r7.A0B(r1, "thread_type");
        return r7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0604Klv(ThreadKey threadKey, int i, long j) {
        super(1);
        this.$t = i;
        this.A01 = j;
        this.A00 = 4;
        this.A02 = threadKey;
    }
}
