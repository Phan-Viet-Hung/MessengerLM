package X;

import app.hushmessenger.extension.TonePalette;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHr extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHr(WeakReference weakReference, 5Bx r3) {
        super(2, r3);
        this.$t = 7;
        this.A03 = weakReference;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        switch (this.$t) {
            case 0:
                obj3 = this.A01;
                obj4 = this.A03;
                obj2 = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                return new NHr(this.A03, this.A02, r11, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A03;
                obj2 = this.A02;
                obj3 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A03;
                i = 3;
                break;
            case 4:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A03;
                i = 4;
                break;
            case 5:
                obj4 = this.A03;
                obj2 = this.A02;
                obj3 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A03;
                i = 6;
                break;
            case 7:
                NHr nHr = new NHr((WeakReference) this.A03, r11);
                nHr.A01 = obj;
                return nHr;
            case 8:
                return new NHr(this.A03, this.A02, r11, 8);
            default:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A03;
                i = 9;
                break;
        }
        return new NHr(obj4, obj2, obj3, r11, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:115:0x028a  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0308 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x03fd A[PHI: r3
      0x03fd: PHI (r3v20 X.1HI) = (r3v0 X.1HI), (r3v21 X.1HI) binds: [B:168:0x03fb, B:135:0x0306] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0323, code lost:
    
        if (r0 == r2) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03fb, code lost:
    
        if (r4 == r3) goto L169;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws X.0S4, X.0Up {
        /*
            Method dump skipped, instruction units count: 1050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NHr.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHr(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHr(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A03 = obj;
        this.A02 = obj2;
    }
}
