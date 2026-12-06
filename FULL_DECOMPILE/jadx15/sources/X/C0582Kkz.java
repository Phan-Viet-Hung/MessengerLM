package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kkz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0582Kkz extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0582Kkz(Object obj, int i, int i2, boolean z, boolean z2) {
        super(0);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = z;
        this.A03 = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$t != 0) {
            ((fC0) this.A01).A01.Ejy(this.A00, this.A03, this.A02);
        } else {
            HtJ htJ = (HtJ) this.A01;
            int i = this.A00;
            boolean z = this.A02;
            boolean z2 = this.A03;
            Jrb jrb = htJ.A0P;
            synchronized (jrb) {
                if (i == jrb.A00) {
                    if (jrb.A01) {
                        jrb.A02 = true;
                    } else {
                        jrb.A01 = true;
                        HtJ.A06(htJ, i, z, z2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
