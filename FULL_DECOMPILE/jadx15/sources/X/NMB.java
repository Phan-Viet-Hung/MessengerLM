package X;

import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMB extends Vuw implements Function0 {
    public final int $t;
    public final int A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMB(int i, int i2) {
        super(0);
        this.$t = i2;
        this.A00 = i;
    }

    public static Object A00(2Gk r1, Object[] objArr, int i, int i2) {
        return 2Gp.A00(r1, new NMB(i, i2), objArr);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Uri uriA04;
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 19:
                return Fv3.A08(this.A00);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                9A6 r2 = Fv6.A0j();
                r2.setColor(this.A00);
                return r2;
            case 4:
                return 2H1.A00(Fv8.A0R(1Rt.A02, this.A00));
            case 5:
            case 6:
            case 12:
            case 18:
            default:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                AbstractC1602L6v.A1C(gradientDrawableA09, this.A00);
                return gradientDrawableA09;
            case 7:
            case 8:
            case 10:
                return Rln.A00(this.A00);
            case 9:
                int i = this.A00;
                CallerContext callerContext = MW3.A00;
                2Qr r1 = AbstractC1601L6u.A0K();
                r1.A08(2Qt.A01);
                Fv8.A1I(r1, i);
                return Fv3.A0I(r1);
            case 11:
            case 14:
                return Integer.valueOf(this.A00);
            case 13:
                ShapeDrawable shapeDrawableA0B = Fv7.A0B();
                shapeDrawableA0B.setColorFilter(this.A00, PorterDuff.Mode.SRC_IN);
                return shapeDrawableA0B;
            case 15:
                2Qr r3 = HqC.A0K();
                r3.A0M = 8f6.A05;
                int i2 = this.A00;
                r3.A02(i2);
                r3.A0a = true;
                r3.A00(i2);
                r3.A0Y = true;
                return Fv3.A0I(r3);
            case 16:
                int i3 = this.A00;
                9A6 r4 = Fv6.A0j();
                AbstractC1602L6v.A1C(r4, i3);
                return r4;
            case 17:
            case 22:
                9A6 r5 = Fv6.A0j();
                AbstractC1602L6v.A1C(r5, this.A00);
                return r5;
            case 20:
                int i4 = this.A00;
                LE5 le5 = new LE5();
                le5.A00 = i4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return le5;
            case 21:
                int i5 = this.A00;
                Integer num = null;
                if (i5 == -1) {
                    uriA04 = 09E.A04(MVZ.A00.A00.A02);
                    num = 270;
                } else {
                    uriA04 = null;
                }
                return new C3673Lwt(new ed4(uriA04, ImageView.ScaleType.FIT_CENTER, 2QL.A04(Fv7.A0W(1Rt.A02)), Integer.valueOf(i5), num, (Integer) null));
            case 23:
                int i6 = this.A00;
                int iA06 = 1xk.A06(i6, 179);
                int iA07 = 1xk.A06(i6, 10);
                int iA08 = 1xk.A06(i6, 5);
                int i7 = i6 & 16777215;
                return new int[]{iA06, iA07, iA08, i7, i7};
        }
    }
}
