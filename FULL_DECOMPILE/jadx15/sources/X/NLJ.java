package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLJ extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLJ(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i2;
        this.A02 = obj2;
        this.A04 = obj3;
        this.A00 = i;
        this.A01 = obj;
        this.A03 = obj4;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Function1 function1;
        switch (this.$t) {
            case 0:
                Function1 function2 = (Function1) this.A02;
                Object objValueOf = Integer.valueOf(this.A00);
                if (18n.A1W(objValueOf, function2)) {
                    function1 = (Function1) this.A01;
                    objValueOf = this.A03;
                } else {
                    function1 = (Function1) this.A04;
                }
                function1.invoke(objValueOf);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1xf r1 = (1xf) this.A01;
                if (r1.element) {
                    r1.element = false;
                    if (!((1xf) this.A03).element) {
                        XIo.A00((XIo) this.A04, this.A00 + 1);
                    } else {
                        ((1xf) this.A02).element = true;
                    }
                }
                break;
            default:
                boolean z = ((69K) this.A02).A05;
                boolean z2 = !z;
                if (!z) {
                    5lx r0 = C3634LwG.A05;
                }
                C6607NOe.A03((2Vu) this.A01, 39);
                InterfaceC7028Nbx interfaceC7028Nbx = (InterfaceC7028Nbx) this.A03;
                if (interfaceC7028Nbx != null) {
                    C6406NEe c6406NEe = (C6406NEe) interfaceC7028Nbx;
                    C5280Ml7 c5280Ml7A00 = C6406NEe.A00(c6406NEe);
                    AZ7 az7 = c6406NEe.A01.A01;
                    csz.A0n(az7);
                    C5280Ml7.A02(c5280Ml7A00, az7, new NOI(z2, 15));
                    if (z2) {
                        Gq7 gq7 = c6406NEe.A02;
                        2QH r2 = Gq7.A0g;
                        gq7.A0H.Ecz(((4w8) az7).A08);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
