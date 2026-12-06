package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN3 extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final int A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NN3(int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        switch (i3) {
            case 0:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
                this.A00 = i;
                this.A01 = i2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            default:
                this.A01 = i;
                this.A00 = i2;
                break;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        switch (this.$t) {
            case 0:
                java.util.Map map = (java.util.Map) obj;
                csz.A0n(map);
                map.put("event", "UnableToRaise");
                map.put(18j.A00(962), String.valueOf(this.A00));
                map.put("targetThreadPriority", String.valueOf(this.A01));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                69K r9 = (69K) obj;
                csz.A0q(r9, 0);
                java.util.Map mapA0K = r9.A04;
                Integer numValueOf = Integer.valueOf(this.A01);
                if (!mapA0K.containsKey(numValueOf)) {
                    mapA0K = 4NS.A0K(mapA0K, 4HX.A0v(numValueOf, this.A00));
                }
                Integer num = r9.A01;
                boolean z = r9.A06;
                String str = r9.A03;
                csz.A0n(mapA0K);
                return new 69K(numValueOf, (Integer) null, num, str, mapA0K, false, z);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((Number) obj).longValue();
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                if (qPLInstance != null) {
                    qPLInstance.markerAnnotate(554569275, this.A00, "thread_type", String.valueOf(this.A01));
                }
                break;
            case 3:
                Dhg.A1I(obj);
                i = this.A00;
                return Integer.valueOf(i * this.A01);
            default:
                Dhg.A1I(obj);
                i = -this.A00;
                return Integer.valueOf(i * this.A01);
        }
        return Unit.INSTANCE;
    }
}
