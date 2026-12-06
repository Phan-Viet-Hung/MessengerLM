package X;

import android.graphics.Typeface;
import app.hushmessenger.extension.TonePalette;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNV extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNV(Object obj, Object obj2, Object obj3, int i, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.A05 = obj2;
        this.A01 = i;
        this.A04 = obj;
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c0  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        int i;
        boolean z2;
        switch (this.$t) {
            case 0:
                int[] iArrA01 = AbstractC5202Mje.A01((Typeface) this.A04, (1kA) this.A05, this.A01);
                int i2 = iArrA01[2];
                int i3 = this.A02 - iArrA01[1];
                int i4 = this.A00 - i2;
                3DF r1 = (3DF) this.A03;
                r1.A1d(2J8.A09, i3);
                r1.A1d(2J8.A03, i4);
                return r1;
            case TonePalette.NEUTRAL /* 1 */:
                2J3 r3 = (2J3) obj;
                csz.A0q(r3, 0);
                2IP r2 = Fv8.A0a(4HX.A0L(Fv3.A0T(), this.A02), false);
                List list = r3.A01;
                Fv4.A1E(r2, r3, "caption_deck_base", list);
                List<MO9> list2 = (List) this.A04;
                List list3 = (List) this.A03;
                C2875Ljz c2875Ljz = (C2875Ljz) this.A05;
                int i5 = this.A00;
                int i6 = this.A01;
                for (MO9 mo9 : list2) {
                    Iterator it = list3.iterator();
                    int i7 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i7 = -1;
                        } else if (!csz.areEqual(((MO9) it.next()).A01.A01, mo9.A01.A01)) {
                            i7++;
                        }
                    }
                    MO9 mo10 = (MO9) QJb.A13(list3, i7);
                    boolean zA1T = 001.A1T(mo10);
                    if (i7 >= 0) {
                        z = i7 == 18k.A0C(list3);
                    }
                    if (mo10 != null) {
                        i = mo10.A00;
                        z2 = mo10.A02;
                    } else {
                        i = mo9.A00;
                        z2 = mo9.A02;
                    }
                    C4414MOp c4414MOp = c2875Ljz.A01;
                    MPK mpk = mo9.A01;
                    MQA mqaA00 = AbstractC5272Mky.A00(c4414MOp, mpk.A00);
                    float f = c4414MOp.A00;
                    boolean z3 = c2875Ljz.A03;
                    csz.A0i(mqaA00);
                    C3124Lo0 c3124Lo0 = new C3124Lo0();
                    c3124Lo0.A05 = mo9;
                    c3124Lo0.A08 = zA1T;
                    c3124Lo0.A07 = z;
                    c3124Lo0.A03 = i;
                    c3124Lo0.A06 = z2;
                    c3124Lo0.A04 = mqaA00;
                    c3124Lo0.A00 = f;
                    c3124Lo0.A09 = z3;
                    c3124Lo0.A01 = i5;
                    c3124Lo0.A02 = i6;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Fv4.A1E(c3124Lo0, r3, 0SF.A0b("caption_deck_item_", mpk.A01), list);
                }
                break;
            default:
                2J3 r4 = (2J3) obj;
                csz.A0n(r4);
                1Rt r8 = AbstractC1600L6t.A0S();
                long jA07 = ANS.A07();
                1Rt r0 = 2QL.A0L(r8, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07));
                int i8 = this.A02;
                Fv4.A1E(new 2IM(20Y.A0c(4HX.A0L(r0, i8), true), (2JS) null, (2JR) null, new NNV(this.A04, this.A05, this.A03, this.A01, i8, this.A00, 1)), r4, (String) null, r4.A01);
                break;
        }
        return Unit.INSTANCE;
    }
}
