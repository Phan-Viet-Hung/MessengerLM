package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NGg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6438NGg extends Vuz implements Function1 {
    public final int $t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6438NGg(Object obj, 5Bx r3, int i) {
        super(1, r3);
        this.$t = i;
        this.A01 = obj;
    }

    public final 5Bx create(5Bx r4) {
        int i;
        int i2 = this.$t;
        Object obj = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            default:
                i = 7;
                break;
        }
        return new C6438NGg(obj, r4, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        int i2 = this.$t;
        5Bx r4 = (5Bx) obj;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            default:
                i = 7;
                break;
        }
        return new C6438NGg(obj2, r4, i).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[PHI: r5
      0x00cf: PHI (r5v5 java.lang.Object) = (r5v3 java.lang.Object), (r5v4 java.lang.Object), (r5v6 java.lang.Object) binds: [B:32:0x008d, B:25:0x0079, B:38:0x00cd] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1 A[PHI: r1
      0x00f1: PHI (r1v14 java.lang.Object) = (r1v8 java.lang.Object), (r1v15 java.lang.Object) binds: [B:38:0x00cd, B:41:0x00ef] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        if (r7 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C6438NGg.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
