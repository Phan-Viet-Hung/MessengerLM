package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf2 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf2(Object obj, Object obj2, String str, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A02 = obj2;
        this.A04 = str;
        this.A03 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        int i;
        Object obj5;
        String str2;
        Object obj6;
        int i2;
        switch (this.$t) {
            case 0:
                obj5 = this.A02;
                str2 = this.A04;
                obj6 = this.A03;
                i2 = 0;
                return new Kf2(obj6, obj5, str2, r12, i2);
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A03;
                str = this.A04;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A03;
                str = this.A04;
                obj2 = this.A02;
                obj3 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A02;
                obj4 = this.A03;
                obj3 = this.A01;
                str = this.A04;
                i = 3;
                break;
            case 4:
                Kf2 kf2 = new Kf2((InterfaceC6707NSb) this.A03, this.A04, r12);
                kf2.A01 = obj;
                return kf2;
            case 5:
                return new Kf2((JEi) this.A01, (InterfaceC6707NSb) this.A03, this.A04, r12);
            case 6:
                obj2 = this.A02;
                obj4 = this.A03;
                str = this.A04;
                obj3 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A03;
                str = this.A04;
                i = 7;
                break;
            default:
                obj5 = this.A02;
                str2 = this.A04;
                obj6 = this.A03;
                i2 = 8;
                return new Kf2(obj6, obj5, str2, r12, i2);
        }
        return new Kf2(obj4, obj3, obj2, str, r12, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:102:0x02aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x0321 A[PHI: r6
      0x0321: PHI (r6v9 java.lang.Object) = (r6v1 java.lang.Object), (r6v10 java.lang.Object) binds: [B:124:0x031f, B:101:0x02a8] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x031f, code lost:
    
        if (r4.A7d(r2, r3, r20) == r6) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws X.0Up {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kf2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf2(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A03 = obj;
        this.A04 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf2(JEi jEi, InterfaceC6707NSb interfaceC6707NSb, String str, 5Bx r5) {
        super(2, r5);
        this.$t = 5;
        this.A04 = str;
        this.A01 = jEi;
        this.A03 = interfaceC6707NSb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf2(InterfaceC6707NSb interfaceC6707NSb, String str, 5Bx r4) {
        super(2, r4);
        this.$t = 4;
        this.A03 = interfaceC6707NSb;
        this.A04 = str;
    }
}
