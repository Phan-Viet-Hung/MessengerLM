package X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.MhF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5115MhF {
    public View A00;
    public 0JY A01;
    public AccessibilityNodeInfoCompat A02;

    public static void A00(C5115MhF c5115MhF) {
        c5115MhF.A02().onInitializeAccessibilityNodeInfo(c5115MhF.A01(), c5115MhF.A03());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @NeverInline
    public final View A01() throws 0S4 {
        View view = this.A00;
        if (view != null) {
            return view;
        }
        csz.A0x("host");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @NeverInline
    public final 0JY A02() throws 0S4 {
        0JY r0 = this.A01;
        if (r0 != null) {
            return r0;
        }
        csz.A0x("superDelegate");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @NeverInline
    public final AccessibilityNodeInfoCompat A03() throws 0S4 {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = this.A02;
        if (accessibilityNodeInfoCompat != null) {
            return accessibilityNodeInfoCompat;
        }
        csz.A0x("info");
        throw 0S4.createAndThrow();
    }
}
