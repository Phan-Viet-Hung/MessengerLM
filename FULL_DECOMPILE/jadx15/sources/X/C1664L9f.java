package X;

import android.content.Context;
import android.os.Handler;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L9f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1664L9f extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public static 2ac A00(Object obj, Object obj2, int i) {
        return new 2ac(new C1664L9f(obj, obj2, i));
    }

    public static Object A01(2Gk r1, Object obj, Object obj2, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C1664L9f(obj, obj2, i), objArr);
    }

    public static Object A02(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C1664L9f(r1, obj, i), objArr);
    }

    public static C1664L9f A03(Object obj, Object obj2, int i) {
        return new C1664L9f(obj, obj2, i);
    }

    public static void A04(2Gk r1, Object obj, Object obj2, Object[] objArr, int i) {
        2Vw.A00(r1, new C1664L9f(obj, obj2, i), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:190:0x0612 A[PHI: r0
      0x0612: PHI (r0v959 kotlin.jvm.functions.Function0) = 
      (r0v720 kotlin.jvm.functions.Function0)
      (r0v725 kotlin.jvm.functions.Function0)
      (r0v802 kotlin.jvm.functions.Function0)
      (r0v809 kotlin.jvm.functions.Function0)
      (r0v844 kotlin.jvm.functions.Function0)
      (r0v901 kotlin.jvm.functions.Function0)
      (r0v964 kotlin.jvm.functions.Function0)
     binds: [B:185:0x05f5, B:184:0x05e4, B:136:0x0407, B:133:0x03ec, B:189:0x060e, B:182:0x05e1, B:19:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:364:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:495:0x0d2f  */
    /* JADX WARN: Code duplicated, block: B:516:0x0d8b A[LOOP:22: B:514:0x0d85->B:516:0x0d8b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:782:0x169e  */
    /* JADX WARN: Code duplicated, block: B:813:0x175d  */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x111a, code lost:
    
        if (X.QJX.A19(r0) != false) goto L601;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x026d, code lost:
    
        if (r3 != null) goto L5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v308 */
    /* JADX WARN: Type inference failed for: r1v309 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.L9f] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v44, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v48, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r5v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v35, types: [android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ java.lang.Object invoke() throws X.0S4, X.0Up {
        /*
            Method dump skipped, instruction units count: 6398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1664L9f.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C1664L9f(Object obj, Object obj2, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(MontageBucketPreview montageBucketPreview, Function1 function1, int i) {
        super(0);
        this.$t = i;
        if (60 - i != 0) {
            this.A01 = function1;
            this.A00 = montageBucketPreview;
        } else {
            this.A00 = function1;
            this.A01 = montageBucketPreview;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(2Vu r2, 2Vu r3, int i) {
        super(0);
        this.$t = i;
        if (17 - i != 0) {
            this.A01 = r2;
            this.A00 = r3;
        } else {
            this.A00 = r2;
            this.A01 = r3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(2Vu r2, List list, int i) {
        super(0);
        this.$t = i;
        if (114 - i != 0) {
            this.A01 = r2;
            this.A00 = list;
        } else {
            this.A00 = r2;
            this.A01 = list;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(C3633LwF c3633LwF, C4356MMg c4356MMg, int i) {
        super(0);
        this.$t = i;
        if (41 - i != 0) {
            this.A00 = c4356MMg;
            this.A01 = c3633LwF;
        } else {
            this.A01 = c3633LwF;
            this.A00 = c4356MMg;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(Context context, C5090Mgp c5090Mgp, int i) {
        super(0);
        this.$t = i;
        if (124 - i != 0) {
            this.A01 = c5090Mgp;
            this.A00 = context;
        } else {
            this.A01 = context;
            this.A00 = c5090Mgp;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(2np r2, C3105Lnh c3105Lnh, int i) {
        super(0);
        this.$t = i;
        if (18 - i != 0) {
            this.A00 = r2;
            this.A01 = c3105Lnh;
        } else {
            this.A01 = c3105Lnh;
            this.A00 = r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(L9P l9p, C3148LoO c3148LoO, int i) {
        super(0);
        this.$t = i;
        if (161 - i != 0) {
            this.A00 = l9p;
            this.A01 = c3148LoO;
        } else {
            this.A01 = c3148LoO;
            this.A00 = l9p;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(2Gk r2, C3607Lvo c3607Lvo, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 37:
            case 38:
                this.A01 = c3607Lvo;
                this.A00 = r2;
                break;
            default:
                this.A00 = r2;
                this.A01 = c3607Lvo;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(Handler handler, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 15:
            case 16:
                this.A01 = handler;
                this.A00 = runnable;
                break;
            default:
                this.A00 = handler;
                this.A01 = runnable;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664L9f(C3192Lp6 c3192Lp6, C2451LcI c2451LcI, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 61:
            case 63:
                this.A00 = c2451LcI;
                this.A01 = c3192Lp6;
                break;
            case 62:
            default:
                this.A01 = c3192Lp6;
                this.A00 = c2451LcI;
                break;
        }
    }
}
