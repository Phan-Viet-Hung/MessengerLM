package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIO extends Vuz implements 1X3 {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIO(Object obj, 5Bx r3, int i) {
        super(4, r3);
        this.$t = i;
        this.A04 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        5Bx r7;
        Object obj5;
        int i;
        switch (this.$t) {
            case 0:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 2;
                break;
            case 3:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 3;
                break;
            case 4:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 4;
                break;
            case 5:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 5;
                break;
            case 6:
                r7 = (5Bx) obj4;
                obj5 = this.A04;
                i = 6;
                break;
            default:
                return null;
        }
        NIO nio = new NIO(obj5, r7, i);
        nio.A01 = obj;
        nio.A02 = obj2;
        nio.A03 = obj3;
        return nio.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:80:0x0117  */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0339, code lost:
    
        if (r14 == r1) goto L162;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIO.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
