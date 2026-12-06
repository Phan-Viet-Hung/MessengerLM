package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBO extends GestureDetector.SimpleOnGestureListener {
    public LC1 A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) throws 0Up {
        LC1 lc1 = this.A00;
        Context context = lc1.getContext();
        if (context == null || !lc1.A0D) {
            return false;
        }
        float translationY = lc1.getTranslationY();
        if (f2 > 0.0f) {
            lc1.A03((int) Math.abs((((lc1.getHeight() + LC1.A00(context)) - translationY) / f2) * 1000.0f));
        } else {
            lc1.A04(null, (int) Math.abs((translationY / (-f2)) * 1000.0f));
        }
        lc1.A0C = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        LC1 lc1 = this.A00;
        float translationY = lc1.getTranslationY();
        if ((translationY <= 0.0f && f2 > 0.0f) || !lc1.A0D) {
            return false;
        }
        Context context = lc1.getContext();
        if (context != null) {
            lc1.setAlpha(1.0f - (lc1.getTranslationY() / (lc1.getHeight() + LC1.A00(context))));
        }
        lc1.setTranslationY(Math.max(0.0f, translationY - f2));
        lc1.A0C = false;
        return true;
    }
}
