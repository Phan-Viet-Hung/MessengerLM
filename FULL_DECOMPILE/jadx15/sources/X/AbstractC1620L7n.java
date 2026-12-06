package X;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.L7n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1620L7n extends Drawable {
    public Path A01;
    public final Paint A02 = AbstractC1600L6t.A0E();
    public int A00 = -1;

    public final Path A00() {
        int iA02 = AbstractC1601L6u.A02(this);
        Path path = this.A01;
        if (path != null && this.A00 == iA02) {
            return path;
        }
        Path pathA00 = Rln.A00(iA02);
        this.A01 = pathA00;
        this.A00 = iA02;
        return pathA00;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
