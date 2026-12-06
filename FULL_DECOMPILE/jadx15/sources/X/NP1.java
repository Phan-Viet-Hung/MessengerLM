package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP1 extends Vuw implements fum {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP1(Drawable drawable, 1Rt r3, MKX mkx, C3507LuB c3507LuB, int i, long j) {
        super(2);
        this.$t = i;
        this.A03 = mkx;
        this.A01 = r3;
        this.A04 = c3507LuB;
        this.A00 = j;
        this.A02 = drawable;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                8em r4 = (8em) obj;
                1xS r1 = (1xS) obj2;
                boolean zA1Q = 18m.A1Q(r4, r1);
                C5160Mhz c5160Mhz = (C5160Mhz) r1.A01;
                M58 m58 = (M58) ((MKX) this.A03);
                C4447MPw c4447MPw = m58.A00;
                String str = c4447MPw.A06;
                int i = r1.A00;
                int iOrdinal = c4447MPw.A01.ordinal();
                return C3507LuB.A03((Drawable) this.A02, r4, (iOrdinal == zA1Q || iOrdinal == 3 || iOrdinal == 4) ? (1Rt) this.A01 : 1Rt.A02, Fv3.A0T(), (C3507LuB) this.A04, c5160Mhz, m58.A00.A01, str, i, this.A00, false);
            case TonePalette.NEUTRAL /* 1 */:
                8em r5 = (8em) obj;
                1xS r2 = (1xS) obj2;
                boolean zA1S = 18m.A1S(r5, r2);
                C5160Mhz c5160Mhz2 = (C5160Mhz) r2.A01;
                M58 m59 = (M58) ((MKX) this.A03);
                C4447MPw c4447MPw2 = m59.A00;
                String str2 = c4447MPw2.A06;
                int i2 = r2.A00;
                int iOrdinal2 = c4447MPw2.A01.ordinal();
                return C3507LuB.A03((Drawable) this.A02, r5, (iOrdinal2 == zA1S || iOrdinal2 == 3 || iOrdinal2 == 4) ? (1Rt) this.A01 : 1Rt.A02, Fv3.A0T(), (C3507LuB) this.A04, c5160Mhz2, m59.A00.A01, str2, i2, this.A00, zA1S);
            default:
                return null;
        }
    }
}
