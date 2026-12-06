package X;

import android.graphics.drawable.Drawable;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MiZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5189MiZ {
    public static Drawable A00(2Gk r1, Function0 function0, Object[] objArr) {
        Drawable drawableA01 = A01(r1, function0, objArr);
        r1.A07();
        return drawableA01;
    }

    public static final Drawable A01(2Gk r2, Function0 function0, Object[] objArr) {
        r2.A09(1403852509, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r2, function0, Arrays.copyOf(objArr, objArr.length));
            csz.A0q(drawableA07, 0);
            return drawableA07;
        } catch (Throwable th) {
            r2.A07();
            throw th;
        }
    }

    public static final Drawable A02(2Gk r2, Function0 function0, Object[] objArr) {
        r2.A09(-1587121092, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r2, function0, Arrays.copyOf(objArr, objArr.length));
            if (drawableA07 == null) {
                return null;
            }
            return drawableA07;
        } catch (Throwable th) {
            r2.A07();
            throw th;
        }
    }
}
