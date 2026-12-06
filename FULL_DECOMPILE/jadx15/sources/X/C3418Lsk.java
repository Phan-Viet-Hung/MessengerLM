package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lsk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3418Lsk extends 1NX {
    public static final ViewOutlineProvider A08 = new L7W(0);
    public int A00;
    public int A01;
    public int A02;
    public 1i4 A03;
    public 1Rt A04;
    public MigColorScheme A05;
    public CharSequence A06;
    public String A07;

    public 1Jx render(2Gk r32) {
        TlG tlGA0k;
        float f = Fv5.A0A(Fv3.A0N(r32)).density;
        int i = this.A02;
        float f2 = i * 0.25f * f;
        9A6 r3 = Fv3.A0Z();
        r3.setColor(this.A00);
        r3.setCornerRadius(f2);
        20X r2 = this.A04;
        if (r2 == null) {
            r2 = 1Rt.A02;
        }
        long jA04 = Fv3.A04(i);
        1Rt r4 = 2Jv.A07(AbstractC1602L6v.A0Z(r3, r2, jA04), this.A06);
        int i2 = this.A01;
        if (i2 > 0) {
            r4 = 20Y.A08(A08, r4, Fv3.A04(i2));
        }
        2JS r25 = 2JS.A04;
        2JR r26 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A07;
        if (str == null || QJX.A19(str)) {
            tlGA0k = Fv6.A0k(this.A03, 1zw.A07, Fv4.A0S(1Rt.A02, jA04), 2HT.A0K, this.A05);
        } else {
            tlGA0k = new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.FIT_CENTER, (InterfaceC6733NTb) null, 8f6.A00(f2), 8f3.A04(str, (java.util.Map) null), (5Tr) null, Fv4.A0S(1Rt.A02, jA04), "HatchHitlApprovalCard", 0, false, true, false, false);
        }
        arrayListA0z.add(tlGA0k);
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, r25, r26, (5tT) null, (String) null, arrayListA0z, false);
    }
}
