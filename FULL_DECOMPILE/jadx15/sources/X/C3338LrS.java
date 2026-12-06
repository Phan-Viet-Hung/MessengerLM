package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LrS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3338LrS extends 1NX {
    public int A00;
    public 1Rt A01;
    public String A02;
    public Function1 A03;
    public static final long A08 = 2J6.A0d(80);
    public static final long A04 = 2J6.A0E();
    public static final long A06 = 2J6.A0d(28);
    public static final long A07 = 2J6.A0F();
    public static final long A05 = 2J6.A07();

    public 1Jx render(2Gk r37) {
        csz.A0q(r37, 0);
        r37.A09(-1306133260, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r37, new HqV(this, 73), new Object[0]);
            r37.A09(-1306133259, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r37, C6558NMg.A02(r37, 96), new Object[]{7HS.A16});
            1Rt r3 = this.A01;
            long j = A08;
            1Rt r26 = Fv4.A0S(r3, j);
            ArrayList arrayListA0z = 001.A0z();
            Fqo fqoA04 = 8f3.A04(this.A02, (java.util.Map) null);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            8f6 r16 = 8f6.A00(Fv3.A00(r37, A04));
            20X r4 = 1Rt.A02;
            arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, r16, fqoA04, (5Tr) null, Fv4.A0S(r4, j), "ImaginePresetsIntentsAttachmentTray", 0, false, true, false, false));
            2JS r15 = 2JS.A04;
            2JR r17 = 2JR.A03;
            1Rt r10 = 20Y.A0T(Fv4.A0V(Fv3.A0U(AbstractC1602L6v.A0Z(drawableA07, Fv8.A0T(2QL.A06(r4), A05), A06)), r37, 2132029726), new Hqz(this, 127));
            ArrayList arrayListA0z2 = 001.A0z();
            Fv4.A0v(drawableA00, Fv4.A0S(r4, A07), arrayListA0z2);
            arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r17, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r37.A07();
            throw th;
        }
    }
}
