package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfB extends Vuz implements Function3 {
    public final int $t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfB(int i, 5Bx r3) {
        super(3, r3);
        this.$t = i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0004. Please report as an issue. */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i;
        int i2;
        KfB kfB;
        5Bx r6 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                i2 = 0;
                kfB = new KfB(i2, r6);
                kfB.A01 = obj;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i2 = 1;
                kfB = new KfB(i2, r6);
                kfB.A01 = obj;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A01;
                i = 2;
                kfB = new KfB(obj4, r6, i);
                break;
            default:
                obj4 = this.A01;
                i = 3;
                kfB = new KfB(obj4, r6, i);
                break;
        }
        return kfB.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    public final Object invokeSuspend(Object obj) {
        Sen sen;
        1HI r4;
        int i;
        IrL irL;
        switch (this.$t) {
            case 0:
                sen = (Sen) this.A01;
                r4 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    String strA00 = AbstractC1599L6s.A00(166);
                    irL = new IrL();
                    irL.A00 = strA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A01 = null;
                    this.A00 = i;
                    if (sen.emit(irL, this) == r4) {
                        return r4;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                sen = (Sen) this.A01;
                r4 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    irL = QJZ.A00;
                    this.A01 = null;
                    this.A00 = i;
                    if (sen.emit(irL, this) == r4) {
                        return r4;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                Hw2 hw2 = (Hw2) this.A01;
                hw2.A0J = false;
                hw2.A0G = true;
                Hw2.A00(hw2);
                return Unit.INSTANCE;
            default:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                ea3 ea3Var = (ea3) this.A01;
                ea3.A00(ea3Var, "AdaptableFlow_onCompletion", new ctT(ea3Var, 56));
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfB(Object obj, 5Bx r3, int i) {
        super(3, r3);
        this.$t = i;
        this.A01 = obj;
    }
}
