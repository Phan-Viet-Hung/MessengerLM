package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8W extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8W(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new L8W(obj, i));
    }

    public static Object A01(Object obj, L8W l8w) {
        csz.A0n(obj);
        return l8w.A00;
    }

    public static Function1 A02(2Gk r1, Object obj, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new L8W(obj, i));
        r1.A07();
        return function1A01;
    }

    public static L8W A03(Object obj, int i) {
        return new L8W(obj, i);
    }

    public static void A04(2Vu r1, Object obj, int i) {
        r1.A04(new L8W(obj, i));
    }

    public static final boolean A05(View view, MotionEvent motionEvent) {
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
            if (motionEvent.getRawX() >= rect.left && motionEvent.getRawX() < rect.right && motionEvent.getRawY() >= rect.top && motionEvent.getRawY() < rect.bottom) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:142:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:145:0x0400  */
    /* JADX WARN: Code duplicated, block: B:208:0x064f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0677 A[PHI: r0
      0x0677: PHI (r0v277 com.facebook.messaging.montage.model.MontageBucketPreview) = 
      (r0v273 com.facebook.messaging.montage.model.MontageBucketPreview)
      (r0v280 com.facebook.messaging.montage.model.MontageBucketPreview)
     binds: [B:217:0x0663, B:212:0x0659] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:474:0x0ead A[PHI: r0
      0x0ead: PHI (r0v97 X.Uqe) = (r0v57 X.Uqe), (r0v98 X.Uqe) binds: [B:472:0x0e9e, B:438:0x0db7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:509:0x0f9a  */
    /* JADX WARN: Code duplicated, block: B:528:0x1010  */
    /* JADX WARN: Code duplicated, block: B:532:0x101a  */
    /* JADX WARN: Code duplicated, block: B:536:0x1024  */
    /* JADX WARN: Code duplicated, block: B:540:0x102e  */
    /* JADX WARN: Code duplicated, block: B:566:0x1085  */
    /* JADX WARN: Code duplicated, block: B:590:0x040d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:? A[LOOP:1: B:143:0x03fa->B:591:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:5:0x000d A[PHI: r0
      0x000d: PHI (r0v507 kotlin.jvm.functions.Function0) = 
      (r0v144 kotlin.jvm.functions.Function0)
      (r0v223 kotlin.jvm.functions.Function0)
      (r0v243 kotlin.jvm.functions.Function0)
      (r0v246 kotlin.jvm.functions.Function0)
      (r0v253 kotlin.jvm.functions.Function0)
      (r0v291 kotlin.jvm.functions.Function0)
      (r0v300 kotlin.jvm.functions.Function0)
      (r0v336 kotlin.jvm.functions.Function0)
      (r0v339 kotlin.jvm.functions.Function0)
      (r0v340 kotlin.jvm.functions.Function0)
      (r0v394 kotlin.jvm.functions.Function0)
      (r0v397 kotlin.jvm.functions.Function0)
      (r0v400 kotlin.jvm.functions.Function0)
      (r0v403 kotlin.jvm.functions.Function0)
      (r0v406 kotlin.jvm.functions.Function0)
      (r0v429 kotlin.jvm.functions.Function0)
      (r0v432 kotlin.jvm.functions.Function0)
      (r0v435 kotlin.jvm.functions.Function0)
      (r0v444 kotlin.jvm.functions.Function0)
      (r0v447 kotlin.jvm.functions.Function0)
      (r0v452 kotlin.jvm.functions.Function0)
      (r0v473 kotlin.jvm.functions.Function0)
      (r0v478 kotlin.jvm.functions.Function0)
      (r0v483 kotlin.jvm.functions.Function0)
      (r0v509 kotlin.jvm.functions.Function0)
     binds: [B:370:0x0b43, B:269:0x07e3, B:249:0x0728, B:248:0x0720, B:245:0x0703, B:198:0x05fc, B:194:0x05da, B:167:0x04ce, B:166:0x04c6, B:368:0x0b3f, B:111:0x032f, B:110:0x0327, B:109:0x031f, B:108:0x0317, B:107:0x030f, B:85:0x026f, B:84:0x0267, B:83:0x025f, B:71:0x020c, B:70:0x0204, B:69:0x01f8, B:58:0x0138, B:56:0x0122, B:37:0x00b4, B:4:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x023a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0255  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x02da, code lost:
    
        r0 = ((android.view.View) r2.next()).findViewWithTag("reply_cell_bubble");
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02e7, code lost:
    
        if (r0 == null) goto L588;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02ee, code lost:
    
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0283, code lost:
    
        if (r5 != null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02bc, code lost:
    
        if (r5 != null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02be, code lost:
    
        r4 = r1.A00.A06;
        r3 = r2.A00();
        r2 = X.1ft.A02(r3, X.C6608NOf.A01(123)).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02d8, code lost:
    
        if (r2.hasNext() == false) goto L586;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r38) throws X.0S4, X.0Up {
        /*
            Method dump skipped, instruction units count: 4602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.L8W.invoke(java.lang.Object):java.lang.Object");
    }
}
