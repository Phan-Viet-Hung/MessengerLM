package androidx.recyclerview.widget;

import android.content.Context;
import android.view.ViewGroup;

/**
 * Compile-only stub for the app's real {@code androidx.recyclerview.widget.RecyclerView}.
 *
 * <p>The shipped APK obfuscates the adapter API, so the mod only ever uses the platform
 * {@link ViewGroup} methods plus {@code instanceof} checks. The stub exists so javac can
 * compile those checks; build.sh never packages this class, so at runtime the name resolves
 * to the real implementation inside Messenger.</p>
 */
public class RecyclerView extends ViewGroup {

    public RecyclerView(Context context) {
        super(context);
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
    }
}
