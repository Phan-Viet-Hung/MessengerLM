package X;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LG2 extends T3Y {
    public final int A00;
    public final LBE A01;
    public final boolean A02;
    public final /* synthetic */ AbstractC1698LAo A03;

    public LG2(AbstractC1698LAo abstractC1698LAo, LBE lbe, int i, boolean z) {
        this.A03 = abstractC1698LAo;
        this.A01 = lbe;
        this.A02 = z;
        this.A00 = i;
    }

    public /* bridge */ /* synthetic */ void Eel(Animatable animatable, Object obj, String str) {
        5Md r8 = (5Md) obj;
        if (!this.A02 || r8 == null) {
            return;
        }
        Drawable drawable = this.A01.A03;
        Rect bounds = drawable.getBounds();
        int i = this.A00;
        if (i == -1) {
            if (bounds.width() == r8.getWidth() && bounds.height() == r8.getHeight()) {
                return;
            }
            drawable.setBounds(0, 0, r8.getWidth(), r8.getHeight());
            return;
        }
        int height = (int) ((i / r8.getHeight()) * r8.getWidth());
        if (bounds.width() == height && bounds.height() == i) {
            return;
        }
        drawable.setBounds(0, 0, height, i);
    }
}
