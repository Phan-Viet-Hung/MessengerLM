package X;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: X.MqB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnTouchListenerC5456MqB implements View.OnTouchListener {
    public static final ViewOnTouchListenerC5456MqB A00 = new ViewOnTouchListenerC5456MqB();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Drawable foreground;
        Drawable foreground2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && (foreground2 = view.getForeground()) != null) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(foreground2, PropertyValuesHolder.ofInt("alpha", 89, 0));
                csz.A0a(objectAnimatorOfPropertyValuesHolder);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(MW6.A00);
                objectAnimatorOfPropertyValuesHolder.setDuration(100L);
                0Hq.A00(objectAnimatorOfPropertyValuesHolder);
                return false;
            }
        } else if (view != null && (foreground = view.getForeground()) != null) {
            foreground.setAlpha(89);
            return false;
        }
        return false;
    }
}
