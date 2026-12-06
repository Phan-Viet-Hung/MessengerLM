package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: X.LBi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1716LBi extends ViewOutlineProvider {
    public float A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C1716LBi) && ((C1716LBi) obj).A00 == this.A00;
        }
        return true;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA1U = 18m.A1U(view, outline);
        outline.setRoundRect(zA1U ? 1 : 0, zA1U ? 1 : 0, view.getWidth(), view.getHeight(), this.A00);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }
}
