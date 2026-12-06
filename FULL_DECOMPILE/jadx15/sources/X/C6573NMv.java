package X;

import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NMv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6573NMv extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C6573NMv(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                6wr r1 = (6wr) this.A00;
                synchronized (r1.A03) {
                    r1.A0I = false;
                    java.util.Map map = r1.A04;
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((0KP) it.next()).delete();
                    }
                    map.clear();
                    break;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1PM r5 = (1PM) obj;
                csz.A0n(r5);
                if (r5.A00 >= 100.0f) {
                    int i = r5.A04;
                    2Vu r2 = (2Vu) this.A00;
                    if (i != Fv7.A04(r2)) {
                        Fv3.A1R(r2, r5.A04);
                    }
                }
                break;
            default:
                C2412LbZ c2412LbZ = (C2412LbZ) obj;
                csz.A0n(c2412LbZ);
                ((fum) this.A00).invoke(c2412LbZ.A00, c2412LbZ.A01);
                break;
        }
        return Unit.INSTANCE;
    }
}
