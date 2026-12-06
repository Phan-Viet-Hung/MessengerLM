package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHe extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHe(Gvw gvw, String str, String str2, 5Bx r5) {
        super(2, r5);
        this.$t = 0;
        this.A02 = gvw;
        this.A04 = str;
        this.A03 = str2;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        Object obj2;
        Object obj3;
        String str;
        String str2;
        int i;
        switch (this.$t) {
            case 0:
                return new NHe((Gvw) this.A02, this.A04, this.A03, r12);
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                str2 = this.A03;
                str = this.A04;
                obj3 = this.A01;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A01;
                str2 = this.A03;
                str = this.A04;
                obj2 = this.A02;
                i = 2;
                break;
            case 3:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A04;
                str2 = this.A03;
                i = 3;
                break;
            case 4:
                obj3 = this.A01;
                obj2 = this.A02;
                str = this.A04;
                str2 = this.A03;
                i = 4;
                break;
            case 5:
                obj2 = this.A02;
                str2 = this.A03;
                str = this.A04;
                obj3 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A02;
                str2 = this.A03;
                str = this.A04;
                obj3 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A02;
                str2 = this.A03;
                str = this.A04;
                obj3 = this.A01;
                i = 7;
                break;
            case 8:
                obj3 = this.A01;
                str = this.A04;
                str2 = this.A03;
                obj2 = this.A02;
                i = 8;
                break;
            default:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A04;
                str2 = this.A03;
                i = 9;
                break;
        }
        return new NHe(obj3, obj2, str2, str, r12, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:53:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x01ae A[PHI: r4
      0x01ae: PHI (r4v25 java.lang.Object) = (r4v21 java.lang.Object), (r4v26 java.lang.Object) binds: [B:59:0x01ac, B:52:0x0182] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x023b  */
    /* JADX WARN: Code duplicated, block: B:92:0x026b A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01ac, code lost:
    
        if (X.1G9.A00(r33, r1, r12) == r4) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NHe.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHe(Object obj, Object obj2, String str, String str2, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = obj2;
    }
}
