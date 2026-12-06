package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.rendercore.text.RCTextView;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: X.Mkw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5270Mkw {
    public static final Set A00;
    public static final Rect A01;

    static {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        csz.A0a(setNewSetFromMap);
        A00 = setNewSetFromMap;
        A01 = new Rect();
    }

    public static final String A00(View view) {
        Drawable drawable;
        Object obj;
        Object objInvoke;
        csz.A0n(view);
        String string = null;
        if ((view instanceof ImageView) && (drawable = ((ImageView) view).getDrawable()) != null) {
            try {
                Object objInvoke2 = drawable.getClass().getMethod("getImageRequest", null).invoke(drawable, null);
                if (objInvoke2 != null && (obj = objInvoke2.getClass().getField("finalImageRequest").get(objInvoke2)) != null && (objInvoke = obj.getClass().getMethod("getSourceUri", null).invoke(obj, null)) != null) {
                    string = objInvoke.toString();
                    return string;
                }
            } catch (Exception e) {
                Sti.A01(string, "MMRenderingValidation", "Failed to extract image URL via reflection", e);
                return string;
            }
        }
        return null;
    }

    public static final String A01(View view) {
        CharSequence text;
        String string;
        CharSequence charSequence;
        if ((!(view instanceof RCTextView) || (charSequence = ((RCTextView) view).A0J) == null || (string = charSequence.toString()) == null || string.length() == 0) && (!(view instanceof TextView) || (text = ((TextView) view).getText()) == null || (string = text.toString()) == null || string.length() == 0)) {
            return null;
        }
        return string;
    }

    public static final boolean A02(View view) {
        if (!view.isShown() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return false;
        }
        View view2 = view;
        while (view2.getAlpha() > 0.0f) {
            Object parent = view2.getParent();
            if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                return view.getGlobalVisibleRect(A01);
            }
        }
        return false;
    }
}
