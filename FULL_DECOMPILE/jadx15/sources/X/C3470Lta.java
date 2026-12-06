package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3470Lta extends 1NX {
    public final float A00;
    public final Drawable A01;
    public final FbUserSession A02;
    public final 1Rt A03;
    public final 1Rt A04;
    public final Photo A05;
    public final String A06;
    public final String A07;
    public final Function0 A08;
    public final 1X4 A09;
    public final boolean A0A;
    public final Hmn A0B;
    public final Integer A0C;

    public C3470Lta(Drawable drawable, FbUserSession fbUserSession, 1Rt r3, 1Rt r4, Photo photo, Hmn hmn, Integer num, String str, String str2, Function0 function0, 1X4 r11, float f, boolean z) {
        this.A05 = photo;
        this.A02 = fbUserSession;
        this.A00 = f;
        this.A0C = num;
        this.A01 = drawable;
        this.A0B = hmn;
        this.A06 = str;
        this.A07 = str2;
        this.A0A = z;
        this.A08 = function0;
        this.A09 = r11;
        this.A04 = r3;
        this.A03 = r4;
    }

    public 1Jx render(2Gk r24) {
        1Rt r2;
        int iIntValue;
        csz.A0q(r24, 0);
        DGA dga = this.A0B;
        if (dga == null) {
            dga = DGA.A00;
        }
        1Rt r6 = 1Rt.A02;
        Float fA0d = 7Bs.A0d();
        1Rt r9 = 2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null);
        1PS r8 = r24.A0D;
        1Rt r10 = 2H1.A0A(r9, 8sO.A01(r8, 2132410387));
        Integer num = this.A0C;
        1Rt r11 = 20Y.A0T(20Y.A02((num == null || (iIntValue = num.intValue()) == 0) ? null : r8.A0B.getDrawable(iIntValue), r10), L89.A00(dga, this, r24, 70));
        Integer num2 = this.A05.A0C;
        if (num2 == null) {
            1Rt r0 = this.A03;
            if (r0 != null) {
                r11 = r11.A00(r0);
            } else {
                r2 = 2H1.A02(r11);
                r11 = 2H1.A0C(r2, 8sO.A01(r8, 2132410465));
            }
        } else {
            1Rt r1 = this.A04;
            if (r1 != null) {
                r2 = r1.A00(r11);
                r11 = 2H1.A0C(r2, 8sO.A01(r8, 2132410465));
            }
        }
        02y[] r3 = Fv8.A1a();
        2JV r12 = 2ZU.A00(this.A01, ImageView.ScaleType.FIT_XY, r11.A00(2QR.A06(2QR.A07(this.A03 == null ? 2QL.A07(r6, this.A00) : r6, C1612L7f.A03(this, 29), 0.0f, 0.0f), C1612L7f.A03(this, 30), 0.0f, 0.0f)), true);
        if (num2 == null) {
            r12 = new 2JV(2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null).A00(this.A04), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
        }
        return Fv3.A0Y(r12, r3, (02y[]) null);
    }
}
