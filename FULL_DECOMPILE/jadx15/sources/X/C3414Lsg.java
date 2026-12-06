package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lsg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3414Lsg extends 1NX {
    public final FbUserSession A00;
    public final AQE A01;
    public final Function0 A02;
    public final boolean A03;
    public final float A04;
    public final 1Rt A05;
    public final CharSequence A06;
    public final Function1 A07;

    public C3414Lsg(FbUserSession fbUserSession, 1Rt r2, AQE aqe, CharSequence charSequence, Function0 function0, Function1 function1, float f, boolean z) {
        csz.A0n(fbUserSession);
        this.A00 = fbUserSession;
        this.A03 = z;
        this.A01 = aqe;
        this.A04 = f;
        this.A06 = charSequence;
        this.A05 = r2;
        this.A02 = function0;
        this.A07 = function1;
    }

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        r15.A09(-825180783, 0);
        try {
            2Vu r5 = Fv5.A0H(r15, C6566NMo.A07(144));
            r15.A09(-825180782, 0);
            API api = (API) C6569NMr.A02(r15, this, new Object[]{Boolean.valueOf(this.A03), this.A01}, 63);
            r15.A07();
            r15.A09(-825180781, 0);
            Function1 function1A0r = Fv4.A0r(r15, L89.A00(r5, this, r15, 31));
            Drawable drawable = null;
            Drawable drawable2 = api != null ? api.A00 : null;
            if (4HX.A1X(r5) || drawable2 == null) {
                return (1Jx) this.A07.invoke(r15);
            }
            Integer num = api.A06;
            if (num == null || num.intValue() == 0) {
                num = null;
            }
            1Rt r2 = 2QL.A07(2H1.A02(this.A05), this.A04);
            if (num != null) {
                drawable = r15.A0D.A0B.getDrawable(num.intValue());
            }
            1Rt r4 = 20Y.A0T(2Jv.A07(20Y.A02(drawable, r2), this.A06), function1A0r);
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1600L6t.A1L(drawable2, ImageView.ScaleType.FIT_XY, 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), arrayListA0z);
            return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
