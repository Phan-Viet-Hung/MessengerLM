package app.hushmessenger.extension;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ScreenArt {
    static ToIntFunction<Context> artDpi = new ToIntFunction() { // from class: app.hushmessenger.extension.ScreenArt$$ExternalSyntheticLambda0
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(Object obj) {
            return ScreenArt.launcherArtDpi((Context) obj);
        }
    };

    private ScreenArt() {
    }

    static int launcherArtDpi(Context context) {
        Resources resources = context.getResources();
        String[] strArr = {"com.facebook.orca", context.getPackageName()};
        for (int i = 0; i < 2; i++) {
            int identifier = resources.getIdentifier("launcher_icon_foreground", "mipmap", strArr[i]);
            if (identifier != 0) {
                try {
                    TypedValue typedValue = new TypedValue();
                    resources.getValue(identifier, typedValue, true);
                    return typedValue.density;
                } catch (Resources.NotFoundException e) {
                    return 0;
                }
            }
        }
        return 0;
    }

    static boolean blurry(int i, int i2) {
        return i > 0 && i < 65534 && i2 > 0 && ((long) i) * 3 <= ((long) i2) * 2;
    }
}
