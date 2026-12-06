package X;

import android.graphics.Color;
import android.graphics.Shader;
import android.os.Build;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Ljo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2864Ljo extends 1NX {
    public int A00;
    public long A01;
    public List A02;
    public boolean A03;

    public 1Jx render(2Gk r11) {
        csz.A0q(r11, 0);
        List list = this.A02;
        if (list.isEmpty()) {
            return AbstractC1600L6t.A0P();
        }
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iA03 = 18m.A03(it);
            001.A1M(arrayListA02, Color.argb(Dhl.A00((this.A00 * 255) / 100), Color.red(iA03), Color.green(iA03), Color.blue(iA03)));
        }
        List listA02 = StatusColorPalette.A02(arrayListA02);
        float f = Fv5.A0A(r11.A0D).density;
        r11.A09(-399327527, 0);
        try {
            C4662MYk c4662MYk = (C4662MYk) L7B.A04(r11, new Object[0], 54);
            r11.A07();
            r11.A09(-399327526, 0);
            2Vw.A00(r11, new NL4(listA02, c4662MYk, this, f, 2), new Object[]{listA02});
            r11.A07();
            r11.A09(-399327525, 0);
            2Vw.A00(r11, C6559NMh.A02(c4662MYk, 69), new Object[]{Unit.INSTANCE});
            r11.A07();
            float fA00 = Fv3.A00(r11, this.A01) * 0.15f;
            int i = Build.VERSION.SDK_INT;
            20X r4 = 1Rt.A02;
            return 2ZU.A01(c4662MYk.A02, Fv4.A0S(r4, this.A01).A00(20Y.A01(i >= 31 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP, r4, fA00, fA00)));
        } catch (Throwable th) {
            r11.A07();
            throw th;
        }
    }
}
