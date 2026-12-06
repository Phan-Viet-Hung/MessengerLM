package X;

import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0571Kko extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0571Kko(String str, Object obj, int i) {
        super(0);
        this.$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                String str = this.A01;
                KdQ kdQ = (KdQ) this.A00;
                if (!str.equals(kdQ.A01) && !"".equals(kdQ.A01)) {
                    kdQ.A06 = false;
                    kdQ.A01 = "";
                    1G9.A07(new Hth(kdQ, (5Bx) null, 59), kdQ);
                }
                if (!kdQ.A06) {
                    0Iz r5 = 1Nf.A01(kdQ.A00);
                    long j = Long.parseLong(str);
                    String strA00 = ANQ.A00(39);
                    Gxr.A00(r5, ANQ.A00(1045), strA00, strA00, (java.util.Map) null, j);
                    kdQ.A01 = str;
                    kdQ.A06 = true;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((2dt) 19I.A0F(((7pW) this.A00).A02)).A03(this.A01);
                break;
            default:
                Hss hss = (Hss) this.A00;
                hss.A01.flowEndCancel(hss.A00, this.A01);
                hss.A00 = 0L;
                break;
        }
        return Unit.INSTANCE;
    }
}
