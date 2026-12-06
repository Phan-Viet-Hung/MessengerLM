package X;

import android.webkit.CookieManager;
import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0425Kew extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Object A09;
    public final Object A0A;
    public final String A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0425Kew(CookieManager cookieManager, String str, List list, 5Bx r5, Function0 function0) {
        super(2, r5);
        this.$t = 2;
        this.A0B = str;
        this.A02 = list;
        this.A09 = function0;
        this.A0A = cookieManager;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        switch (this.$t) {
            case 0:
                Object obj2 = this.A01;
                C0425Kew c0425Kew = new C0425Kew(this.A09, obj2, this.A0A, this.A0B, r9, 0);
                c0425Kew.A02 = obj;
                return c0425Kew;
            case TonePalette.NEUTRAL /* 1 */:
                return new C0425Kew(this.A09, this.A01, this.A0A, this.A0B, r9, 1);
            default:
                return new C0425Kew((CookieManager) this.A0A, this.A0B, (List) this.A02, r9, (Function0) this.A09);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0277  */
    /* JADX WARN: Code duplicated, block: B:104:0x0293 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    /* JADX WARN: Code duplicated, block: B:43:0x0119  */
    /* JADX WARN: Code duplicated, block: B:46:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0164  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0209  */
    /* JADX WARN: Code duplicated, block: B:81:0x021a  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0161, code lost:
    
        if (r15 == r0) goto L49;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0161 -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0425Kew.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0425Kew(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A01 = obj2;
        this.A09 = obj;
        this.A0B = str;
        this.A0A = obj3;
    }
}
