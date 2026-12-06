package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf1 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf1(String str, 5Bx r3) {
        super(2, r3);
        this.$t = 2;
        this.A02 = str;
    }

    public static void A00(Hw7 hw7, B7g b7g, B7e b7e, Throwable th) {
        b7e.A09(b7g, new Long(4L), hw7.A01, Jan.A00(th));
    }

    public static void A01(Object obj, String str, 5zU r4, int i) {
        1G9.A06(1Eu.A00, new Kf1(obj, str, null, i), r4);
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        Object obj2;
        String str;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A01;
                str = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A01;
                str = this.A02;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Kf1 kf1 = new Kf1(this.A02, r6);
                kf1.A01 = obj;
                return kf1;
            case 3:
                obj2 = this.A01;
                str = this.A02;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                str = this.A02;
                i = 4;
                break;
            case 5:
                obj2 = this.A01;
                str = this.A02;
                i = 5;
                break;
            case 6:
                obj2 = this.A01;
                str = this.A02;
                i = 6;
                break;
            case 7:
                obj2 = this.A01;
                str = this.A02;
                i = 7;
                break;
            case 8:
                obj2 = this.A01;
                str = this.A02;
                i = 8;
                break;
            case 9:
                obj2 = this.A01;
                str = this.A02;
                i = 9;
                break;
            case 10:
                obj2 = this.A01;
                str = this.A02;
                i = 10;
                break;
            case 11:
                obj2 = this.A01;
                str = this.A02;
                i = 11;
                break;
            case 12:
                obj2 = this.A01;
                str = this.A02;
                i = 12;
                break;
            case 13:
                obj2 = this.A01;
                str = this.A02;
                i = 13;
                break;
            case 14:
                obj2 = this.A01;
                str = this.A02;
                i = 14;
                break;
            case 15:
                return new Kf1(this.A01, this.A02, r6, 15);
            case 16:
                obj2 = this.A01;
                str = this.A02;
                i = 16;
                break;
            case 17:
                obj2 = this.A01;
                str = this.A02;
                i = 17;
                break;
            default:
                obj2 = this.A01;
                str = this.A02;
                i = 18;
                break;
        }
        return new Kf1(obj2, str, r6, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0373  */
    /* JADX WARN: Code duplicated, block: B:277:0x071b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x0272 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x05b3, code lost:
    
        if (X.csz.areEqual(r2.A04, r11) != false) goto L249;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kf1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf1(Object obj, String str, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A02 = str;
        this.A01 = obj;
    }
}
