package X;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3513LuI extends 1NX {
    public Hf7 A00;
    public InterfaceC6707NSb A01;
    public N6F A02;
    public Integer A03;

    public static final float A03(65P r3) {
        MGW mgw;
        DisplayMetrics displayMetricsA0A = Fv5.A0A(r3.BMg());
        int i = (int) (displayMetricsA0A.widthPixels / displayMetricsA0A.density);
        if (i >= 425) {
            mgw = MGW.A0e;
        } else {
            mgw = i >= 375 ? MGW.A0d : MGW.A0c;
        }
        return AbstractC5346Mmq.A02(r3, mgw);
    }

    public static final 8f6 A04(65P r3, Integer num) {
        if (num.intValue() == 0) {
            return 8f6.A05;
        }
        float fA0B = AbstractC1602L6v.A0B(r3.BMg(), AbstractC5346Mmq.A07(r3, MGT.A0F));
        return 8f6.A01(fA0B, fA0B, fA0B, fA0B);
    }

    public 1Jx render(2Gk r41) {
        float fA03;
        float fA04;
        MGW mgw;
        MGW mgw2;
        csz.A0q(r41, 0);
        r41.A09(-1744158404, 0);
        try {
            N6F n6f = this.A02;
            C5152Mhr c5152Mhr = n6f.A06;
            Uri uri = (Uri) C6563NMl.A00(r41, this, new Object[]{c5152Mhr.A05, c5152Mhr.A06, Long.valueOf(c5152Mhr.A02)}, 164);
            r41.A07();
            csz.A0p(uri);
            2JS r34 = 2JS.A07;
            2JR r35 = 2JR.A03;
            20X r5 = 1Rt.A02;
            1Rt r3 = 2H1.A0R(r5, AbstractC5346Mmq.A0K(r41, MGX.A0g));
            Float fA0i = ANR.A0i();
            1Rt r29 = Fv7.A0a(C6612NOj.A00(2QL.A0Q(r3, (1S9) null, fA0i, fA0i, (Float) null), this, 128), 2ZT.A0I(r41, 2132029736));
            ArrayList arrayListA0z = 001.A0z();
            Fqo fqoA03 = 8f3.A03(uri, (java.util.Map) null);
            MC9 mc9 = MC9.PHOTO;
            Integer num = this.A03;
            8f6 r14 = A04(r41, num);
            if (num.intValue() == 2) {
                DisplayMetrics displayMetricsA0A = Fv5.A0A(r41.A0D);
                int i = (int) (displayMetricsA0A.widthPixels / displayMetricsA0A.density);
                if (i >= 425) {
                    mgw2 = MGW.A0h;
                } else {
                    mgw2 = i >= 375 ? MGW.A0g : MGW.A0f;
                }
                fA03 = AbstractC5346Mmq.A02(r41, mgw2);
            } else {
                fA03 = A03(r41);
            }
            1Rt r9 = Fv6.A0J(r5, fA03);
            if (num.intValue() == 2) {
                DisplayMetrics displayMetricsA0A2 = Fv5.A0A(r41.A0D);
                int i2 = (int) (displayMetricsA0A2.widthPixels / displayMetricsA0A2.density);
                if (i2 >= 425) {
                    mgw = MGW.A0k;
                } else {
                    mgw = i2 >= 375 ? MGW.A0j : MGW.A0i;
                }
                fA04 = AbstractC5346Mmq.A02(r41, mgw);
            } else {
                fA04 = A03(r41);
            }
            arrayListA0z.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r14, fqoA03, (1Jx) null, Fv5.A0P(r9, fA04), mc9, (CharSequence) null, (Object) null, "MetaAIRichListItemImageComponent", (Function1) null, 0, AbstractC5346Mmq.A0P(r41, MGU.A0X), false, true, false, false));
            Integer num2 = n6f.A01;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    1Rt r7 = Fv5.A0Q(2QL.A0C(2QL.A06(r5), Fv8.A0o()), 100.0f);
                    ArrayList arrayListA0z2 = 001.A0z();
                    RectF rectF = C3522LuR.A06;
                    Float fValueOf = Float.valueOf(100.0f);
                    float[] fArr = A04(r41, num).A04;
                    if (fArr == null) {
                        fArr = new float[8];
                    }
                    AbstractC1601L6u.A1U(fValueOf, arrayListA0z2, fArr);
                    arrayListA0z.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                } else if (iIntValue == 2) {
                    Rect rect = C3223Lpb.A01;
                    8f6 r0 = A04(r41, num);
                    C3223Lpb c3223Lpb = new C3223Lpb();
                    c3223Lpb.A00 = r0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3223Lpb);
                }
            }
            return new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
