package X;

import android.view.animation.Interpolator;
import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.L8p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1648L8p {
    public static final SyG A00(Interpolator interpolator, ColorData colorData, ColorData colorData2, T1n t1n, U9o u9o, Vkp vkp, ViJ viJ, Boolean bool, Boolean bool2, Integer num, Integer num2) {
        Urq urq = (colorData == null && colorData2 == null) ? null : new Urq(colorData, colorData2);
        UlC ulC = vkp != null ? new UlC(interpolator, vkp, num) : null;
        Sym sym = num2 != null ? new Sym(num2) : null;
        return new SyG(viJ != null ? new T0H((ViG) null, viJ) : null, u9o != null ? new C4723Mab(u9o) : null, urq, t1n != null ? new L9X(t1n) : null, bool2 != null ? new C4724Mac(bool2.booleanValue()) : null, bool != null ? new C4725Mad(bool) : null, ulC, sym);
    }

    public static final SyG A01(Vkp vkp, ViJ viJ, Integer num) {
        return A00(null, null, null, null, null, vkp, viJ, null, null, null, num);
    }

    public static void A02(T1k t1k, Vkp vkp, C6019MzT c6019MzT, C6024MzY c6024MzY) {
        c6024MzY.A02.FOZ(c6019MzT, new Syn(A01(vkp, c6019MzT, null), new Syl(t1k)));
    }
}
