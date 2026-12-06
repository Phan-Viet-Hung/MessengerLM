package X;

import app.hushmessenger.extension.TonePalette;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6523NKx extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final boolean A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6523NKx(Object obj, int i, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        this.A02 = z;
        this.A01 = z2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        switch (this.$t) {
            case 0:
                if (this.A02 && !this.A01) {
                    C2986Llm c2986Llm = (C2986Llm) this.A00;
                    emx emxVar = c2986Llm.A00;
                    Integer num = 0Rv.A00;
                    CardDetails cardDetails = c2986Llm.A01;
                    e9u.A00(emxVar, cardDetails.A06, cardDetails.A03, num, num, cardDetails.A0C);
                }
                return null;
            case TonePalette.NEUTRAL /* 1 */:
                RGf rGf = (RGf) this.A00;
                if (rGf == null) {
                    return null;
                }
                EnumC4066MAl enumC4066MAl = EnumC4066MAl.VOICE;
                if (!this.A02) {
                    enumC4066MAl = null;
                }
                rGf.A00(18r.A0L(new EnumC4066MAl[]{enumC4066MAl, this.A01 ? EnumC4066MAl.GIF : null}));
                return C1617L7k.A00(rGf, 39);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!this.A01 && this.A02) {
                    L82.A02((2Vu) this.A00, 8);
                }
                return null;
            default:
                boolean z = this.A01;
                if (this.A02) {
                    i = 150;
                } else {
                    i = 128;
                    if (z) {
                        i = 160;
                    }
                }
                return Integer.valueOf(i);
        }
    }
}
