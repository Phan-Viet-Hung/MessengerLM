package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.base.Optional;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN9 extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN9(Object obj, String str, int i, long j) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a9  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        java.util.Map map;
        String str;
        boolean z;
        boolean z2;
        String strA0h;
        switch (this.$t) {
            case 0:
                boolean zA1V = 001.A1V(obj);
                Uvq uvq = (Uvq) this.A01;
                uvq.A02.post(new VVA(uvq, this.A02, this.A00, zA1V));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                0dB r3 = (0dB) obj;
                r3.A0F("event", this.A02);
                r3.A0E("post_id", Long.valueOf(this.A00));
                r3.A0B(6WK.A01, "compose_type");
                MontageCard montageCard = (MontageCard) this.A01;
                r3.A0D("was_detected_as_ai_generated", Boolean.valueOf(montageCard.A0W));
                r3.A0D(Yor.A00(188), Boolean.valueOf(montageCard.A0X));
                Integer num = montageCard.A0H;
                if (num != null) {
                    strA0h = 001.A0h(num, YsM.A00);
                    if (strA0h == null) {
                        strA0h = "UNKNOWN";
                    }
                } else {
                    strA0h = null;
                }
                r3.A0F("gen_ai_detected_transparency_type", strA0h);
                return r3;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str2 = (String) obj;
                XNk xNk = (XNk) this.A01;
                String str3 = this.A02;
                long j = this.A00;
                if (str2 != null) {
                    z2 = str2.startsWith("15104");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                csz.A0n(str3);
                xNk.A00.computeIfPresent(str3, new VXT(j, z2, jCurrentTimeMillis));
                break;
            case 3:
                boolean zA1V2 = 001.A1V(obj);
                6FY r5 = (6FY) this.A01;
                if (zA1V2) {
                    str = this.A02;
                    z = true;
                } else {
                    long j2 = this.A00;
                    str = this.A02;
                    78X r1 = (78X) ((Optional) r5.A0A.getValue()).orNull();
                    if (r1 != null) {
                        r1.AUs(String.valueOf(j2));
                    }
                    z = false;
                }
                6FY.A01(r5, str, z);
                break;
            case 4:
                MC2 mc2 = (MC2) obj;
                csz.A0n(mc2);
                C5280Ml7 c5280Ml7 = (C5280Ml7) this.A01;
                AtomicLong atomicLong = C5280Ml7.A04;
                5Bo r6 = (5Bo) c5280Ml7.A02.A02.get();
                if (r6 != null && (map = r6.A04) != null) {
                    String str4 = this.A02;
                    C2392LbF c2392LbF = (C2392LbF) map.get(str4);
                    if (c2392LbF != null) {
                        long j3 = c2392LbF.A00;
                        long j4 = this.A00;
                        if (j3 == j4) {
                            5db r2 = c5280Ml7.A01;
                            C2392LbF c2392LbF2 = new C2392LbF();
                            c2392LbF2.A00 = j4;
                            c2392LbF2.A01 = mc2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            java.util.Map mapA0o = Dhh.A0o(str4, c2392LbF2, map);
                            r2.A00(5Bo.A00(r6.A01, r6.A02, r6.A03, r6.A05, mapA0o, r6.A00));
                        }
                    }
                }
                c5280Ml7.A03.invoke(this.A02, mc2);
                break;
            default:
                Tuv tuv = (Tuv) obj;
                csz.A0n(tuv);
                long j5 = this.A00;
                String str5 = this.A02;
                Long l = (Long) this.A01;
                csz.A0f(str5);
                UIV uiv = new UIV();
                uiv.A01 = tuv;
                uiv.A00 = j5;
                uiv.A03 = str5;
                uiv.A02 = l;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return uiv;
        }
        return Unit.INSTANCE;
    }
}
