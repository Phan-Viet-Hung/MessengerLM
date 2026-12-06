package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MaE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4702MaE {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Drawable A04;
    public View A05;
    public ViewTreeObserver.OnGlobalLayoutListener A06;
    public 0Wi A07;
    public C1685LAb A08;
    public List A09;
    public 0DO A0A;
    public Boolean A0B;
    public Boolean A0C;
    public boolean A0D;

    public static final void A00(C4702MaE c4702MaE) {
        0OP r0;
        0DO r4;
        if (c4702MaE.A0D) {
            return;
        }
        View view = c4702MaE.A05;
        Drawable foreground = view.getForeground();
        C1685LAb c1685LAb = c4702MaE.A08;
        if (foreground != c1685LAb || (r0 = 0OO.A00(view)) == null || (r4 = r0.A00.A0E(519)) == null) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        if (csz.areEqual(c4702MaE.A0A, r4) && c4702MaE.A03 == width && c4702MaE.A02 == height) {
            return;
        }
        c4702MaE.A0A = r4;
        c4702MaE.A03 = width;
        c4702MaE.A02 = height;
        if (c4702MaE.A0C == null) {
            0Wi r1 = c4702MaE.A07;
            c4702MaE.A0C = Boolean.valueOf(r1.A00.A09());
            c4702MaE.A0B = Boolean.valueOf(r1.A00.A08());
        }
        int i = c4702MaE.A01;
        int i2 = r4.A03;
        c1685LAb.setLayerInset(i, 0, 0, 0, height - i2);
        int i3 = r4.A00;
        c1685LAb.setLayerInset(i + 1, 0, height - i3, 0, 0);
        c1685LAb.setLayerInset(i + 2, 0, i2, width - r4.A01, i3);
        c1685LAb.setLayerInset(i + 3, width - r4.A02, i2, 0, i3);
        Iterator it = c4702MaE.A09.iterator();
        while (it.hasNext()) {
            ((Drawable) it.next()).setAlpha(c4702MaE.A00);
        }
        0Wi r2 = c4702MaE.A07;
        r2.A03(false);
        r2.A02(false);
    }

    public final void A01() {
        if (this.A0D) {
            return;
        }
        this.A0D = true;
        View view = this.A05;
        if (view.getViewTreeObserver().isAlive()) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.A06);
        }
        if (view.getForeground() == this.A08) {
            view.setForeground(this.A04);
            Boolean bool = this.A0C;
            if (bool != null) {
                this.A07.A03(bool.booleanValue());
            }
            Boolean bool2 = this.A0B;
            if (bool2 != null) {
                this.A07.A02(bool2.booleanValue());
            }
        }
    }
}
