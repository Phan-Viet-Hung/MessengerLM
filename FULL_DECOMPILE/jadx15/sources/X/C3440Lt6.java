package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lt6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3440Lt6 extends 1NX {
    public final int A00;
    public final FbUserSession A01;
    public final MsgrQuicksnapArchive A02;
    public final MigColorScheme A03;
    public final String A04;
    public final Function0 A05;
    public final Function0 A06;
    public final boolean A07;
    public final 1Rt A08;
    public final String A09;

    public C3440Lt6(FbUserSession fbUserSession, 1Rt r2, MsgrQuicksnapArchive msgrQuicksnapArchive, MigColorScheme migColorScheme, String str, String str2, Function0 function0, Function0 function1, int i, boolean z) {
        7Bs.A1O(fbUserSession, msgrQuicksnapArchive, migColorScheme);
        csz.A0j(function0);
        csz.A0l(r2);
        this.A01 = fbUserSession;
        this.A02 = msgrQuicksnapArchive;
        this.A04 = str;
        this.A09 = str2;
        this.A03 = migColorScheme;
        this.A00 = i;
        this.A05 = function0;
        this.A06 = function1;
        this.A08 = r2;
        this.A07 = z;
    }

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        r16.A09(442656516, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r16, L75.A04(81), new Object[0]);
            r16.A09(442656517, 0);
            Drawable drawableA07 = Fv6.A07(r16, C1617L7k.A04(this, 13), new Object[]{Integer.valueOf(this.A03.DCs())});
            1Rt r5 = L8W.A00(2QR.A04(2Jv.A07(Fv8.A0Q(this.A08, this.A00), this.A09), L8W.A03(this, 37)), this, 38);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2IM(Fv7.A0W(1Rt.A02), (2JS) null, (2JR) null, L89.A00(drawableA07, this, gradientDrawableA09, 41)));
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r16.A07();
            throw th;
        }
    }
}
