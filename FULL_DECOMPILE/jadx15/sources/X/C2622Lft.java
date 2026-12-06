package X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lft, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2622Lft extends 1NX {
    public Fuk A00;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(1685580458, 0);
        try {
            MontageBackgroundColor montageBackgroundColor = (MontageBackgroundColor) 4a9.A01(r20, this.A00);
            r20.A07();
            1PS r3 = r20.A0D;
            Resources resourcesA04 = r3.A04();
            int i = resourcesA04.getDisplayMetrics().heightPixels;
            int i2 = resourcesA04.getDisplayMetrics().widthPixels;
            int i3 = (i2 * 16) / 9;
            if (i3 > i) {
                i2 = (i * 9) / 16;
            } else {
                i = i3;
            }
            20X r6 = 1Rt.A02;
            1Rt r9 = Fv4.A0R(Fv3.A0W(r6, i2), i);
            2JS r13 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            Fzm fzmA04 = Fzl.A04(r3);
            fzmA04.A18(i2);
            fzmA04.A0z(i);
            fzmA04.A24();
            fzmA04.A28(2132410378);
            fzmA04.A27(-16777216);
            csz.A0q(montageBackgroundColor, 0);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, montageBackgroundColor.A01);
            gradientDrawable.setShape(0);
            Fzm.A02(fzmA04, Fv7.A0e(gradientDrawable, r6), arrayListA0z);
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
