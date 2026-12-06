package X;

import android.view.KeyEvent;
import android.view.View;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Mq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnKeyListenerC5446Mq1 implements View.OnKeyListener {
    public final int $t;
    public final Object A00;

    public ViewOnKeyListenerC5446Mq1(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.$t != 0) {
            return 001.A1V(((L7C) ((Function3) this.A00)).invoke(view, Integer.valueOf(i), keyEvent));
        }
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i != 66 && i != 23 && i != 62) {
            return false;
        }
        ((C3651LwX) this.A00).A02.onClick(view);
        return true;
    }
}
