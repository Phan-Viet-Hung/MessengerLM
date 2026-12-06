package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6583NNg extends Vuw implements Function1 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6583NNg(2Vu r2, 2Vu r3, C3476Ltg c3476Ltg, float f, float f2, float f3, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A00 = f;
        this.A02 = f2;
        this.A01 = f3;
        this.A03 = i;
        this.A06 = c3476Ltg;
        this.A04 = r2;
        this.A05 = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.$t;
        float fA02 = 18k.A02(obj);
        2Vu r1 = (2Vu) this.A04;
        C6612NOj.A04(r1, Float.valueOf(((fA02 - this.A00) - this.A02) + this.A01));
        float fA00 = Dhg.A00(AbstractC1602L6v.A0z(r1).floatValue() + AbstractC1602L6v.A0z((2Vu) this.A05).intValue(), this.A03);
        C3476Ltg c3476Ltg = (C3476Ltg) this.A06;
        (i != 0 ? c3476Ltg.A09 : c3476Ltg.A0A).invoke(Float.valueOf(fA00), 001.A0M());
        return Unit.INSTANCE;
    }
}
