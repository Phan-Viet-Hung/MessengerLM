package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0596Kln extends Vuw implements Function1 {
    public final int $t;
    public final boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0596Kln(boolean z, int i) {
        super(1);
        this.$t = i;
        this.A00 = z;
    }

    public static void A00(2Vu r1, int i, boolean z) {
        r1.A04(new C0596Kln(z, i));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                z = !this.A00;
                break;
            case 8:
                return this.A00 ? JE8.A04 : JE8.A02;
            default:
                z = this.A00;
                break;
        }
        return Boolean.valueOf(z);
    }
}
