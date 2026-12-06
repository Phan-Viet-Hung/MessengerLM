package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfC extends Vuz implements Function3 {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfC(Function1 function1, 5Bx r3) {
        super(3, r3);
        this.$t = 3;
        this.A01 = function1;
    }

    public static IoC A00(IoC ioC, HqW hqW) {
        Object objInvoke = hqW.invoke(ioC.A00);
        Object obj = ioC.A01;
        IoC ioC2 = new IoC();
        ioC2.A00 = objInvoke;
        ioC2.A01 = obj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ioC2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i;
        KfC kfC;
        5Bx r6 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                obj4 = this.A03;
                i = 0;
                kfC = new KfC(obj4, r6, i);
                kfC.A01 = obj;
                kfC.A02 = obj2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj4 = this.A03;
                i = 1;
                kfC = new KfC(obj4, r6, i);
                kfC.A01 = obj;
                kfC.A02 = obj2;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A03;
                i = 2;
                kfC = new KfC(obj4, r6, i);
                kfC.A01 = obj;
                kfC.A02 = obj2;
                break;
            default:
                kfC = new KfC((Function1) this.A01, r6);
                kfC.A02 = obj;
                kfC.A03 = obj2;
                break;
        }
        return kfC.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0112, code lost:
    
        if (r4.emit(r1, r9) == r3) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws X.0Up {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.KfC.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfC(Object obj, 5Bx r3, int i) {
        super(3, r3);
        this.$t = i;
        this.A03 = obj;
    }
}
