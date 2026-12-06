package X;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6510NKj extends Vuw implements Function0 {
    public final /* synthetic */ Rect $gestureExclusionRect;
    public final /* synthetic */ List $gestureExclusionRects;
    public final /* synthetic */ View $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6510NKj(Rect rect, View view, List list) {
        super(0);
        this.$view = view;
        this.$gestureExclusionRect = rect;
        this.$gestureExclusionRects = list;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        List list;
        if (Build.VERSION.SDK_INT >= 29) {
            View view = this.$view;
            if (view.getWidth() <= 0 || this.$view.getHeight() <= 0) {
                list = QJa.A00;
            } else {
                this.$gestureExclusionRect.set(0, 0, this.$view.getWidth(), this.$view.getHeight());
                list = this.$gestureExclusionRects;
            }
            view.setSystemGestureExclusionRects(list);
        }
        return Unit.INSTANCE;
    }
}
