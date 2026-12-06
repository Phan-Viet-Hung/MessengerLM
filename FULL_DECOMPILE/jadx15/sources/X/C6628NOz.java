package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6628NOz extends Vuw implements fum {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6628NOz(Object obj, int i, Object obj2, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:103:0x04c9 A[PHI: r11 r13
      0x04c9: PHI (r11v4 android.graphics.drawable.Drawable) = 
      (r11v15 android.graphics.drawable.Drawable)
      (r11v16 android.graphics.drawable.Drawable)
      (r11v17 android.graphics.drawable.Drawable)
     binds: [B:81:0x041d, B:104:0x04d1, B:102:0x04b9] A[DONT_GENERATE, DONT_INLINE]
      0x04c9: PHI (r13v5 android.net.Uri) = (r13v1 android.net.Uri), (r13v6 android.net.Uri), (r13v6 android.net.Uri) binds: [B:81:0x041d, B:104:0x04d1, B:102:0x04b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x03b0 A[PHI: r38
      0x03b0: PHI (r38v7 boolean) = (r38v6 boolean), (r38v5 boolean) binds: [B:50:0x03ad, B:36:0x0352] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x040c  */
    /* JADX WARN: Code duplicated, block: B:75:0x040f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x041a A[PHI: r13
      0x041a: PHI (r13v1 android.net.Uri) = (r13v0 android.net.Uri), (r13v0 android.net.Uri), (r13v6 android.net.Uri) binds: [B:74:0x040d, B:75:0x040f, B:68:0x03fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x041d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x041f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0428  */
    /* JADX WARN: Code duplicated, block: B:88:0x0435 A[PHI: r11 r13
      0x0435: PHI (r11v2 android.graphics.drawable.Drawable) = (r11v20 android.graphics.drawable.Drawable), (r11v21 android.graphics.drawable.Drawable) binds: [B:80:0x041b, B:87:0x0433] A[DONT_GENERATE, DONT_INLINE]
      0x0435: PHI (r13v3 android.net.Uri) = (r13v1 android.net.Uri), (r13v4 android.net.Uri) binds: [B:80:0x041b, B:87:0x0433] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0438 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x043a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0472  */
    /* JADX WARN: Code duplicated, block: B:96:0x0478  */
    /* JADX WARN: Code duplicated, block: B:99:0x04ab  */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x0472, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i;
        Gqf gqf;
        Drawable drawable;
        Uri uri;
        Drawable drawable2;
        Long lValueOf;
        Drawable drawable3;
        boolean z;
        boolean z2;
        Drawable drawable4;
        Drawable drawable5;
        ThreadThemeInfo threadThemeInfo;
        Long lValueOf2;
        boolean zAreEqual;
        Drawable drawable6;
        int i2;
        if (this.$t != 0) {
            2Gk r0 = (2Gk) obj;
            long j = ((2Zc) obj2).A00;
            csz.A0q(r0, 0);
            C3172Lom c3172Lom = (C3172Lom) this.A03;
            int i3 = this.A00;
            List list = (List) this.A02;
            int i4 = this.A01;
            int size = list.size();
            2JS r56 = 2JS.A04;
            20X r7 = 1Rt.A02;
            1Rt r4 = 2H1.A02(r7);
            MGW mgw = MGW.A1Q;
            1Rt r5 = 2H1.A0C(r4, AbstractC5346Mmq.A08(r0, mgw));
            Float fA0i = ANR.A0i();
            1Rt r6 = 2QL.A0Q(r5, (1S9) null, (Float) null, fA0i, (Float) null);
            MGX mgx = MGX.A1c;
            1Rt r8 = 2H1.A0U(r6, AbstractC5346Mmq.A0K(r0, mgx));
            MGY mgy = MGY.A3K;
            String str = c3172Lom.A03.A0S;
            1Rt r51 = 20Y.A0B(AbstractC5346Mmq.A0H(r0, r8, mgy, str));
            ArrayList arrayListA0z = 001.A0z();
            MGW mgw2 = MGW.A1P;
            1Rt r9 = 2QL.A0Q(AbstractC5346Mmq.A0I(r0, r7, mgw2), (1S9) null, (Float) null, fA0i, (Float) null);
            MGX mgx2 = MGX.A1g;
            1Rt r29 = 2H1.A0T(r9, AbstractC5346Mmq.A0K(r0, mgx2));
            ArrayList arrayListA0z2 = 001.A0z();
            7HS r10 = 7HS.A11;
            String strA0I = 2ZT.A0I(r0, 2132038705);
            Function0 function0 = c3172Lom.A05;
            csz.A0g(function0);
            C2977Lld c2977Lld = new C2977Lld();
            c2977Lld.A00 = r10;
            c2977Lld.A01 = strA0I;
            c2977Lld.A02 = str;
            c2977Lld.A03 = function0;
            c2977Lld.A04 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2977Lld);
            Float fA0a = AbstractC1604L6x.A0a(new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z);
            long jA07 = ANS.A07();
            1Rt r58 = AbstractC1602L6v.A0e(r7, fA0a, jA07);
            ArrayList arrayListA0z3 = 001.A0z();
            N5W n5w = c3172Lom.A04;
            String strA0I2 = n5w.A01;
            if (strA0I2 == null || QJX.A19(strA0I2)) {
                strA0I2 = 2ZT.A0I(r0, 2132038761);
            }
            MGV mgv = MGV.A1E;
            MGY mgy2 = MGY.A2d;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            1QN r32 = 1QN.A01;
            1Rt r31 = 2Jv.A0A(r7, true);
            1RT r34 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z3.add(new C3489Ltt(truncateAt, null, r31, r32, null, r34, mgy2, mgv, gqK, strA0I2, null, null, null, null, str, 1, 0, 0, false, false, false, false));
            69K r11 = c3172Lom.A02;
            boolean z3 = r11.A06;
            arrayListA0z3.add(new C3489Ltt(null, null, null, r32, null, r34, MGY.A2p, MGV.A1D, gqK, z3 ? 2ZT.A0I(r0, 2132038742) : 2ZT.A0K(r0, 18n.A1Z(i3 + 1, size), 2132038733), null, null, null, null, str, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            2JR r35 = 2JR.A05;
            1Rt r210 = 2QL.A0Q(AbstractC5346Mmq.A0I(r0, r7, mgw2), (1S9) null, (Float) null, fA0i, (Float) null);
            ArrayList arrayListA0z4 = 001.A0z();
            7HS r12 = 7HS.A1I;
            String strA0I3 = 2ZT.A0I(r0, 2132038756);
            Function0 function1 = c3172Lom.A09;
            boolean z4 = c3172Lom.A0E;
            csz.A0g(function1);
            C2977Lld c2977Lld2 = new C2977Lld();
            c2977Lld2.A00 = r12;
            c2977Lld2.A01 = strA0I3;
            c2977Lld2.A02 = str;
            c2977Lld2.A03 = function1;
            c2977Lld2.A04 = z4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z4.add(c2977Lld2);
            arrayListA0z.add(new 2JV(r210, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r35, (5tT) null, (String) null, arrayListA0z4, false));
            2JV r13 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r56, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            1S9 r30 = AbstractC5346Mmq.A0K(r0, MGX.A1b);
            1Rt r14 = 20Y.A0B(AbstractC5346Mmq.A0H(r0, 2QL.A0Q(2H1.A02(r7), (1S9) null, (Float) null, fA0i, (Float) null), mgy, str));
            MGX mgx3 = MGX.A1Y;
            1Rt r211 = 2H1.A0w(r14, 1S9.A06(AbstractC5346Mmq.A09(r0, mgx3)), 1S9.A06(AbstractC5346Mmq.A09(r0, mgx2)), 1S9.A06(AbstractC5346Mmq.A09(r0, mgx3)), 1S9.A06(AbstractC5346Mmq.A09(r0, mgx)));
            ArrayList arrayListA0z5 = 001.A0z();
            if (z3) {
                String strA0I4 = 2ZT.A0I(r0, 2132038744);
                arrayListA0z5.add(new C3549Lus(AbstractC1602L6v.A0e(r7, fA0a, jA07), strA0I4, str, strA0I4, c3172Lom.A08, false, true, false));
                String strA0I5 = 2ZT.A0I(r0, 2132038722);
                arrayListA0z5.add(new C3549Lus(AbstractC1602L6v.A0e(r7, fA0a, jA07), strA0I5, str, strA0I5, c3172Lom.A07, true, z4, false));
            } else {
                if (i3 > 0) {
                    String strA0I6 = 2ZT.A0I(r0, 2132038703);
                    arrayListA0z5.add(new C3549Lus(AbstractC1602L6v.A0e(r7, fA0a, jA07), strA0I6, str, strA0I6, new NMI(i3, 25, list, c3172Lom), false, true, false));
                }
                int iA0A = 7Bt.A0A(list, i3);
                List list2 = n5w.A02;
                MPU mpu = (MPU) list2.get(iA0A);
                java.util.Map map = r11.A04;
                boolean z5 = true;
                boolean zA1T = 001.A1T(AbstractC5192Mic.A01(mpu, (Integer) 001.A0W(map, iA0A)));
                boolean z6 = i3 == 18k.A0C(list);
                if (zA1T) {
                    if (z6) {
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    int iA03 = 18m.A03(it);
                                    if (AbstractC5192Mic.A01((MPU) list2.get(iA03), (Integer) 001.A0W(map, iA03)) == null) {
                                        z5 = false;
                                        if (z6) {
                                            i2 = 2132038724;
                                        }
                                    }
                                }
                            }
                        }
                        i2 = 2132038712;
                    } else {
                        i2 = 2132038724;
                    }
                    String strA0I7 = 2ZT.A0I(r0, i2);
                    arrayListA0z5.add(new C3549Lus(AbstractC1602L6v.A0e(r7, fA0a, jA07), strA0I7, str, strA0I7, new SX9(list, c3172Lom, i3, 2, z6, z5), true, z5, false));
                } else {
                    z5 = false;
                    if (z6) {
                        i2 = 2132038724;
                    } else {
                        i2 = 2132038712;
                    }
                    String strA0I8 = 2ZT.A0I(r0, i2);
                    arrayListA0z5.add(new C3549Lus(AbstractC1602L6v.A0e(r7, fA0a, jA07), strA0I8, str, strA0I8, new SX9(list, c3172Lom, i3, 2, z6, z5), true, z5, false));
                }
            }
            2JV r15 = new 2JV(r211, r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            int iA01 = 2Zc.A01(j);
            long jA04 = 2Zd.A04(iA01, iA01, 0, Integer.MAX_VALUE);
            5y9 r3 = 9GH.A00(r13, r0, jA04);
            int height = r3 != null ? r3.getHeight() : r0.Fzs(AbstractC5346Mmq.A08(r0, mgw));
            5y9 r16 = 9GH.A00(r15, r0, jA04);
            int height2 = r16 != null ? r16.getHeight() : Fv5.A02(r0, AbstractC5346Mmq.A02(r0, MGW.A08) + AbstractC5346Mmq.A03(r0, mgx2) + AbstractC5346Mmq.A03(r0, mgx));
            int iA00 = 2Zc.A00(j);
            int i5 = (iA00 - height) - height2;
            if (i5 < 0) {
                i5 = 0;
            }
            1Rt r17 = 20Y.A0G(Fv4.A0R(Fv3.A0W(r7, iA01), iA00), i4);
            ArrayList arrayListA0w = 18l.A0w(r13);
            if (z3) {
                i3 = Integer.MAX_VALUE;
            }
            L81 l81A0K = L81.A0K(list, c3172Lom, 69);
            C2978Lle c2978Lle = new C2978Lle();
            c2978Lle.A01 = i3;
            c2978Lle.A03 = iA01;
            c2978Lle.A00 = i5;
            c2978Lle.A02 = i4;
            c2978Lle.A04 = l81A0K;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0w.add(c2978Lle);
            arrayListA0w.add(r15);
            return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
        }
        8em r1 = (8em) obj;
        GCC gcc = (GCC) obj2;
        csz.A0q(r1, 0);
        Gqf gqf2 = gcc.A00;
        ThreadThemeInfo threadThemeInfo2 = gcc.A01;
        int iOrdinal = gqf2.ordinal();
        if (iOrdinal == 1) {
            i = 2132022054;
        } else {
            if (iOrdinal != 2) {
                if (threadThemeInfo2 == null || (strA0I = threadThemeInfo2.A0f) == null) {
                    i = 2132022022;
                }
                gqf = Gqf.A04;
                drawable = null;
                if (gqf2 == gqf || threadThemeInfo2 == null) {
                    uri = null;
                    if (gqf2 == gqf || threadThemeInfo2 == null) {
                        drawable2 = null;
                        drawable6 = drawable2;
                        drawable4 = drawable2;
                        if (gqf2 == gqf) {
                            if (threadThemeInfo2 == null) {
                                lValueOf = null;
                                drawable5 = drawable2;
                            } else {
                                lValueOf = Long.valueOf(threadThemeInfo2.A0S);
                                drawable5 = drawable6;
                            }
                            threadThemeInfo = ((GTl) this.A03).A08;
                            if (threadThemeInfo != null) {
                                lValueOf2 = Long.valueOf(threadThemeInfo.A0S);
                            } else {
                                lValueOf2 = null;
                            }
                            zAreEqual = csz.areEqual(lValueOf, lValueOf2);
                            z = true;
                            drawable4 = drawable5;
                            drawable3 = drawable5;
                            if (!zAreEqual) {
                            }
                        }
                        if (iOrdinal == 1) {
                            drawable = ((GTl) this.A03).A04.A0O;
                        } else if (iOrdinal == 2) {
                            drawable = ((GTl) this.A03).A04.A0R;
                        }
                        2JR r28 = 2JR.A09;
                        1Rt r22 = 20Y.A0T(20Y.A0g(Fv7.A0Z(1Rt.A02, strA0I), z), new Hjs(11, threadThemeInfo2, gqf2, this.A02, z));
                        GTl gTl = (GTl) this.A03;
                        ArrayList arrayListA0z6 = 001.A0z();
                        FbUserSession fbUserSession = gTl.A02;
                        H6u h6u = gTl.A04;
                        if (threadThemeInfo2 != null) {
                            z2 = threadThemeInfo2.A0V != null;
                        }
                        arrayListA0z6.add(new Gas(drawable3, drawable, uri, fbUserSession, h6u, gTl.A0A, strA0I, z, z2, gTl.A0D, gTl.A0C));
                        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r28, (5tT) null, (String) null, arrayListA0z6, false);
                    }
                    z = false;
                    drawable3 = drawable4;
                    if (iOrdinal == 1) {
                        drawable = ((GTl) this.A03).A04.A0O;
                    } else if (iOrdinal == 2) {
                        drawable = ((GTl) this.A03).A04.A0R;
                    }
                    2JR r212 = 2JR.A09;
                    1Rt r23 = 20Y.A0T(20Y.A0g(Fv7.A0Z(1Rt.A02, strA0I), z), new Hjs(11, threadThemeInfo2, gqf2, this.A02, z));
                    GTl gTl2 = (GTl) this.A03;
                    ArrayList arrayListA0z7 = 001.A0z();
                    FbUserSession fbUserSession2 = gTl2.A02;
                    H6u h6u2 = gTl2.A04;
                    if (threadThemeInfo2 != null) {
                        if (threadThemeInfo2.A0V != null) {
                        }
                    }
                    arrayListA0z7.add(new Gas(drawable3, drawable, uri, fbUserSession2, h6u2, gTl2.A0A, strA0I, z, z2, gTl2.A0D, gTl2.A0C));
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r212, (5tT) null, (String) null, arrayListA0z7, false);
                }
                uri = threadThemeInfo2.A0Y;
                if (threadThemeInfo2.A0Y != null) {
                    drawable2 = null;
                    drawable6 = drawable2;
                    drawable4 = drawable2;
                    if (gqf2 == gqf) {
                        z = false;
                        drawable3 = drawable4;
                    } else {
                        if (threadThemeInfo2 == null) {
                            lValueOf = null;
                            drawable5 = drawable2;
                        }
                        threadThemeInfo = ((GTl) this.A03).A08;
                        if (threadThemeInfo != null) {
                            lValueOf2 = Long.valueOf(threadThemeInfo.A0S);
                        } else {
                            lValueOf2 = null;
                        }
                        zAreEqual = csz.areEqual(lValueOf, lValueOf2);
                        z = true;
                        drawable4 = drawable5;
                        drawable3 = drawable5;
                        if (!zAreEqual) {
                            z = false;
                            drawable3 = drawable4;
                        }
                    }
                    if (iOrdinal == 1) {
                        drawable = ((GTl) this.A03).A04.A0O;
                    } else if (iOrdinal == 2) {
                        drawable = ((GTl) this.A03).A04.A0R;
                    }
                    2JR r213 = 2JR.A09;
                    1Rt r24 = 20Y.A0T(20Y.A0g(Fv7.A0Z(1Rt.A02, strA0I), z), new Hjs(11, threadThemeInfo2, gqf2, this.A02, z));
                    GTl gTl3 = (GTl) this.A03;
                    ArrayList arrayListA0z8 = 001.A0z();
                    FbUserSession fbUserSession3 = gTl3.A02;
                    H6u h6u3 = gTl3.A04;
                    if (threadThemeInfo2 != null) {
                        if (threadThemeInfo2.A0V != null) {
                        }
                    }
                    arrayListA0z8.add(new Gas(drawable3, drawable, uri, fbUserSession3, h6u3, gTl3.A0A, strA0I, z, z2, gTl3.A0D, gTl3.A0C));
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r213, (5tT) null, (String) null, arrayListA0z8, false);
                }
                Rect rect = HBG.A00;
                int[] iArrA00 = H1A.A00(threadThemeInfo2);
                int i6 = this.A01;
                int length = iArrA00.length;
                if (length == 0) {
                    throw 001.A0N();
                }
                if (length > 1) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArrA00);
                    gradientDrawable.setShape(0);
                    gradientDrawable.setSize(i6, i6);
                    gradientDrawable.setGradientType(0);
                    drawable6 = gradientDrawable;
                } else {
                    int i7 = iArrA00[0];
                    ShapeDrawable shapeDrawableA0O = AbstractC1602L6v.A0O();
                    shapeDrawableA0O.setPadding(HBG.A00);
                    AbstractC1602L6v.A1A(shapeDrawableA0O, i7);
                    drawable6 = shapeDrawableA0O;
                }
                lValueOf = Long.valueOf(threadThemeInfo2.A0S);
                drawable5 = drawable6;
                threadThemeInfo = ((GTl) this.A03).A08;
                if (threadThemeInfo != null) {
                    lValueOf2 = Long.valueOf(threadThemeInfo.A0S);
                } else {
                    lValueOf2 = null;
                }
                zAreEqual = csz.areEqual(lValueOf, lValueOf2);
                z = true;
                drawable4 = drawable5;
                drawable3 = drawable5;
                if (!zAreEqual) {
                    z = false;
                    drawable3 = drawable4;
                }
                if (iOrdinal == 1) {
                    drawable = ((GTl) this.A03).A04.A0O;
                } else if (iOrdinal == 2) {
                    drawable = ((GTl) this.A03).A04.A0R;
                }
                2JR r214 = 2JR.A09;
                1Rt r25 = 20Y.A0T(20Y.A0g(Fv7.A0Z(1Rt.A02, strA0I), z), new Hjs(11, threadThemeInfo2, gqf2, this.A02, z));
                GTl gTl4 = (GTl) this.A03;
                ArrayList arrayListA0z9 = 001.A0z();
                FbUserSession fbUserSession4 = gTl4.A02;
                H6u h6u4 = gTl4.A04;
                if (threadThemeInfo2 != null) {
                    if (threadThemeInfo2.A0V != null) {
                    }
                }
                arrayListA0z9.add(new Gas(drawable3, drawable, uri, fbUserSession4, h6u4, gTl4.A0A, strA0I, z, z2, gTl4.A0D, gTl4.A0C));
                return new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r214, (5tT) null, (String) null, arrayListA0z9, false);
            }
            i = 2132022021;
        }
        String strA0I9 = 2ZT.A0I(r1, i);
        gqf = Gqf.A04;
        drawable = null;
        if (gqf2 == gqf) {
            uri = null;
            if (gqf2 == gqf) {
            }
        } else {
            uri = null;
            if (gqf2 == gqf) {
            }
        }
        drawable2 = null;
        drawable6 = drawable2;
        drawable4 = drawable2;
        if (gqf2 == gqf) {
            z = false;
            drawable3 = drawable4;
        } else {
            if (threadThemeInfo2 == null) {
                lValueOf = null;
                drawable5 = drawable2;
            } else {
                lValueOf = Long.valueOf(threadThemeInfo2.A0S);
                drawable5 = drawable6;
            }
            threadThemeInfo = ((GTl) this.A03).A08;
            if (threadThemeInfo != null) {
                lValueOf2 = Long.valueOf(threadThemeInfo.A0S);
            } else {
                lValueOf2 = null;
            }
            zAreEqual = csz.areEqual(lValueOf, lValueOf2);
            z = true;
            drawable4 = drawable5;
            drawable3 = drawable5;
            if (!zAreEqual) {
                z = false;
                drawable3 = drawable4;
            }
        }
        if (iOrdinal == 1) {
            drawable = ((GTl) this.A03).A04.A0O;
        } else if (iOrdinal == 2) {
            drawable = ((GTl) this.A03).A04.A0R;
        }
        2JR r215 = 2JR.A09;
        1Rt r26 = 20Y.A0T(20Y.A0g(Fv7.A0Z(1Rt.A02, strA0I9), z), new Hjs(11, threadThemeInfo2, gqf2, this.A02, z));
        GTl gTl5 = (GTl) this.A03;
        ArrayList arrayListA0z10 = 001.A0z();
        FbUserSession fbUserSession5 = gTl5.A02;
        H6u h6u5 = gTl5.A04;
        if (threadThemeInfo2 != null) {
            if (threadThemeInfo2.A0V != null) {
            }
        }
        arrayListA0z10.add(new Gas(drawable3, drawable, uri, fbUserSession5, h6u5, gTl5.A0A, strA0I9, z, z2, gTl5.A0D, gTl5.A0C));
        return new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r215, (5tT) null, (String) null, arrayListA0z10, false);
    }
}
