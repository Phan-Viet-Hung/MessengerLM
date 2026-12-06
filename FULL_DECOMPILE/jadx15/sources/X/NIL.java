package X;

import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIL extends Vuz implements Function3 {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIL(2Vu r2, 5Bx r3) {
        super(3, r3);
        this.$t = 20;
        this.A01 = r2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        int i;
        NIL nil;
        Object obj4;
        int i2;
        Object obj5;
        int i3;
        5Bx r6 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                i = 0;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case TonePalette.NEUTRAL /* 1 */:
                obj4 = this.A02;
                i2 = 1;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A02;
                i2 = 2;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 3:
                obj4 = this.A02;
                i2 = 3;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 4:
                obj4 = this.A02;
                i2 = 4;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 5:
                obj4 = this.A02;
                i2 = 5;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 6:
                obj4 = this.A02;
                i2 = 6;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 7:
                obj4 = this.A02;
                i2 = 7;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 8:
                i = 8;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 9:
                i = 9;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 10:
                i = 10;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 11:
                i = 11;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 12:
                i = 12;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 13:
                i = 13;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 14:
                obj4 = this.A02;
                i2 = 14;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 15:
                i = 15;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 16:
                i = 16;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 17:
                i = 17;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 18:
                i = 18;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 19:
                obj4 = this.A02;
                i2 = 19;
                nil = new NIL(obj4, r6, i2);
                nil.A01 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 20:
                nil = new NIL((2Vu) this.A01, r6);
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 21:
                i = 21;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 22:
                i = 22;
                nil = new NIL(i, r6);
                nil.A01 = obj;
                nil.A02 = obj2;
                return nil.invokeSuspend(Unit.INSTANCE);
            case 23:
                obj5 = this.A02;
                i3 = 23;
                NIL nil2 = new NIL(obj5, r6, i3);
                nil2.A01 = obj2;
                nil2.invokeSuspend(Unit.INSTANCE);
                throw 0S4.createAndThrow();
            default:
                obj5 = this.A02;
                i3 = 24;
                NIL nil3 = new NIL(obj5, r6, i3);
                nil3.A01 = obj2;
                nil3.invokeSuspend(Unit.INSTANCE);
                throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:131:0x0236 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x0249 A[PHI: r2
      0x0249: PHI (r2v13 boolean) = (r2v12 boolean), (r2v15 boolean) binds: [B:125:0x021c, B:112:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:147:0x0262  */
    /* JADX WARN: Code duplicated, block: B:150:0x0268  */
    /* JADX WARN: Code duplicated, block: B:181:0x0316  */
    /* JADX WARN: Code duplicated, block: B:192:0x034f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0478  */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0475, code lost:
    
        if (r0 == r3) goto L236;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIL.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NIL(int i, 5Bx r3) {
        super(3, r3);
        this.$t = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIL(Object obj, 5Bx r3, int i) {
        super(3, r3);
        this.$t = i;
        this.A02 = obj;
    }
}
