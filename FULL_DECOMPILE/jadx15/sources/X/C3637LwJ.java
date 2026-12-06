package X;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LwJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3637LwJ extends 1NX {
    public static final Integer A07 = 0Rv.A09;
    public static final java.util.Map A08 = 4NS.A0M(new 02y[]{02y.A00("GOOD_FOR_KIDS", 2132029557), 02y.A00("DELIVERY", 2132029554), 02y.A00("TAKEOUT", 2132029574), 02y.A00("CURBSIDE_PICKUP", 2132029553), 02y.A00("IN_STORE_PICKUP", 2132029559), 02y.A00("TAKES_RESERVATIONS", 2132029575), 02y.A00("RESTROOM", 2132029563), 02y.A00("GOOD_FOR_GROUPS", 2132029556), 02y.A00("OUTDOOR_SEATING", 2132029562), 02y.A00("ALLOWS_DOGS", 2132029552), 02y.A00("MENU_FOR_CHILDREN", 2132029561), 02y.A00("DINE_IN", 2132029555), 02y.A00("SERVES_BREAKFAST", 2132029565), 02y.A00("SERVES_LUNCH", 2132029571), 02y.A00("SERVES_DINNER", 2132029570), 02y.A00("SERVES_BEER", 2132029564), 02y.A00("SERVES_WINE", 2132029573), 02y.A00("SERVES_BRUNCH", 2132029566), 02y.A00("SERVES_VEGETARIAN_FOOD", 2132029572), 02y.A00("LIVE_MUSIC", 2132029560), 02y.A00("SERVES_COCKTAILS", 2132029567), 02y.A00("SERVES_DESSERT", 2132029569), 02y.A00("SERVES_COFFEE", 2132029568), 02y.A00("GOOD_FOR_WATCHING_SPORTS", 2132029558)});
    public C4713MaP A00;
    public C4843Mca A01;
    public C4849Mcg A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;

    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:27:0x012a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0174 A[PHI: r2 r10
      0x0174: PHI (r2v1 float) = (r2v0 float), (r2v5 float) binds: [B:3:0x0008, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r10v1 float) = (r10v0 float), (r10v5 float) binds: [B:3:0x0008, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private final 1Jx A03(65P r50, 1Rt r51, 7HS r52, MGY mgy, Integer num, String str, boolean z, boolean z2, boolean z3) {
        MGY mgy2;
        GZk gZkA08;
        MGV mgv;
        MGV mgv2;
        20X r0;
        2JV r8;
        1Rt r11 = r51;
        float f = 20.0f;
        float f2 = 8.0f;
        if (z) {
            f = 28.0f;
            f2 = 16.0f;
            if (z2) {
                mgy2 = MGY.A1W;
            } else {
                mgy2 = mgy;
            }
        } else {
            mgy2 = mgy;
        }
        if (r52 == null && num == null) {
            MGV mgv3 = MGV.A0A;
            MGV mgv4 = MGV.A02;
            if (AbstractC5346Mmq.A0P(r50, MGU.A14)) {
                mgv4 = mgv3;
            }
            return new C3489Ltt(TextUtils.TruncateAt.END, null, r11, 1QN.A07, null, 1RT.A03, mgy2, mgv4, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false);
        }
        int iA06 = AbstractC5346Mmq.A06(r50, mgy, null);
        if (z) {
            r11 = Fv6.A0N(r11, 2J6.A0U());
        }
        2JS r43 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        if (num == null) {
            if (r52 != null) {
                gZkA08 = A08(r50, 2H1.A0M(1Rt.A02, Fv7.A0w(f2)), r52, f, iA06);
            }
            mgv = MGV.A0A;
            mgv2 = MGV.A02;
            if (!AbstractC5346Mmq.A0P(r50, MGU.A14)) {
                mgv = mgv2;
            }
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            r0 = 1Rt.A02;
            arrayListA0z.add(new C3489Ltt(truncateAt, null, 2QL.A0Q(r0, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1QN.A07, null, 1RT.A03, mgy2, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            r8 = new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            if (z3) {
                return r8;
            }
            ArrayList arrayListA0w = 18l.A0w(r8);
            arrayListA0w.add(new 2IP(AbstractC5346Mmq.A0H(r50, 2H1.A0I(Fv5.A0R(r0, 0.5f), Fv7.A0w(f + f2)), MGY.A1N, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
        }
        int iIntValue = num.intValue();
        20X r9 = 1Rt.A02;
        1Rt r27 = Fv7.A0X(r9, f).A00(2H1.A0M(r9, Fv7.A0w(f2)));
        Drawable drawableA0B = AbstractC5346Mmq.A0B(r50, iIntValue);
        8f4 r1 = 8f3.A04;
        csz.A0n(drawableA0B);
        gZkA08 = new GZk(new PorterDuffColorFilter(iA06, PorterDuff.Mode.SRC_IN), (Drawable) null, ImageView.ScaleType.CENTER_INSIDE, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawableA0B), (1Jx) null, r27, (MC9) null, (CharSequence) null, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, true, false, false);
        arrayListA0z.add(gZkA08);
        mgv = MGV.A0A;
        mgv2 = MGV.A02;
        if (!AbstractC5346Mmq.A0P(r50, MGU.A14)) {
            mgv = mgv2;
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        r0 = 1Rt.A02;
        arrayListA0z.add(new C3489Ltt(truncateAt2, null, 2QL.A0Q(r0, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1QN.A07, null, 1RT.A03, mgy2, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        r8 = new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        if (z3) {
            return r8;
        }
        ArrayList arrayListA0w2 = 18l.A0w(r8);
        arrayListA0w2.add(new 2IP(AbstractC5346Mmq.A0H(r50, 2H1.A0I(Fv5.A0R(r0, 0.5f), Fv7.A0w(f + f2)), MGY.A1N, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w2, false);
    }

    private final 2IP A04(65P r40, 1Rt r41, String str, String str2, String str3, float f, float f2, float f3, int i, int i2, int i3, int i4, boolean z) {
        1Rt r10;
        Object next;
        Object next2;
        Object next3 = null;
        if (str2 != null) {
            r10 = 20Y.A0T(Fv7.A0a(1Rt.A02, 2ZT.A0J(r40, String.valueOf(i4 + 1), z ? 2132029578 : 2132029577)), new NOP(r40, this, str2, i4, 1));
        } else {
            r10 = null;
        }
        20X r6 = 1Rt.A02;
        1Rt r4 = 20Y.A0d(Fv4.A0M(new G2i(i), 20Y.A0G(AbstractC1603L6w.A0H(r6, f, f2), i2)), true);
        Iterator it = 18r.A0L(new 1Rt[]{r4, r10, r41}).iterator();
        if (it.hasNext()) {
            next = it.next();
            while (it.hasNext()) {
                next = ((1Rt) next).A00((1Rt) it.next());
            }
        } else {
            next = null;
        }
        1Rt r1 = (1Rt) next;
        if (r1 == null) {
            r1 = r4;
        }
        if (!z) {
            2JS r33 = 2JS.A04;
            2JR r34 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(A08(r40, null, 7HS.A0T, 20.0f, i3));
            arrayListA0z.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, new C5639Mt9(i4, 1, r40, this), 8f6.A00(f3), 8f3.A04(str, (java.util.Map) null), (1Jx) null, Fv5.A0Q(2QL.A06(r6), 100.0f), (MC9) null, (CharSequence) null, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, true, false, false));
            7HS r2 = A07(str3, str2);
            if (r2 != null) {
                arrayListA0z.add(A09(r40, r2, false));
            }
            return new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z, false);
        }
        7HS r3 = A07(str3, str2);
        Iterator it2 = 18r.A0L(new 1Rt[]{r4, r41}).iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            while (it2.hasNext()) {
                next2 = ((1Rt) next2).A00((1Rt) it2.next());
            }
        } else {
            next2 = null;
        }
        1Rt r8 = (1Rt) next2;
        if (r8 != null) {
            r4 = r8;
        }
        1Rt r9 = Fv5.A0Q(2QL.A06(r6), 100.0f);
        Iterator it3 = 18r.A0L(new 1Rt[]{r9, r10}).iterator();
        if (it3.hasNext()) {
            next3 = it3.next();
            while (it3.hasNext()) {
                next3 = ((1Rt) next3).A00((1Rt) it3.next());
            }
        }
        1Rt r12 = (1Rt) next3;
        if (r12 == null) {
            r12 = r9;
        }
        1Rt r11 = r4.A00(20Y.A0G(r6, -16777216));
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new TjU((Drawable) null, r12, (Integer) null, 0Rv.A01, str, str, (Function1) null, 0L, true, true, true));
        if (r3 != null) {
            arrayListA0z2.add(A09(r40, r3, false));
        }
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }

    private final 2JV A05(65P r57, String str, String str2) {
        MGY mgy = AbstractC5346Mmq.A0P(r57, MGU.A0z) ? MGY.A2d : MGY.A2p;
        1Rt r45 = 2H1.A0N(1Rt.A02, Fv6.A0t());
        2JS r50 = 2JS.A04;
        2JR r51 = 2JR.A08;
        ArrayList arrayListA0z = 001.A0z();
        MGV mgv = MGV.A0A;
        MGV mgv2 = MGV.A02;
        MGU mgu = MGU.A14;
        MGV mgv3 = mgv2;
        if (AbstractC5346Mmq.A0P(r57, mgu)) {
            mgv3 = mgv;
        }
        1QN r9 = 1QN.A07;
        1RT r11 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(null, null, null, r9, null, r11, mgy, mgv3, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (AbstractC5346Mmq.A0P(r57, mgu)) {
            mgv2 = mgv;
        }
        arrayListA0z.add(new C3489Ltt(null, null, null, r9, null, r11, MGY.A2p, mgv2, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, r51, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2JV A06(65P r56, String str, String str2) {
        float fA02 = AbstractC5346Mmq.A02(r56, MGW.A1b);
        int iA06 = AbstractC5346Mmq.A06(r56, MGY.A29, null);
        20X r7 = 1Rt.A02;
        1Rt r0 = 2QL.A06(r7);
        long jA07 = ANS.A07();
        1Rt r44 = 2H1.A02(AbstractC1603L6w.A0K(r0, jA07));
        2JS r38 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new 2IP(2H1.A02(2QL.A0O(2QL.A06(r7), 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1603L6w.A0q(new int[]{iA06, 16777215 & iA06}), false));
        1Rt r33 = Fv6.A0X(2H1.A02(r7), 2J6.A0T());
        ArrayList arrayListA0z2 = 001.A0z();
        if (str2 != null && !QJX.A19(str2)) {
            arrayListA0z2.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str2, (java.util.Map) null), (1Jx) null, 2QL.A0Q(Fv7.A0X(r7, fA02), (1S9) null, (Float) null, ANR.A0i(), (Float) null), (MC9) null, (CharSequence) null, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, true, false, false));
        }
        if (str != null && !QJX.A19(str)) {
            MGV mgv = MGV.A0s;
            MGV mgv2 = MGV.A1H;
            if (AbstractC5346Mmq.A0P(r56, MGU.A14)) {
                mgv2 = mgv;
            }
            MGY mgy = MGY.A06;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Float fA0d = 7Bs.A0d();
            1Rt r1 = 2QL.A0Q(r7, (1S9) null, fA0d, fA0d, (Float) null);
            if (str2 != null && !QJX.A19(str2)) {
                jA07 = 2J6.A0O();
            }
            arrayListA0z2.add(new C3489Ltt(truncateAt, null, Fv6.A0V(r1, jA07), 1QN.A07, null, 1RT.A03, mgy, mgv2, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        arrayListA0z.add(new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 7HS A07(String str, String str2) {
        if (str != null) {
            String strA15 = 4HW.A15(str);
            if (!strA15.startsWith("ig")) {
                if (!strA15.startsWith("fb")) {
                }
                return 7HS.A02;
            }
            return 7HS.A05;
        }
        if (str2 == null) {
            return null;
        }
        String strA16 = 4HW.A15(str2);
        if (!QJX.A1F(strA16, 000.A00(147))) {
            if (!QJX.A1F(strA16, 000.A00(291))) {
                return null;
            }
            return 7HS.A02;
        }
        return 7HS.A05;
    }

    public static final GZk A08(65P r16, 1Rt r17, 7HS r18, float f, int i) {
        20X r0 = 1Rt.A02;
        long jA03 = Fv3.A03(f);
        1Rt r1 = 2H1.A0E(r0, jA03);
        1Rt r9 = r17 != null ? 2H1.A09(r1, jA03).A00(r17) : 2H1.A09(r1, jA03);
        return new GZk(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN), (Drawable) null, ImageView.ScaleType.CENTER_INSIDE, (InterfaceC6733NTb) null, (8f6) null, AbstractC5346Mmq.A0G(r16, r18, null), (1Jx) null, r9, (MC9) null, (CharSequence) null, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, true, false, false);
    }

    public static final GZk A09(65P r17, 7HS r18, boolean z) {
        1Rt r4 = Fv4.A0S(AbstractC1600L6t.A0S(), 2J6.A0Z());
        long jA0T = 2J6.A0T();
        1S9 r1 = 1S9.A06(jA0T);
        1S9 r0 = 1S9.A06(jA0T);
        1Rt r8 = z ? 2QL.A0G(r4, r1, r0) : 2QL.A0H(r4, r1, r0);
        return new GZk(AbstractC5346Mmq.A0A(r17, MGY.A06), (Drawable) null, ImageView.ScaleType.CENTER_INSIDE, (InterfaceC6733NTb) null, (8f6) null, AbstractC5346Mmq.A0G(r17, r18, null), (1Jx) null, r8, (MC9) null, (CharSequence) null, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, false, false, false);
    }

    public static final MGY A0A(65P r1) {
        return AbstractC5346Mmq.A0P(r1, MGU.A12) ? MGY.A2p : MGY.A2d;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A0B(65P r1, MCM mcm) throws 0Up {
        int i;
        switch (mcm.ordinal()) {
            case 0:
                return "";
            case TonePalette.NEUTRAL /* 1 */:
                i = 2132029545;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2132029543;
                break;
            case 3:
                i = 2132029547;
                break;
            case 4:
                i = 2132029548;
                break;
            case 5:
                i = 2132029546;
                break;
            case 6:
                i = 2132029542;
                break;
            case 7:
                i = 2132029544;
                break;
            default:
                throw 18k.A1A();
        }
        return 2ZT.A0I(r1, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:304:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:314:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:378:0x0e4e  */
    /* JADX WARN: Code duplicated, block: B:380:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:382:0x0e58  */
    /* JADX WARN: Code duplicated, block: B:384:0x0e5f  */
    /* JADX WARN: Code duplicated, block: B:387:0x0e64  */
    /* JADX WARN: Code duplicated, block: B:390:0x0e84  */
    /* JADX WARN: Code duplicated, block: B:396:0x0ecb  */
    /* JADX WARN: Code duplicated, block: B:406:0x0f02  */
    /* JADX WARN: Code duplicated, block: B:408:0x0f06  */
    /* JADX WARN: Code duplicated, block: B:417:0x0f47  */
    /* JADX WARN: Code duplicated, block: B:431:0x0fbf  */
    /* JADX WARN: Code duplicated, block: B:433:0x0fcc A[PHI: r2
      0x0fcc: PHI (r2v18 java.lang.String) = (r2v25 java.lang.String), (r2v27 java.lang.String) binds: [B:375:0x0e48, B:362:0x0e21] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:482:0x117f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    /* JADX WARN: Instruction removed from duplicated block: B:378:0x0e4e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:382:0x0e58, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:406:0x0f02, please report this as an issue */
    public 1Jx render(2Gk r122) throws 0S4 {
        String str;
        1QN r73;
        String str2;
        ArrayList arrayListA02;
        2IP r0;
        List listA1K;
        2IP r1;
        String strA0I;
        String str3;
        String str4;
        String str5;
        boolean z;
        boolean z2;
        float f;
        ArrayList arrayListA0z;
        MGV mgv;
        MGV mgv2;
        Uri uriA07;
        String host;
        boolean z3;
        7HS r58;
        List listA0D;
        String str6;
        String strA12;
        int i;
        2IP r2;
        String str7;
        2IP r3;
        MCM mcm;
        7HS r4;
        1S9 r40;
        2JS r42;
        String strA0b;
        Integer num;
        String strA01;
        int iIntValue;
        2JV r5;
        String str8;
        1QN r37;
        2IP c3489Ltt;
        1S9 r35;
        2JS r38;
        2IP c3489Ltt2;
        int i2;
        Integer num2;
        02y r6;
        Object obj;
        csz.A0q(r122, 0);
        C4849Mcg c4849Mcg = this.A02;
        if ((c4849Mcg == null || (str = c4849Mcg.A0S) == null) && (str = this.A01.A0E) == null) {
            str = "";
        }
        r122.A09(-218065183, 0);
        try {
            AbstractC5189MiZ.A01(r122, C6562NMk.A04(r122, 4), new Object[]{Unit.INSTANCE});
            r122.A07();
            r122.A09(-218065182, 0);
            2Vu r32 = C6564NMm.A01(r122, 163);
            20X r7 = 1Rt.A02;
            1Rt r109 = 2QR.A07(2H1.A08(r7, 100.0f), C6615NOm.A04(r122, this, 133), 0.0f, 0.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            C4849Mcg c4849Mcg2 = this.A02;
            1Rt r8 = 2H1.A08(r7, 100.0f);
            long jA0c = 2J6.A0c(16.0f);
            1Rt r99 = Fv6.A0O(r8, jA0c);
            1Rz r28 = Fv3.A0a();
            MGU mgu = MGU.A0y;
            boolean zA0P = AbstractC5346Mmq.A0P(r122, mgu);
            long jA0X = 2J6.A0X();
            1Rt r9 = ANS.A0P(r7, jA0X);
            MGV mgv3 = MGV.A0t;
            MGY mgy = MGY.A2d;
            if (zA0P) {
                r73 = 1QN.A01;
                r9 = 2H1.A08(r9, 100.0f);
            } else {
                r73 = 1QN.A07;
            }
            1RT r75 = 1RT.A03;
            GqK gqK = GqK.A00;
            r28.A00(new C3489Ltt(null, null, r9, r73, null, r75, mgy, mgv3, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            if (c4849Mcg2 != null) {
                MGU mgu2 = MGU.A10;
                boolean zA0P2 = AbstractC5346Mmq.A0P(r122, mgu2);
                boolean zA0P3 = AbstractC5346Mmq.A0P(r122, mgu);
                Integer num3 = c4849Mcg2.A0E;
                String strA03 = num3 != null ? C5337Mmh.A03(num3) : null;
                ArrayList arrayListA0v = ANS.A0v(c4849Mcg2.A0F);
                if (strA03 != null) {
                    arrayListA0v.add(strA03);
                }
                String strA14 = QJb.A14(" · ", "", "", arrayListA0v);
                ArrayList arrayListA0z3 = 001.A0z();
                Double d = c4849Mcg2.A06;
                if (d != null) {
                    double dDoubleValue = d.doubleValue();
                    long j = (long) dDoubleValue;
                    arrayListA0z3.add(0SF.A0b("★ ", dDoubleValue == ((double) j) ? String.valueOf(j) : String.format("%.1f", Dhh.A1b(d, 1))));
                }
                Dhi.A1F(strA14, arrayListA0z3);
                if (zA0P2 && (r6 = C5337Mmh.A08(r122, c4849Mcg2)) != null && (obj = r6.first) != null) {
                    arrayListA0z3.add(obj);
                }
                String strA15 = QJb.A14(" · ", "", "", arrayListA0z3);
                if (strA15.length() == 0) {
                    r35 = null;
                    r38 = null;
                    c3489Ltt = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    1Rt r10 = ANS.A0P(r7, 2J6.A0O());
                    MGV mgv4 = MGV.A0o;
                    MGV mgv5 = MGV.A02;
                    if (AbstractC5346Mmq.A0P(r122, MGU.A14)) {
                        mgv5 = mgv4;
                    }
                    MGY mgy2 = MGY.A2p;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    if (zA0P3) {
                        r37 = 1QN.A01;
                        r10 = 2H1.A08(r10, 100.0f);
                    } else {
                        r37 = 1QN.A07;
                    }
                    r35 = null;
                    r38 = null;
                    c3489Ltt = new C3489Ltt(truncateAt, null, r10, r37, null, r75, mgy2, mgv5, gqK, strA15, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                }
                r28.A00(c3489Ltt);
                Boolean bool = true;
                if ((bool.equals(c4849Mcg2.A04) || ((num2 = c4849Mcg2.A0D) != null && num2 != 0Rv.A0N)) && !AbstractC5346Mmq.A0P(r122, mgu2)) {
                    02y r11 = C5337Mmh.A08(r122, c4849Mcg2);
                    if (r11 == null) {
                        c3489Ltt2 = new 2IP(r7, r35, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                    } else {
                        String str9 = (String) r11.first;
                        int iA0D = AbstractC1602L6v.A0D(r11);
                        String str10 = c4849Mcg2.A0J;
                        String strA0J = null;
                        if (str10 != null && !bool.equals(c4849Mcg2.A04)) {
                            String strA04 = C5337Mmh.A04(str10);
                            Integer num4 = c4849Mcg2.A0A;
                            if (num4 != null) {
                                int iIntValue2 = num4.intValue();
                                if (iIntValue2 != 0) {
                                    i2 = iIntValue2 == 1 ? 2132029540 : 2132029581;
                                }
                                strA0J = 2ZT.A0J(r122, strA04, i2);
                            }
                        }
                        SpannableStringBuilder spannableStringBuilderA00 = C5337Mmh.A00("", str9, strA0J, iA0D);
                        MGV mgv6 = MGV.A0o;
                        MGV mgv7 = MGV.A02;
                        if (AbstractC5346Mmq.A0P(r122, MGU.A14)) {
                            mgv7 = mgv6;
                        }
                        c3489Ltt2 = new C3489Ltt(null, r35, ANS.A0P(r7, 2J6.A0O()), 1QN.A07, r38, r75, MGY.A2p, mgv7, gqK, spannableStringBuilderA00, null, null, null, null, null, 0, 0, 0, false, false, false, false);
                    }
                    r28.A00(c3489Ltt2);
                }
            }
            C5337Mmh c5337Mmh = C5337Mmh.A00;
            C4843Mca c4843Mca = this.A01;
            if (c5337Mmh.A09(c4843Mca, c4849Mcg2)) {
                C4849Mcg c4849Mcg3 = this.A02;
                if (c4849Mcg3 != null) {
                    String str11 = c4849Mcg3.A0L;
                    boolean z4 = true;
                    boolean z5 = ((str11 == null || QJX.A19(str11)) && ((str8 = c4849Mcg3.A0K) == null || QJX.A19(str8))) ? false : true;
                    String str12 = c4849Mcg3.A0T;
                    if (str12 != null && !QJX.A19(str12)) {
                        z4 = false;
                    }
                    if (z5 || !z4) {
                        long jA09 = AbstractC5346Mmq.A09(r122, MGX.A1F);
                        1Rt r51 = 2H1.A08(ANS.A0P(r7, jA0X), 100.0f);
                        2JS r56 = 2JS.A04;
                        ArrayList arrayListA0z4 = 001.A0z();
                        Float fA0d = 7Bs.A0d();
                        1Rt r59 = 2QL.A0Q(r7, Fv8.A0o(), fA0d, fA0d, (Float) null);
                        if (!z4) {
                            ArrayList arrayListA0z5 = 001.A0z();
                            String strA0I2 = 2ZT.A0I(r122, 2132029587);
                            Integer num5 = 0Rv.A00;
                            arrayListA0z5.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I2, num5, num5, num5, 4, 4, C6562NMk.A04(this, 2), true, false));
                            arrayListA0z4.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                            if (z5) {
                                arrayListA0z4.add(new 2IP(2H1.A0E(r7, jA09), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                                ArrayList arrayListA0z6 = 001.A0z();
                                String strA0I3 = 2ZT.A0I(r122, 2132029539);
                                Integer num6 = 0Rv.A00;
                                arrayListA0z6.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I3, num6, 0Rv.A0N, num6, 4, 4, C6562NMk.A04(this, 3), true, false));
                                arrayListA0z4.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                            }
                        } else if (z5) {
                            ArrayList arrayListA0z7 = 001.A0z();
                            String strA0I4 = 2ZT.A0I(r122, 2132029539);
                            Integer num7 = 0Rv.A00;
                            arrayListA0z7.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I4, num7, 0Rv.A0N, num7, 4, 4, C6562NMk.A04(this, 3), true, false));
                            arrayListA0z4.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                        }
                        r5 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r56, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                    } else {
                        r5 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                    }
                } else {
                    r5 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                }
                r28.A00(r5);
            }
            if (((c4849Mcg2 != null && (((str2 = c4849Mcg2.A0O) != null && !QJX.A19(str2)) || ((str2 = c4849Mcg2.A0G) != null && !QJX.A19(str2)))) || (str2 = c4843Mca.A0A) != null) && !QJX.A19(str2)) {
                int i3 = 4HX.A1X(r32) ? 4 : 0;
                MGV mgv8 = MGV.A0n;
                MGV mgv9 = MGV.A02;
                if (AbstractC5346Mmq.A0P(r122, MGU.A14)) {
                    mgv9 = mgv8;
                }
                r28.A00(new C3489Ltt(TextUtils.TruncateAt.END, null, C6612NOj.A00(Fv3.A0U(2Jv.A08(ANS.A0P(r7, 2J6.A0Z()), 2ZT.A0I(r122, 4HX.A1X(r32) ? 2132029550 : 2132029551))), r32, 133), 1QN.A07, null, r75, A0A(r122), mgv9, gqK, str2, null, null, null, null, null, i3, 0, 0, false, false, false, false));
            }
            if (c4849Mcg2 != null) {
                List list = c4849Mcg2.A0h;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((MQ6) it.next()).A04 != null) {
                            List list2 = c4849Mcg2.A0h;
                            ArrayList arrayListA0z8 = 001.A0z();
                            for (Object obj2 : list2) {
                                if (((MQ6) obj2).A04 != null) {
                                    arrayListA0z8.add(obj2);
                                }
                            }
                            if (AbstractC5346Mmq.A0P(r122, MGU.A0x)) {
                                ArrayList arrayListA0z9 = 001.A0z();
                                for (Object obj3 : arrayListA0z8) {
                                    MQ6 mq6 = (MQ6) obj3;
                                    if (A07(mq6.A07, mq6.A05) != null) {
                                        arrayListA0z9.add(obj3);
                                    }
                                }
                                arrayListA0z8 = arrayListA0z9;
                            }
                            if (arrayListA0z8.isEmpty()) {
                                r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                            } else if (AbstractC5346Mmq.A0P(r122, MGU.A13)) {
                                float fA02 = AbstractC5346Mmq.A02(r122, MGW.A1d);
                                float fA03 = AbstractC5346Mmq.A02(r122, MGW.A1c);
                                float fA04 = AbstractC5346Mmq.A03(r122, MGX.A13);
                                int iA02 = Fv5.A02(r122, AbstractC5346Mmq.A00(r122, MGT.A0W));
                                int iA06 = AbstractC5346Mmq.A06(r122, MGY.A2j, null);
                                int iA07 = AbstractC5346Mmq.A06(r122, MGY.A2n, null);
                                long jA0c2 = 2J6.A0c(-16.0f);
                                1Rt r111 = 2H1.A0r(r7, 1S9.A06(jA0c2), 1S9.A06(jA0X), 1S9.A06(jA0c2));
                                ArrayList arrayListA0z10 = 001.A0z();
                                8ej r41 = AbstractC1603L6w.A0R(r122, Fv7.A0w(fA04), jA0c);
                                1Rt r45 = ANS.A0P(r7, 2J6.A0T());
                                int i4 = 0;
                                long jA07 = ANS.A07();
                                1PS r13 = r122.A0D;
                                04s r12 = r13.A03.A01;
                                XTE xte = r12.A06;
                                boolean z6 = r12.A0O;
                                boolean z7 = r12.A0g;
                                Integer num8 = 0Rv.A00;
                                8ek r14 = Fv3.A0b(r13);
                                for (Object obj4 : arrayListA0z8) {
                                    int i5 = i4 + 1;
                                    if (i4 < 0) {
                                        3Bc.A0L();
                                        throw 0S4.createAndThrow();
                                    }
                                    MQ6 mq7 = (MQ6) obj4;
                                    String str13 = mq7.A04;
                                    if (str13 != null) {
                                        String strA0V = 0SF.A0V("reel_", i4);
                                        String str14 = mq7.A03;
                                        boolean zEquals = "video".equals(str14 != null ? 4HW.A15(str14) : null);
                                        String str15 = mq7.A05;
                                        String str16 = mq7.A07;
                                        String str17 = mq7.A09;
                                        String str18 = mq7.A06;
                                        Object next = null;
                                        1Rt r15 = str15 != null ? 20Y.A0T(Fv7.A0a(r7, 2ZT.A0J(r14, String.valueOf(i4 + 1), zEquals ? 2132029578 : 2132029577)), new NOP(r14, this, str15, i4, 2)) : null;
                                        1Rt r16 = Fv7.A0R(new G2i(iA02), 20Y.A0G(AbstractC1603L6w.A0H(r7, fA02, fA03), iA06));
                                        1Rt r87 = Fv5.A0Q(2QL.A06(r7), 100.0f);
                                        7HS r17 = A07(str16, str15);
                                        boolean z8 = ((str17 == null || QJX.A19(str17)) && (str18 == null || QJX.A19(str18))) ? false : true;
                                        Iterator it2 = 18r.A0L(new 1Rt[]{r16, r15}).iterator();
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            while (it2.hasNext()) {
                                                next = ((1Rt) next).A00((1Rt) it2.next());
                                            }
                                        }
                                        1Rt r18 = (1Rt) next;
                                        if (r18 == null) {
                                            r18 = r16;
                                        }
                                        if (zEquals) {
                                            1Rt r47 = r18.A00(20Y.A0G(r7, -16777216));
                                            2JS r52 = 2JS.A04;
                                            2JR r53 = 2JR.A03;
                                            ArrayList arrayListA0z11 = 001.A0z();
                                            arrayListA0z11.add(new TjU((Drawable) null, r87, (Integer) null, 0Rv.A01, str13, str13, (Function1) null, 0L, true, true, true));
                                            if (z8) {
                                                arrayListA0z11.add(A06(r14, str17, str18));
                                            }
                                            if (r17 != null) {
                                                arrayListA0z11.add(A09(r14, r17, true));
                                            }
                                            r3 = new 2IP(r47, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z11, false);
                                        } else {
                                            2JS r54 = 2JS.A04;
                                            2JR r55 = 2JR.A03;
                                            ArrayList arrayListA0z12 = 001.A0z();
                                            arrayListA0z12.add(A08(r14, null, 7HS.A0T, 20.0f, iA07));
                                            arrayListA0z12.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A00(iA02), 8f3.A04(str13, (java.util.Map) null), (1Jx) null, r87, (MC9) null, (CharSequence) null, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, true, false, false));
                                            if (z8) {
                                                arrayListA0z12.add(A06(r14, str17, str18));
                                            }
                                            if (r17 != null) {
                                                arrayListA0z12.add(A09(r14, r17, true));
                                            }
                                            r3 = new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z12, false);
                                        }
                                        8ek.A02(r3, r14, strA0V);
                                    }
                                    i4 = i5;
                                }
                                arrayListA0z10.add(new 8er((6C6) null, r41, (5yA) null, (9S6) null, (2Cj) null, r45, (2rI) null, (5pK) null, 9Pv.A07(r13, xte, AbstractC1601L6u.A03(r13, 1, jA07), z6, z7), r14.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num8, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                                r2 = new 2IP(r111, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
                            } else {
                                long jA0T = 2J6.A0T();
                                float fA00 = Fv3.A00(r122, jA0T);
                                int iA08 = AbstractC5346Mmq.A06(r122, MGY.A2j, null);
                                int iA09 = AbstractC5346Mmq.A06(r122, MGY.A2n, null);
                                int iFzs = r122.Fzs(jA0T);
                                1PS r19 = r122.A0D;
                                DisplayMetrics displayMetricsA0D = 7Bs.A0D(r19.A0B);
                                float f2 = (displayMetricsA0D.widthPixels / displayMetricsA0D.density) * 0.4f;
                                float f3 = (2.0f * f2) + 4.0f;
                                String str19 = ((MQ6) QJb.A0x(arrayListA0z8)).A03;
                                boolean zEquals2 = "video".equals(str19 != null ? 4HW.A15(str19) : null);
                                long jA0c3 = 2J6.A0c(-16.0f);
                                1Rt r80 = 2H1.A0r(r7, 1S9.A06(jA0c3), 1S9.A06(jA0X), 1S9.A06(jA0c3));
                                ArrayList arrayListA0z13 = 001.A0z();
                                long jA0c4 = 2J6.A0c(4.0f);
                                8ej r36 = 8ei.A00(r122, (1S9) null, 1S9.A06(jA0c4), 1S9.A06(jA0c), 1S9.A06(jA0c));
                                1Rt r43 = ANS.A0P(r7, jA0T);
                                long jA08 = ANS.A07();
                                6C6 r39 = 8et.A0U;
                                04s r20 = r19.A03.A01;
                                XTE xte2 = r20.A06;
                                boolean z9 = r20.A0O;
                                boolean z10 = r20.A0g;
                                Integer num9 = 0Rv.A00;
                                8ek r110 = Fv3.A0b(r19);
                                if (zEquals2) {
                                    MQ6 mq8 = (MQ6) arrayListA0z8.get(0);
                                    String str20 = mq8.A04;
                                    if (str20 != null) {
                                        8ek.A02(A04(r110, null, str20, mq8.A05, mq8.A07, (9.0f * f3) / 16.0f, f3, fA00, iFzs, iA08, iA09, 0, true), r110, "video_0");
                                    }
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                while (i < arrayListA0z8.size()) {
                                    MQ6 mq9 = (MQ6) arrayListA0z8.get(i);
                                    int i6 = i + 1;
                                    MQ6 mq10 = i6 < arrayListA0z8.size() ? (MQ6) arrayListA0z8.get(i6) : null;
                                    String strA0V2 = 0SF.A0V("col_", i);
                                    1Rt r44 = AbstractC1603L6w.A0H(r7, f2, f3);
                                    ArrayList arrayListA0z14 = 001.A0z();
                                    String str21 = mq9.A04;
                                    if (str21 != null) {
                                        String str22 = mq9.A03;
                                        arrayListA0z14.add(A04(r110, null, str21, mq9.A05, mq9.A07, f2, f2, fA00, iFzs, iA08, iA09, i, "video".equals(str22 != null ? 4HW.A15(str22) : null)));
                                    }
                                    if (mq10 != null && (str7 = mq10.A04) != null) {
                                        String str23 = mq10.A03;
                                        arrayListA0z14.add(A04(r110, ANS.A0P(r7, jA0c4), str7, mq10.A05, mq10.A07, f2, f2, fA00, iFzs, iA08, iA09, i6, "video".equals(str23 != null ? 4HW.A15(str23) : null)));
                                    }
                                    8ek.A02(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z14, false), r110, strA0V2);
                                    i += 2;
                                }
                                arrayListA0z13.add(new 8er(r39, r36, (5yA) null, (9S6) null, (2Cj) null, r43, (2rI) null, (5pK) null, 9Pv.A07(r19, xte2, AbstractC1601L6u.A03(r19, 1, jA08), z9, z10), r110.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num9, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                                r2 = new 2IP(r80, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false);
                            }
                            r28.A00(r2);
                            break;
                        }
                    }
                }
                ArrayList arrayListA0z15 = 001.A0z();
                for (Object obj5 : list) {
                    String str24 = ((MQ6) obj5).A08;
                    if (str24 != null && !QJX.A19(str24)) {
                        arrayListA0z15.add(obj5);
                    }
                }
                if (!arrayListA0z15.isEmpty()) {
                    int iA010 = AbstractC5346Mmq.A06(r122, MGY.A2j, null);
                    int iA011 = AbstractC5346Mmq.A06(r122, MGY.A2n, null);
                    boolean zA0P4 = AbstractC5346Mmq.A0P(r122, MGU.A11);
                    1Rt r81 = ANS.A0P(r7, 2J6.A0Z());
                    ArrayList arrayListA0z16 = 001.A0z();
                    String strA0I5 = 2ZT.A0I(r122, 2132029582);
                    MGV mgv10 = MGV.A0r;
                    MGY mgyA0A = A0A(r122);
                    1QN r310 = 1QN.A07;
                    String str25 = null;
                    MC9 mc9 = null;
                    CharSequence charSequence = null;
                    arrayListA0z16.add(new C3489Ltt(null, null, null, r310, null, r75, mgyA0A, mgv10, gqK, strA0I5, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    int i7 = 0;
                    for (Object obj6 : QJb.A1S(arrayListA0z15, 3)) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        MQ6 mq11 = (MQ6) obj6;
                        String str26 = mq11.A08;
                        if (str26 != null) {
                            1Rt r510 = Fv6.A0N(2H1.A0N(r7, Fv7.A0w(i7 == 0 ? 16.0f : 12.0f)), 2J6.A0T());
                            2JS r63 = 2JS.A07;
                            ArrayList arrayListA0z17 = 001.A0z();
                            String str27 = mq11.A06;
                            if (str27 == null) {
                                str27 = mq11.A04;
                            }
                            String str28 = mq11.A07;
                            String str29 = mq11.A05;
                            if (zA0P4) {
                                7HS r21 = A07(str28, str29);
                                if (r21 == null) {
                                    r4 = null;
                                } else {
                                    int iOrdinal = r21.ordinal();
                                    if (iOrdinal == 4) {
                                        r4 = 7HS.A06;
                                    } else if (iOrdinal == 0) {
                                        r4 = 7HS.A04;
                                    } else {
                                        r4 = null;
                                    }
                                }
                            } else {
                                r4 = A07(str28, str29);
                            }
                            long jA0N = 2J6.A0N();
                            1Rt r65 = 2QL.A0Q(Fv4.A0S(r7, jA0N), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                            ArrayList arrayListA0z18 = 001.A0z();
                            if (str27 != null) {
                                r40 = null;
                                r42 = null;
                                arrayListA0z18.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str27, (java.util.Map) null), (1Jx) null, Fv4.A0S(r7, jA0N), mc9, charSequence, (Object) null, "MetaAIMapPlaceDetails", (Function1) null, 0, true, false, true, false, false));
                            } else {
                                ShapeDrawable shapeDrawableA0B = Fv7.A0B();
                                AbstractC1600L6t.A1M(shapeDrawableA0B, iA010);
                                2JS r46 = 2JS.A04;
                                2JR r48 = 2JR.A03;
                                1Rt r311 = AbstractC1602L6v.A0Z(shapeDrawableA0B, r7, jA0N);
                                ArrayList arrayListA0z19 = 001.A0z();
                                AbstractC1601L6u.A1R(Fv4.A0S(r7, 2J6.A0Y()), 7HS.A0T, Integer.valueOf(iA011), arrayListA0z19);
                                r40 = null;
                                r42 = null;
                                arrayListA0z18.add(new 2IP(r311, (1S9) null, (1S9) null, (2JS) null, r46, r48, (5tT) null, str25, arrayListA0z19, false));
                            }
                            if (r4 != null) {
                                ShapeDrawable shapeDrawableA0B2 = Fv7.A0B();
                                shapeDrawableA0B2.getPaint().setColor(AbstractC5346Mmq.A06(r122, MGY.A3K, null));
                                2JS r49 = 2JS.A04;
                                2JR r410 = 2JR.A03;
                                1Rt r312 = 2QL.A06(Fv8.A0U(AbstractC1602L6v.A0Z(shapeDrawableA0B2, r7, 2J6.A0Y()), 2J6.A0d(-2)));
                                ArrayList arrayListA0z20 = 001.A0z();
                                AbstractC1601L6u.A1R(Fv4.A0S(r7, jA0c), r4, null, arrayListA0z20);
                                arrayListA0z18.add(new 2IP(r312, r40, (1S9) null, r42, r49, r410, (5tT) null, (String) null, arrayListA0z20, false));
                            }
                            1Rt r66 = Fv6.A0V(2QL.A0Q(r7, (1S9) null, AbstractC1604L6x.A0a(new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z18, false), arrayListA0z17), (Float) null, (Float) null), 2J6.A0U());
                            ArrayList arrayListA0z21 = 001.A0z();
                            str25 = null;
                            mc9 = null;
                            charSequence = null;
                            arrayListA0z21.add(new C3489Ltt(TextUtils.TruncateAt.END, null, null, r310, null, r75, mgy, MGV.A0q, gqK, str26, null, null, null, null, null, 2, 0, 0, false, false, false, false));
                            Resources resourcesA08 = Fv7.A08(r122);
                            ArrayList arrayListA0z22 = 001.A0z();
                            String str30 = mq11.A09;
                            if (str30 == null || QJX.A19(str30)) {
                                strA0b = mq11.A07;
                                if (strA0b != null && !QJX.A19(strA0b)) {
                                }
                                num = mq11.A00;
                                if (num != null && (iIntValue = num.intValue()) > 0) {
                                    String quantityString = resourcesA08.getQuantityString(2131886339, iIntValue, num);
                                    csz.A0a(quantityString);
                                    arrayListA0z22.add(quantityString);
                                }
                                strA01 = 39B.A01(" · ", arrayListA0z22);
                                if (strA01.length() > 0) {
                                    arrayListA0z21.add(new C3489Ltt(null, null, null, r310, null, r75, MGY.A2p, MGV.A0p, gqK, strA01, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                                }
                                arrayListA0z17.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z21, false));
                                arrayListA0z16.add(new 2JV(r510, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r63, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false));
                            } else {
                                strA0b = 0SF.A0b("@", str30);
                            }
                            arrayListA0z22.add(strA0b);
                            num = mq11.A00;
                            if (num != null) {
                                String quantityString2 = resourcesA08.getQuantityString(2131886339, iIntValue, num);
                                csz.A0a(quantityString2);
                                arrayListA0z22.add(quantityString2);
                            }
                            strA01 = 39B.A01(" · ", arrayListA0z22);
                            if (strA01.length() > 0) {
                                arrayListA0z21.add(new C3489Ltt(null, null, null, r310, null, r75, MGY.A2p, MGV.A0p, gqK, strA01, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                            }
                            arrayListA0z17.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z21, false));
                            arrayListA0z16.add(new 2JV(r510, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r63, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false));
                        }
                        i7 = i8;
                    }
                    r28.A00(new 2IP(r81, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z16, false));
                }
                List<C4381MNi> list3 = c4849Mcg2.A0Z;
                if (list3 != null && !18m.A1V(c4849Mcg2.A04, true) && !list3.isEmpty()) {
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    for (C4381MNi c4381MNi : list3) {
                        C4382MNj c4382MNj = c4381MNi.A01;
                        if (c4382MNj != null && (mcm = c4382MNj.A00) != null) {
                            ((List) 7Bt.A0q(mcm, linkedHashMapA13)).add(c4381MNi);
                        }
                    }
                    String strA0I6 = 2ZT.A0I(r122, 2132029583);
                    MCM mcm2 = MCM.SUNDAY;
                    MCM mcm3 = MCM.MONDAY;
                    MCM mcm4 = MCM.TUESDAY;
                    MCM mcm5 = MCM.WEDNESDAY;
                    MCM mcm6 = MCM.THURSDAY;
                    MCM mcm7 = MCM.FRIDAY;
                    MCM mcm8 = MCM.SATURDAY;
                    List listAsList = Arrays.asList(mcm2, mcm3, mcm4, mcm5, mcm6, mcm7, mcm8);
                    LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(listAsList));
                    for (Object obj7 : listAsList) {
                        List list4 = (List) linkedHashMapA13.get(obj7);
                        linkedHashMapA0m.put(obj7, (list4 == null || list4.isEmpty()) ? strA0I6 : QJb.A15(", ", "", "", list4, new NOZ(strA0I6, this, 28)));
                    }
                    boolean zA0q = 002.A0q(QJb.A1Z(linkedHashMapA0m.values()).size(), 1);
                    List<MCM> listAsList2 = Arrays.asList(mcm3, mcm4, mcm5, mcm6, mcm7);
                    ArrayList arrayListA03 = 39B.A02(listAsList2);
                    Iterator it3 = listAsList2.iterator();
                    while (it3.hasNext()) {
                        arrayListA03.add(39C.A01(it3.next(), linkedHashMapA0m));
                    }
                    Set setA1Z = QJb.A1Z(arrayListA03);
                    boolean z11 = setA1Z.size() == 1;
                    String str31 = (String) 39C.A01(mcm8, linkedHashMapA0m);
                    String str32 = (String) 39C.A01(mcm2, linkedHashMapA0m);
                    boolean zAreEqual = csz.areEqual(str31, str32);
                    1Rt r57 = ANS.A0P(r7, 2J6.A0Z());
                    1Rz r22 = Fv3.A0a();
                    String strA0I7 = 2ZT.A0I(r122, 2132029579);
                    MGV mgv11 = MGV.A0r;
                    MGV mgv12 = MGV.A03;
                    if (AbstractC5346Mmq.A0P(r122, MGU.A14)) {
                        mgv12 = mgv11;
                    }
                    r22.A00(new C3489Ltt(null, null, null, 1QN.A07, null, r75, A0A(r122), mgv12, gqK, strA0I7, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    if (zA0q) {
                        r22.A00(A05(r122, 2ZT.A0I(r122, 2132029538), (String) QJb.A0o(linkedHashMapA0m.values())));
                    } else {
                        if (z11) {
                            r22.A00(A05(r122, 2ZT.A0I(r122, 2132029588), (String) QJb.A0o(setA1Z)));
                        } else {
                            for (MCM mcm9 : listAsList2) {
                                r22.A00(A05(r122, A0B(r122, mcm9), (String) 39C.A01(mcm9, linkedHashMapA0m)));
                            }
                        }
                        if (zAreEqual) {
                            r22.A00(A05(r122, 2ZT.A0I(r122, 2132029589), str31));
                        } else {
                            r22.A00(A05(r122, A0B(r122, mcm8), str31));
                            r22.A00(A05(r122, A0B(r122, mcm2), str32));
                        }
                    }
                    r28.A00(new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r22.A00, false));
                }
            }
            if (c5337Mmh.A09(c4843Mca, c4849Mcg2)) {
                C4849Mcg c4849Mcg4 = this.A02;
                String strA02 = C5337Mmh.A02(this.A01);
                boolean zA0P5 = AbstractC5346Mmq.A0P(r122, MGU.A0w);
                Integer num10 = null;
                if (c4849Mcg4 != null) {
                    str4 = c4849Mcg4.A0L;
                    if (str4 == null) {
                        str3 = c4849Mcg4.A0K;
                    } else {
                        str5 = c4849Mcg4.A0T;
                    }
                    if (str4 != null) {
                        z = QJX.A19(str4);
                    }
                    if (str5 != null) {
                        z2 = QJX.A19(str5);
                    }
                    f = zA0P5 ? 0.0f : 20.0f;
                    1Rt r511 = ANS.A0P(r7, 2J6.A0Z());
                    arrayListA0z = 001.A0z();
                    String strA0I8 = 2ZT.A0I(r122, 2132029541);
                    mgv = MGV.A0r;
                    mgv2 = MGV.A03;
                    if (AbstractC5346Mmq.A0P(r122, MGU.A14)) {
                        mgv2 = mgv;
                    }
                    arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0M(r7, jA0X), 1QN.A07, null, r75, A0A(r122), mgv2, gqK, strA0I8, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    if (strA02 != null && !QJX.A19(strA02)) {
                        if (zA0P5) {
                            r58 = 7HS.A0f;
                            boolean z12 = z || !z2;
                            arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(r7, strA02), "android.widget.Button"), r122, this, 130), r58, MGY.A2p, num10, strA02, zA0P5, true, z12));
                        } else {
                            r58 = null;
                            num10 = 2132542433;
                        }
                        arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(r7, strA02), "android.widget.Button"), r122, this, 130), r58, MGY.A2p, num10, strA02, zA0P5, true, z12));
                    }
                    if (str4 != null && !QJX.A19(str4)) {
                        7HS r34 = 7HS.A1d;
                        if (zA0P5) {
                            z3 = z2 ? false : true;
                        }
                        arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(2H1.A0N(r7, Fv7.A0w(f)), str4), "android.widget.Button"), r122, this, 131), r34, MGY.A2p, null, str4, zA0P5, false, z3));
                    }
                    if (str5 != null && !QJX.A19(str5)) {
                        uriA07 = 09E.A07(str5);
                        if (uriA07 != null || (host = uriA07.getHost()) == null) {
                            host = str5;
                        }
                        arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(2H1.A0N(r7, Fv7.A0w(f)), host), "android.widget.Button"), r122, this, 132), 7HS.A0V, MGY.A2p, null, host, zA0P5, true, false));
                    }
                    r28.A00(new 2IP(r511, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                } else {
                    str3 = null;
                }
                str4 = null;
                if (str3 != null && (listA0D = 39F.A0D(str3, "|", 0)) != null && (str6 = (String) QJb.A0y(listA0D)) != null && (strA12 = 4HW.A12(str6)) != null && !QJX.A19(strA12)) {
                    str4 = strA12;
                }
                if (c4849Mcg4 == null) {
                    str5 = null;
                } else {
                    str5 = c4849Mcg4.A0T;
                }
                if (str4 != null) {
                    if (QJX.A19(str4)) {
                    }
                }
                if (str5 != null) {
                    if (QJX.A19(str5)) {
                    }
                }
                if (zA0P5) {
                }
                1Rt r512 = ANS.A0P(r7, 2J6.A0Z());
                arrayListA0z = 001.A0z();
                String strA0I9 = 2ZT.A0I(r122, 2132029541);
                mgv = MGV.A0r;
                mgv2 = MGV.A03;
                if (AbstractC5346Mmq.A0P(r122, MGU.A14)) {
                    mgv2 = mgv;
                }
                arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0M(r7, jA0X), 1QN.A07, null, r75, A0A(r122), mgv2, gqK, strA0I9, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                if (strA02 != null) {
                    if (zA0P5) {
                        r58 = 7HS.A0f;
                        if (z) {
                        }
                        arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(r7, strA02), "android.widget.Button"), r122, this, 130), r58, MGY.A2p, num10, strA02, zA0P5, true, z12));
                    } else {
                        r58 = null;
                        num10 = 2132542433;
                    }
                    arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(r7, strA02), "android.widget.Button"), r122, this, 130), r58, MGY.A2p, num10, strA02, zA0P5, true, z12));
                }
                if (str4 != null) {
                    7HS r313 = 7HS.A1d;
                    if (zA0P5) {
                        if (z2) {
                        }
                    }
                    arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(2H1.A0N(r7, Fv7.A0w(f)), str4), "android.widget.Button"), r122, this, 131), r313, MGY.A2p, null, str4, zA0P5, false, z3));
                }
                if (str5 != null) {
                    uriA07 = 09E.A07(str5);
                    if (uriA07 != null) {
                        host = str5;
                    } else {
                        host = str5;
                    }
                    arrayListA0z.add(A03(r122, C6615NOm.A01(2Jv.A09(2Jv.A07(2H1.A0N(r7, Fv7.A0w(f)), host), "android.widget.Button"), r122, this, 132), 7HS.A0V, MGY.A2p, null, host, zA0P5, true, false));
                }
                r28.A00(new 2IP(r512, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            }
            if (c4849Mcg2 != null) {
                List list5 = c4849Mcg2.A0g;
                if (list5 != null) {
                    ArrayList arrayListA0z23 = 001.A0z();
                    for (Object obj8 : list5) {
                        MOQ moq = (MOQ) obj8;
                        if (moq.A02 && !QJX.A19(moq.A01)) {
                            arrayListA0z23.add(obj8);
                        }
                    }
                    arrayListA02 = 39B.A02(arrayListA0z23);
                    Iterator it4 = arrayListA0z23.iterator();
                    while (it4.hasNext()) {
                        arrayListA02.add(((MOQ) it4.next()).A01);
                    }
                } else {
                    arrayListA02 = QJa.A00;
                }
                if (arrayListA02.isEmpty()) {
                    r0 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    1Rt r513 = ANS.A0P(r7, 2J6.A0Z());
                    ArrayList arrayListA0z24 = 001.A0z();
                    String strA0I10 = 2ZT.A0I(r122, 2132029580);
                    MGV mgv13 = MGV.A0r;
                    MGV mgv14 = MGV.A03;
                    MGU mgu3 = MGU.A14;
                    if (AbstractC5346Mmq.A0P(r122, mgu3)) {
                        mgv14 = mgv13;
                    }
                    MGY mgyA0A2 = A0A(r122);
                    1Rt r314 = Fv6.A0M(r7, jA0X);
                    1QN r315 = 1QN.A07;
                    arrayListA0z24.add(new C3489Ltt(null, null, r314, r315, null, r75, mgyA0A2, mgv14, gqK, strA0I10, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    String strA05 = 39B.A01(", ", arrayListA02);
                    MGV mgv15 = MGV.A0n;
                    MGV mgv16 = MGV.A02;
                    if (AbstractC5346Mmq.A0P(r122, mgu3)) {
                        mgv16 = mgv15;
                    }
                    arrayListA0z24.add(new C3489Ltt(null, null, null, r315, null, r75, MGY.A2p, mgv16, gqK, strA05, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    r0 = new 2IP(r513, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z24, false);
                }
                r28.A00(r0);
                List list6 = c4849Mcg2.A0f;
                if (list6 != null) {
                    ArrayList<MOP> arrayListA0z25 = 001.A0z();
                    for (Object obj9 : list6) {
                        if (((MOP) obj9).A00 > 0.0d) {
                            arrayListA0z25.add(obj9);
                        }
                    }
                    ArrayList arrayListA0z26 = 001.A0z();
                    for (MOP mop : arrayListA0z25) {
                        Number numberA0m = 18k.A0m(Dhg.A0i(mop.A02), A08);
                        if (numberA0m != null) {
                            int iIntValue3 = numberA0m.intValue();
                            String str33 = mop.A01;
                            if (str33 == null || (strA0I = 4HW.A12(str33)) == null || strA0I.length() <= 0) {
                                strA0I = 2ZT.A0I(r122, iIntValue3);
                            }
                            arrayListA0z26.add(strA0I);
                        }
                    }
                    listA1K = QJb.A1K(arrayListA0z26);
                    if (listA1K == null) {
                        listA1K = QJa.A00;
                    }
                } else {
                    listA1K = QJa.A00;
                }
                if (listA1K.isEmpty()) {
                    r1 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    MGY mgy3 = MGY.A2p;
                    int iA012 = AbstractC5346Mmq.A06(r122, mgy3, null);
                    1Rt r64 = ANS.A0P(r7, 2J6.A0Z());
                    ArrayList arrayListA0z27 = 001.A0z();
                    String strA0I11 = 2ZT.A0I(r122, 2132029576);
                    MGV mgv17 = MGV.A0r;
                    MGV mgv18 = MGV.A03;
                    MGU mgu4 = MGU.A14;
                    if (AbstractC5346Mmq.A0P(r122, mgu4)) {
                        mgv18 = mgv17;
                    }
                    MGY mgyA0A3 = A0A(r122);
                    1Rt r316 = Fv6.A0M(r7, jA0X);
                    1QN r317 = 1QN.A07;
                    arrayListA0z27.add(new C3489Ltt(null, null, r316, r317, null, r75, mgyA0A3, mgv18, gqK, strA0I11, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    5tT r60 = 5tT.A03;
                    long jA0U = 2J6.A0U();
                    2JS r112 = 2JS.A04;
                    1S9 r514 = 1S9.A06(jA0U);
                    ArrayList arrayListA0z28 = 001.A0z();
                    Iterator it5 = listA1K.iterator();
                    while (it5.hasNext()) {
                        String strA0n = 001.A0n(it5);
                        ArrayList arrayListA0z29 = 001.A0z();
                        arrayListA0z29.add(A08(r122, Fv6.A0Q(r7, 2J6.A0O()), 7HS.A0t, 14.0f, iA012));
                        MGV mgv19 = MGV.A0A;
                        MGV mgv20 = MGV.A02;
                        if (AbstractC5346Mmq.A0P(r122, mgu4)) {
                            mgv20 = mgv19;
                        }
                        arrayListA0z29.add(new C3489Ltt(null, null, null, r317, null, r75, mgy3, mgv20, gqK, strA0n, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                        arrayListA0z28.add(new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r112, (2JR) null, (5tT) null, (String) null, arrayListA0z29, false));
                    }
                    arrayListA0z27.add(new 2JV(r7, r514, (1S9) null, (1S9) null, (2JS) null, r112, (2JR) null, r60, (String) null, arrayListA0z28, false));
                    r1 = new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z27, false);
                }
                r28.A00(r1);
            }
            arrayListA0z2.add(new 2IP(r99, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(2H1.A09(r7, 2J6.A0Z()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A0a().A00, false), r28), false));
            return new 2IP(r109, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r122.A07();
            throw th;
        }
    }
}
