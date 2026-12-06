package X;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: renamed from: X.Mnh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5397Mnh implements Drawable.Callback {
    public final /* synthetic */ AbstractC1698LAo A00;

    public C5397Mnh(AbstractC1698LAo abstractC1698LAo) {
        this.A00 = abstractC1698LAo;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        AbstractC1698LAo abstractC1698LAo = this.A00;
        View view = abstractC1698LAo.A01;
        if (view != null) {
            view.invalidate();
            return;
        }
        Drawable drawable2 = abstractC1698LAo.A00;
        if (drawable2 != null) {
            drawable2.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        AbstractC1698LAo abstractC1698LAo = this.A00;
        View view = abstractC1698LAo.A01;
        if (view != null) {
            view.postDelayed(runnable, j - SystemClock.uptimeMillis());
            return;
        }
        Drawable drawable2 = abstractC1698LAo.A00;
        if (drawable2 != null) {
            drawable2.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        AbstractC1698LAo abstractC1698LAo = this.A00;
        View view = abstractC1698LAo.A01;
        if (view != null) {
            view.removeCallbacks(runnable);
            return;
        }
        Drawable drawable2 = abstractC1698LAo.A00;
        if (drawable2 != null) {
            drawable2.unscheduleSelf(runnable);
        }
    }
}
