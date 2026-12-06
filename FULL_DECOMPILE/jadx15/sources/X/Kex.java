package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kex extends Vuz implements fum {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kex(Object obj, 5Bx r3, int i, long j) {
        super(2, r3);
        this.$t = i;
        this.A01 = j;
        this.A02 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        long j;
        int i;
        Object obj2;
        int i2;
        long j2;
        Object obj3;
        int i3;
        switch (this.$t) {
            case 0:
                obj2 = this.A02;
                i2 = 0;
                Kex kex = new Kex(obj2, r11, i2);
                kex.A01 = 001.A04(obj);
                return kex;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A02;
                j2 = this.A01;
                i3 = 1;
                return new Kex(obj3, r11, i3, j2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new Kex(this.A02, r11, 2);
            case 3:
                obj2 = this.A02;
                i2 = 3;
                Kex kex2 = new Kex(obj2, r11, i2);
                kex2.A01 = 001.A04(obj);
                return kex2;
            case 4:
                obj3 = this.A02;
                j2 = this.A01;
                i3 = 4;
                return new Kex(obj3, r11, i3, j2);
            case 5:
                j = this.A01;
                i = 5;
                Kex kex3 = new Kex(r11, i, j);
                kex3.A02 = obj;
                return kex3;
            case 6:
                obj3 = this.A02;
                j2 = this.A01;
                i3 = 6;
                return new Kex(obj3, r11, i3, j2);
            case 7:
                j = this.A01;
                i = 7;
                Kex kex4 = new Kex(r11, i, j);
                kex4.A02 = obj;
                return kex4;
            case 8:
                obj3 = this.A02;
                j2 = this.A01;
                i3 = 8;
                return new Kex(obj3, r11, i3, j2);
            case 9:
                obj3 = this.A02;
                j2 = this.A01;
                i3 = 9;
                return new Kex(obj3, r11, i3, j2);
            case 10:
                j2 = this.A01;
                obj3 = this.A02;
                i3 = 10;
                return new Kex(obj3, r11, i3, j2);
            default:
                j2 = this.A01;
                obj3 = this.A02;
                i3 = 11;
                return new Kex(obj3, r11, i3, j2);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Kex kex;
        5Bx r2;
        switch (this.$t) {
            case 0:
            case 3:
                r2 = create(Long.valueOf(001.A04(obj)), (5Bx) obj2);
                kex = (Kex) r2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            default:
                r2 = 18k.A1C(obj2, obj, this);
                kex = (Kex) r2;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                kex = new Kex(this.A02, (5Bx) obj2, 2);
                break;
        }
        return kex.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:123:0x02e2 A[Catch: Exception -> 0x0342, TryCatch #2 {Exception -> 0x0342, blocks: (B:90:0x024c, B:94:0x0278, B:96:0x027c, B:98:0x027f, B:103:0x0293, B:105:0x029c, B:108:0x02a3, B:109:0x02a7, B:111:0x02ad, B:115:0x02c3, B:117:0x02c6, B:119:0x02d9, B:124:0x02ef, B:126:0x02f3, B:127:0x02f7, B:123:0x02e2, B:93:0x0275), top: B:165:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0175 A[PHI: r2
      0x0175: PHI (r2v45 java.lang.Object) = (r2v36 java.lang.Object), (r2v44 java.lang.Object), (r2v44 java.lang.Object), (r2v46 java.lang.Object) binds: [B:39:0x0165, B:14:0x002e, B:16:0x0034, B:42:0x0173] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0173, code lost:
    
        if (X.1yl.A01(r16, r3) == r2) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kex.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kex(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A02 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kex(5Bx r2, int i, long j) {
        super(2, r2);
        this.$t = i;
        this.A01 = j;
    }
}
