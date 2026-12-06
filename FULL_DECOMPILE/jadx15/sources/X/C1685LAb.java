package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: X.LAb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1685LAb extends LayerDrawable {
    public final /* synthetic */ C4702MaE A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685LAb(C4702MaE c4702MaE, Drawable[] drawableArr) {
        super(drawableArr);
        this.A00 = c4702MaE;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        csz.A0q(rect, 0);
        Drawable drawable = this.A00.A04;
        if (drawable != null) {
            return drawable.getPadding(rect);
        }
        rect.set(0, 0, 0, 0);
        return false;
    }
}
