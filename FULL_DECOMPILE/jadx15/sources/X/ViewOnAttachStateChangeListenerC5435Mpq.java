package X;

import android.view.View;
import com.meta.metaai.shared.soccerrefresh.SoccerRefreshSource;

/* JADX INFO: renamed from: X.Mpq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnAttachStateChangeListenerC5435Mpq implements View.OnAttachStateChangeListener {
    public SoccerRefreshSource A00;
    public 5zU A01;
    public 5Jf A02;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        5Bx r3 = Fv6.A16(this.A02);
        this.A02 = 1G9.A05(new NIF(this, r3, 64), this.A01);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.A02 = AbstractC1602L6v.A18(this.A02);
    }
}
