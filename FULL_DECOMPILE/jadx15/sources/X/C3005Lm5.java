package X;

import android.text.Layout;
import app.hushmessenger.extension.MaterialYouTheme;

/* JADX INFO: renamed from: X.Lm5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3005Lm5 extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public 1Rt A04;
    public CharSequence A05;

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        02y[] r2 = Fv9.A1b();
        1PS r1 = r6.A0D;
        2RU r3 = 1Rq.A04(r1, 0);
        CharSequence charSequence = this.A05;
        r3.A1m(charSequence);
        r3.A1y(true);
        r3.A11(1);
        r3.A2K(charSequence);
        r3.A2G(2132410415);
        r3.A23(Layout.Alignment.ALIGN_OPPOSITE);
        int color = this.A02;
        if (color == 0) {
            color = MaterialYouTheme.getColor(r1.A0B, 2132345105);
        }
        r3.A2C(color);
        r3.A1d(2J8.A08, this.A00);
        r3.A1d(2J8.A04, this.A01);
        r3.A1d(2J8.A09, this.A03);
        2Ii.A00(r3, this.A04);
        return AbstractC1601L6u.A0Y(r3.A24(), r2);
    }
}
