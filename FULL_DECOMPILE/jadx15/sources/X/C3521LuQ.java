package X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LuQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3521LuQ extends 1NX {
    public static final Integer A05 = 0Rv.A0j;
    public final Hq8 A00;
    public final float A01;
    public final C4372MMz A02;
    public final C6403NEb A03;
    public final boolean A04;

    public C3521LuQ(Hq8 hq8, C4372MMz c4372MMz, C6403NEb c6403NEb, boolean z) {
        csz.A0n(c4372MMz);
        this.A02 = c4372MMz;
        this.A03 = c6403NEb;
        this.A00 = hq8;
        this.A04 = z;
        this.A01 = 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    public 1Jx render(2Gk r65) {
        float f;
        LinkedHashMap linkedHashMapA0N;
        int iApplyDimension;
        float f2;
        float f3;
        boolean z;
        C3489Ltt c3489Ltt;
        MO3 mo3A00;
        Float f4;
        java.util.Map map;
        csz.A0q(r65, 0);
        C4834McQ c4834McQ = this.A02.A00;
        Float f5 = c4834McQ.A02;
        float fFloatValue = f5 != null ? f5.floatValue() : 0.0f;
        int iA01 = 18n.A01(c4834McQ.A04);
        int iA02 = 18n.A01(c4834McQ.A05);
        MGY mgy = this.A04 ? MGY.A2g : MGY.A2d;
        r65.A09(1923606470, 0);
        try {
            Uri uri = c4834McQ.A00;
            Integer numValueOf = Integer.valueOf(iA02);
            Integer numValueOf2 = Integer.valueOf(iA01);
            2Vu r18 = C6564NMm.A02(r65, new Object[]{uri, numValueOf, numValueOf2}, 132);
            C6403NEb c6403NEb = this.A03;
            if (c6403NEb == null || (map = c6403NEb.A0V) == null) {
                f = 0.0f;
                linkedHashMapA0N = 4NS.A0N();
            } else {
                linkedHashMapA0N = 18k.A13();
                Iterator itA17 = 001.A17(map);
                while (itA17.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA17);
                    if (!"should_load_placeholder_image".equals(entryA1A.getKey())) {
                        002.A0j(linkedHashMapA0N, entryA1A);
                    }
                }
                f = 0.0f;
            }
            if (fFloatValue == f || iA01 == 0 || iA02 == 0 || uri == null || 4HX.A1X(r18)) {
                20X r5 = 1Rt.A02;
                1Rt r11 = 2QR.A07(r5, C6615NOm.A04(r65, this, 122), f, f);
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A02(r5), 1QN.A01, null, 1RT.A03, mgy, MGV.A05, GqK.A00, c4834McQ.A09, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            Context context = r65.A0D.A0B;
            float fA02 = (c6403NEb == null || (f4 = c6403NEb.A0D) == null) ? AbstractC5346Mmq.A02(r65, MGW.A12) : f4.floatValue();
            if (fFloatValue > f) {
                float f6 = fA02 * this.A01;
                csz.A0q(context, 1);
                iApplyDimension = (int) ((iA01 * TypedValue.applyDimension(2, f6, 7Bs.A0D(context))) / fFloatValue);
            } else {
                iApplyDimension = iA01;
            }
            int i = (iApplyDimension * iA02) / iA01;
            csz.A0o(context);
            float fA00 = iApplyDimension / 18m.A00(context);
            csz.A0o(context);
            float fA01 = i / 18m.A00(context);
            int iA06 = AbstractC5346Mmq.A06(r65, mgy, c6403NEb != null ? c6403NEb.A0S : null);
            if (c6403NEb != null) {
                f2 = c6403NEb.A02;
                f3 = c6403NEb.A01;
            } else {
                f2 = 1.0f;
                f3 = 1.0f;
            }
            if (AbstractC5253Mkf.A03(r65)) {
                f2 = f3;
            }
            r65.A09(1923606471, 0);
            ColorFilter colorFilter = (ColorFilter) 2Gp.A00(r65, new C6513NKn(f2, iA06, 11), new Object[]{Integer.valueOf(iA06), Float.valueOf(f2)});
            r65.A07();
            String strA0I = c4834McQ.A09;
            if (QJX.A19(strA0I) || (mo3A00 = AbstractC4549MUa.A00(MC9.PHOTO)) == null || mo3A00.A00 == null) {
                z = false;
                c3489Ltt = null;
            } else {
                85X.A00();
                if (18k.A1Y(1B2.A09(), 36310503944029156L)) {
                    z = true;
                    c3489Ltt = new C3489Ltt(null, null, Fv3.A0T(), 1QN.A01, null, 1RT.A03, mgy, MGV.A05, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false);
                } else {
                    z = false;
                    c3489Ltt = null;
                }
            }
            if (QJX.A19(strA0I)) {
                strA0I = 2ZT.A0I(r65, 2132029531);
            }
            String strA0I2 = 2ZT.A0I(r65, 2132029532);
            C4713MaP c4713MaPA00 = AbstractC5256Mki.A00(r65);
            r65.A09(1923606472, 0);
            C5633Mt3 c5633Mt3 = (C5633Mt3) 2Gp.A00(r65, C6568NMq.A01(r18, c4713MaPA00, 20), new Object[]{c4713MaPA00, uri, numValueOf, numValueOf2, r18});
            r65.A07();
            r65.A09(1923606473, 0);
            Fqo fqo = (Fqo) 2Gp.A00(r65, new NMM(c4834McQ, i, linkedHashMapA0N, iApplyDimension, 9), new Object[]{uri, linkedHashMapA0N, Integer.valueOf(i), Integer.valueOf(iApplyDimension)});
            r65.A07();
            2JR r17 = 2JR.A03;
            20X r4 = 1Rt.A02;
            Float f7 = c4834McQ.A03;
            1Rt r12 = 2QR.A07(2H1.A0W(r4, ANT.A0U((int) (f7 != null ? f7.floatValue() : 0.0f))), C6615NOm.A04(r65, this, 123), f, f);
            ArrayList arrayListA0z2 = 001.A0z();
            Fv7.A1N(r65, r4, arrayListA0z2, C6612NOj.A03(new GZk(colorFilter, (Drawable) null, ImageView.ScaleType.FIT_CENTER, c5633Mt3, (8f6) null, fqo, c3489Ltt, 2Jv.A07(AbstractC1603L6w.A0H(r4, fA01, fA00), strA0I), MC9.PHOTO, strA0I2, (Object) null, c4834McQ.A07, (Function1) null, 0, true, false, true, false, z), 127));
            return new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r17, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r65.A07();
            throw th;
        }
    }
}
