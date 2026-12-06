package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: X.M4g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3916M4g extends AbstractC4261MIk {
    public static final C3916M4g A00 = new C3916M4g();

    static {
        InterfaceC6747NTq.A00.A03();
        MJV.A00 = "msgr";
        MJV.A02 = NPT.A01(34);
        MJV.A01 = NPT.A01(35);
        C5239MkK.A04 = M9P.A00;
        C6564NMm c6564NMmA05 = C6564NMm.A05(81);
        ConcurrentHashMap concurrentHashMap = AbstractC4580MVf.A00;
        concurrentHashMap.put(M9Q.class, c6564NMmA05);
        concurrentHashMap.put(M9P.class, C6564NMm.A05(82));
        MJS.A00 = C4993Mf2.A00;
        C5007MfG.A00 = N77.A00;
    }

    public static final View A00(Activity activity, int i) {
        Dialog dialogA1B;
        Dialog dialogA1B2;
        Window window;
        View decorView;
        View viewFindViewById;
        if (activity instanceof FragmentActivity) {
            for (09m r2 : new SRY(HqC.A1B(((FragmentActivity) activity).DCY()))) {
                if (r2 instanceof 09m) {
                    09m r3 = r2;
                    if (r3.isVisible() && (dialogA1B = r3.A1B()) != null && dialogA1B.isShowing() && (dialogA1B2 = r3.A1B()) != null && (window = dialogA1B2.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewFindViewById = decorView.findViewById(i)) != null) {
                        return viewFindViewById;
                    }
                }
            }
        }
        return activity.findViewById(i);
    }

    public static final View A01(ViewGroup viewGroup) {
        View viewA01;
        int childCount = viewGroup.getChildCount();
        int i = 0;
        while (true) {
            viewA01 = null;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof EditText)) {
                if ((childAt instanceof ViewGroup) && (viewA01 = A01((ViewGroup) childAt)) != null) {
                    break;
                }
                i++;
            } else {
                Object parent = childAt.getParent();
                if (!(parent instanceof View) || (viewA01 = (View) parent) == null) {
                    return childAt;
                }
            }
        }
        return viewA01;
    }

    public static final String A02(AbstractC4297MJu abstractC4297MJu) {
        if (abstractC4297MJu instanceof M9R) {
            return 7Bq.A00(819);
        }
        if (abstractC4297MJu instanceof M9S) {
            return "IMAGINE_VIDEO";
        }
        if (abstractC4297MJu instanceof M9T) {
            return "THINK_HARD";
        }
        return null;
    }

    public boolean A03() {
        85X.A00();
        return 18k.A1Y(1B2.A09(), 36319196938058324L);
    }
}
