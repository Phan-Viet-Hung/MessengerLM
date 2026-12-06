package X;

import android.os.Build;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6504NKd extends Vuw implements Function0 {
    public final /* synthetic */ View.OnLayoutChangeListener $listener;
    public final /* synthetic */ View $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6504NKd(View.OnLayoutChangeListener onLayoutChangeListener, View view) {
        super(0);
        this.$view = view;
        this.$listener = onLayoutChangeListener;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        this.$view.removeOnLayoutChangeListener(this.$listener);
        if (Build.VERSION.SDK_INT >= 29) {
            this.$view.setSystemGestureExclusionRects(QJa.A00);
        }
        return Unit.INSTANCE;
    }
}
