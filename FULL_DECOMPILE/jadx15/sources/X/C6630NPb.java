package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.NPb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6630NPb extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6630NPb(Object obj, Object obj2, int i) {
        super(3);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                C1684LAa c1684LAa = (C1684LAa) obj2;
                boolean zA1V = 001.A1V(obj3);
                csz.A0n(obj);
                csz.A0o(c1684LAa);
                c1684LAa.setLayoutDirection(zA1V ? 1 : 0);
                C3667Lwn c3667Lwn = (C3667Lwn) this.A01;
                int i = c3667Lwn.A01;
                int i2 = c3667Lwn.A02;
                2Gk r2 = (2Gk) this.A00;
                float fA00 = Fv3.A00(r2, c3667Lwn.A07);
                float fA01 = Fv3.A00(r2, c3667Lwn.A05);
                int i3 = c3667Lwn.A04;
                float f = c3667Lwn.A00;
                int i4 = c3667Lwn.A03;
                c1684LAa.A05.setColor(i);
                c1684LAa.A06.setColor(i2);
                c1684LAa.A02 = fA00;
                c1684LAa.A00 = fA01;
                c1684LAa.A04 = i3;
                c1684LAa.A01 = f;
                c1684LAa.A03 = i4;
                C4352MLz c4352MLz = c3667Lwn.A08;
                if (c4352MLz != null) {
                    c4352MLz.A01 = c1684LAa;
                }
                return C6569NMr.A01(c1684LAa, c3667Lwn, 27);
            case TonePalette.NEUTRAL /* 1 */:
                ((1X3) this.A00).invoke(this.A01, Integer.valueOf(001.A00(obj)), Integer.valueOf(001.A00(obj2)), obj3);
                return Unit.INSTANCE;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                long jA04 = 001.A04(obj3);
                18n.A19(str, str2);
                2Gk r7 = (2Gk) this.A01;
                Uvi uvi = (Uvi) this.A00;
                return 2ZT.A0K(r7, new Object[]{uvi.A05(str), uvi.A05(str2), Mm1.A00.A03(r7.A0D.A0B, jA04)}, 2132019086);
        }
    }
}
