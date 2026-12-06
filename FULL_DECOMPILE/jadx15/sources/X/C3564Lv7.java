package X;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lv7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3564Lv7 extends 1NX {
    public static final Integer A0A = 0Rv.A15;
    public final 8f6 A00;
    public final 1NX A01;
    public final InterfaceC6707NSb A02;
    public final N6F A03;
    public final String A04;
    public final java.util.Map A05;
    public final Function1 A06;
    public final boolean A07;
    public final Float A08;
    public final Float A09;

    public C3564Lv7(8f6 r1, 1NX r2, InterfaceC6707NSb interfaceC6707NSb, N6F n6f, Float f, Float f2, String str, java.util.Map map, Function1 function1, boolean z) {
        18m.A1A(n6f, interfaceC6707NSb, map);
        this.A03 = n6f;
        this.A02 = interfaceC6707NSb;
        this.A05 = map;
        this.A09 = f;
        this.A00 = r1;
        this.A07 = z;
        this.A04 = str;
        this.A01 = r2;
        this.A08 = f2;
        this.A06 = function1;
    }

    public 1Jx render(2Gk r38) {
        N6F n6f;
        C5152Mhr c5152Mhr;
        csz.A0q(r38, 0);
        r38.A09(2111312953, 0);
        try {
            2Vu r15 = C6564NMm.A01(r38, 164);
            r38.A09(2111312954, 0);
            1Rt r11 = (1Rt) C6568NMq.A00(r38, this, new Object[]{Boolean.valueOf(this.A07)}, 25);
            r38.A07();
            Float f = this.A09;
            long jA03 = Fv3.A03(f != null ? f.floatValue() : AbstractC5346Mmq.A02(r38, MGW.A16));
            if (!AbstractC5253Mkf.A03(r38) || (c5152Mhr = (n6f = this.A03).A04) == null) {
                n6f = this.A03;
                c5152Mhr = n6f.A06;
            }
            Float f2 = this.A08;
            20X r6 = 1Rt.A02;
            1Rt r9 = (f2 != null ? 2QL.A07(2H1.A08(r6, 100.0f), f2.floatValue()) : AbstractC1601L6u.A0U(r6, jA03)).A00(r11);
            String strA00 = C5152Mhr.A00(c5152Mhr);
            if (strA00 == null) {
                strA00 = "";
            }
            Uri uriA04 = 09E.A04(strA00);
            int iFzs = r38.Fzs(jA03);
            float f3 = c5152Mhr.A00;
            float f4 = iFzs;
            if (f3 > 0.0f) {
                f4 = (f4 * c5152Mhr.A01) / f3;
            }
            boolean zA0P = AbstractC5346Mmq.A0P(r38, MGU.A0j);
            String str = this.A04;
            if (str != null) {
                r9 = 2Jv.A07(r9, str);
            }
            ArrayList arrayListA0z = 001.A0z();
            Fqo fqoA03 = 8f3.A03(uriA04, 4NS.A0B(this.A05, 4NS.A0M(new 02y[]{4HX.A0v("meta_ai_max_height", iFzs), 02y.A00("meta_ai_max_width", Float.valueOf(f4))})));
            MC9 mc9 = MC9.PHOTO;
            MFS mfs = n6f.A00;
            ImageView.ScaleType scaleType = (mfs == null || mfs.ordinal() != 2) ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER;
            8f6 r2 = this.A00;
            arrayListA0z.add(new GZk((ColorFilter) null, (Drawable) null, scaleType, new C5634Mt4(r38, r15, zA0P), r2, fqoA03, (1Jx) null, (1Rt) null, mc9, (CharSequence) null, (Object) null, "MetaAIMediaGridItemComponent", (Function1) null, 0, AbstractC5346Mmq.A0P(r38, MGU.A0X), false, true, false, false));
            Integer num = n6f.A01;
            boolean z = num == 0Rv.A00 && 18k.A1Y(18k.A0Z(this.A02), 36319677975706647L);
            if (4HX.A1X(r15) || z) {
                1Rt r12 = Fv5.A0Q(2QL.A0C(2QL.A06(r6), Fv8.A0o()), 100.0f);
                ArrayList arrayListA0z2 = 001.A0z();
                RectF rectF = C3522LuR.A06;
                Float fValueOf = Float.valueOf(100.0f);
                float[] fArr = r2.A04;
                if (fArr == null) {
                    fArr = new float[8];
                }
                AbstractC1601L6u.A1U(fValueOf, arrayListA0z2, fArr);
                arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            if (num == 0Rv.A0C && 18k.A1Y(18k.A0Z(this.A02), 36319677975706647L)) {
                Rect rect = C3223Lpb.A01;
                csz.A0q(r2, 0);
                C3223Lpb c3223Lpb = new C3223Lpb();
                c3223Lpb.A00 = r2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3223Lpb);
            }
            1NX r0 = this.A01;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
