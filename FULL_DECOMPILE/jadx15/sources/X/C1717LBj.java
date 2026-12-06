package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: X.LBj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1717LBj extends ViewOutlineProvider {
    public int A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1717LBj) && this.A00 == ((C1717LBj) obj).A00);
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA1U = 18m.A1U(view, outline);
        outline.setRoundRect(zA1U ? 1 : 0, zA1U ? 1 : 0, view.getWidth(), view.getHeight(), this.A00);
    }

    public int hashCode() {
        return this.A00;
    }
}
