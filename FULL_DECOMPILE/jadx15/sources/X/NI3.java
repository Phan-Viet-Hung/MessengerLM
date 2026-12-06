package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI3 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI3(Object obj, Object obj2, String str, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A01 = obj;
        this.A04 = str;
        this.A03 = obj2;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        String str;
        Object obj3;
        int i;
        Object obj4;
        String str2;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        String str3;
        Object obj8;
        int i3;
        switch (this.$t) {
            case 0:
                return new NI3((C4703MaF) this.A03, this.A04, r11);
            case TonePalette.NEUTRAL /* 1 */:
                obj5 = this.A03;
                obj4 = this.A01;
                str2 = this.A04;
                i2 = 1;
                return new NI3(obj4, obj5, str2, r11, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj5 = this.A03;
                str2 = this.A04;
                obj4 = this.A01;
                i2 = 2;
                return new NI3(obj4, obj5, str2, r11, i2);
            case 3:
                obj6 = this.A03;
                obj8 = this.A01;
                obj7 = this.A02;
                str3 = this.A04;
                i3 = 3;
                return new NI3(obj6, obj8, obj7, str3, r11, i3);
            case 4:
                obj6 = this.A03;
                obj7 = this.A02;
                str3 = this.A04;
                obj8 = this.A01;
                i3 = 4;
                return new NI3(obj6, obj8, obj7, str3, r11, i3);
            case 5:
                obj2 = this.A01;
                str = this.A04;
                obj3 = this.A03;
                i = 5;
                NI3 ni3 = new NI3(obj2, obj3, str, r11, i);
                ni3.A02 = obj;
                return ni3;
            case 6:
                obj4 = this.A01;
                str2 = this.A04;
                obj5 = this.A03;
                i2 = 6;
                return new NI3(obj4, obj5, str2, r11, i2);
            case 7:
                obj2 = this.A01;
                str = this.A04;
                obj3 = this.A03;
                i = 7;
                NI3 ni4 = new NI3(obj2, obj3, str, r11, i);
                ni4.A02 = obj;
                return ni4;
            case 8:
                return new NI3((Context) this.A01, this.A04, r11);
            default:
                obj6 = this.A03;
                str3 = this.A04;
                obj7 = this.A02;
                obj8 = this.A01;
                i3 = 9;
                return new NI3(obj6, obj8, obj7, str3, r11, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:77:0x0232 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
    
        if (r1 == r4) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws X.0Up {
        /*
            Method dump skipped, instruction units count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NI3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI3(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A04 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI3(Context context, String str, 5Bx r4) {
        super(2, r4);
        this.$t = 8;
        this.A01 = context;
        this.A04 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI3(C4703MaF c4703MaF, String str, 5Bx r4) {
        super(2, r4);
        this.$t = 0;
        this.A03 = c4703MaF;
        this.A04 = str;
    }
}
