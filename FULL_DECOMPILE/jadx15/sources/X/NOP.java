package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOP extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOP(65P r2, C3637LwJ c3637LwJ, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A00 = i;
        this.A01 = r2;
        this.A02 = c3637LwJ;
        this.A03 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t != 0) {
            AoM aoMA00 = AoL.A00(C3637LwJ.A07);
            AbstractC4953MeN.A01(aoMA00, "gallery");
            AbstractC4953MeN.A00(aoMA00, this.A00);
            AbstractC5256Mki.A02(aoMA00, this.A01);
            C3637LwJ c3637LwJ = (C3637LwJ) this.A02;
            aoMA00.A05(c3637LwJ.A00);
            aoMA00.A03();
            c3637LwJ.A05.invoke(this.A03);
        } else {
            C1697LAn c1697LAn = (C1697LAn) obj;
            csz.A0n(c1697LAn);
            Object obj2 = this.A01;
            AbstractC5254Mkg.A03(c1697LAn, null, null, new C6553NMb(obj2, this.A02, this.A03, 21), new NOK(obj2, this.A00, 13));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOP(65P r2, C3402LsU c3402LsU, String str) {
        super(1);
        this.$t = 0;
        this.A01 = r2;
        this.A02 = c3402LsU;
        this.A03 = str;
        this.A00 = 2132028317;
    }
}
