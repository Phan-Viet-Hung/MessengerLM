package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.facebook.messaging.montage.viewer.StoryPreviewPopupActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAJ implements Runnable {
    public static final String __redex_internal_original_name = "StoryPreviewPopupActivity$buildMenuWithPlugin$1$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ StoryPreviewPopupActivity A01;

    public NAJ(StoryPreviewPopupActivity storyPreviewPopupActivity, int i) {
        this.A01 = storyPreviewPopupActivity;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int height;
        StoryPreviewPopupActivity storyPreviewPopupActivity = this.A01;
        View view = storyPreviewPopupActivity.A03;
        if (!(view instanceof ScrollView) || (viewGroup = (ViewGroup) view) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (!(layoutParams instanceof FrameLayout.LayoutParams) || layoutParams == null) {
            return;
        }
        boolean z = false;
        View childAt = viewGroup.getChildAt(0);
        if (childAt != null && 1 <= (height = childAt.getHeight()) && height < this.A00) {
            layoutParams.height = height;
            z = true;
        }
        int width = viewGroup.getWidth();
        int i = storyPreviewPopupActivity.A01;
        if (width > i) {
            layoutParams.width = i;
        } else if (!z) {
            return;
        }
        viewGroup.setLayoutParams(layoutParams);
    }
}
