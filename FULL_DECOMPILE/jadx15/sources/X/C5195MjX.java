package X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: X.MjX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5195MjX {
    public static final C5195MjX A00 = new C5195MjX();

    public static final void A00(View view, C5195MjX c5195MjX) {
        view.setFitsSystemWindows(false);
        08T.A00(view, (0Vk) null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                csz.A0a(childAt);
                A00(childAt, c5195MjX);
            }
        }
    }
}
