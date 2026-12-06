package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Platform;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3767LyQ extends 1Nm {
    public static final Comparator A04 = new cuB(20);

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A03;

    public C3767LyQ() {
        super("NTFBTextComponent");
        this.A02 = false;
        this.A03 = false;
    }

    public static Lf7 A04(1PS r4) {
        C3767LyQ c3767LyQ = new C3767LyQ();
        Lf7 lf7 = new Lf7(c3767LyQ, r4, 0);
        lf7.A03 = new String[]{"bloksContext", "template"};
        BitSet bitSetA12 = Fv5.A12();
        lf7.A02 = bitSetA12;
        lf7.A01 = c3767LyQ;
        lf7.A00 = r4;
        bitSetA12.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lf7;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.text.SpannableStringBuilder] */
    public static CharSequence A05(1DG r21, Vfr vfr, Rq7 rq7, Ute ute, Vln vln, 9Ae r26, boolean z) {
        WPN cachedNullableTree;
        ?? D9y;
        boolean z2;
        37K cachedNullableTree2;
        Object objDOH = vln.DOH(76);
        if (objDOH instanceof Vm7) {
            cachedNullableTree = ((Vm7) objDOH).getCachedNullableTree(5012788, WPN.class, 1342072150);
        } else {
            if (objDOH instanceof BaseModelWithTree) {
                objDOH = 1UZ.A02((Tree) objDOH, WPN.class, 1342072150);
            } else if (!(objDOH instanceof YjD)) {
                cachedNullableTree = null;
            }
            cachedNullableTree = (YjD) objDOH;
        }
        if (cachedNullableTree != null) {
            boolean z3 = vln.getBoolean(53, false);
            UNq.A00(r26);
            Context context = r26.A00;
            float fBlD = vln.BlD(54, vln.BlD(58, 14.0f));
            int iBI7 = vln.BI7(r26, 52, 239, vln.BI7(r26, 50, 238, Fv3.A01(context, 1js.A1h)));
            Typeface typefaceA00 = vln.DOH(55) != null ? AbstractC5207Mjj.A00(vln, 55) : Typeface.DEFAULT_BOLD;
            int iA02 = 0AL.A02(context, fBlD);
            csz.A0q(typefaceA00, 0);
            if (!z) {
                z2 = z3;
            }
            Layout.Alignment[] alignmentArr = MW1.A01;
            csz.A0j(rq7);
            csz.A0l(ute);
            3EZ r2 = (3EZ) cachedNullableTree;
            String strA0T = r2.A0T();
            D9y = Fv3.A0A(strA0T);
            DPY dpyA0V = 18l.A0V(r2.getCachedTreeList(-938283306, 37K.class, -378253412));
            while (dpyA0V.hasNext()) {
                3EZ r5 = (3EZ) dpyA0V.next();
                try {
                    int intValue = r5.getIntValue(-1019779949);
                    int intValue2 = r5.getIntValue(-1106363674);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MN6 mn6A00 = UOJ.A00(strA0T, intValue, intValue2);
                    ArrayList arrayListA0z = 001.A0z();
                    arrayListA0z.add(new ForegroundColorSpan(iBI7));
                    arrayListA0z.add(new AbsoluteSizeSpan(iA02));
                    arrayListA0z.add(new W0s(typefaceA00, (String) null));
                    for (Object obj : arrayListA0z) {
                        int i = mn6A00.A01;
                        D9y.setSpan(obj, i, mn6A00.A00 + i, 17);
                    }
                    if (z2 && (cachedNullableTree2 = r5.getCachedNullableTree(-1298275357, 37K.class, 2012351341)) != null) {
                        String strA02 = ute.A02(cachedNullableTree2);
                        if (strA02 == null) {
                            strA02 = cachedNullableTree2.A0X();
                            if (Platform.stringIsNullOrEmpty(strA02)) {
                                continue;
                            } else if (strA02 == null) {
                                throw 001.A0O("url must be non-null after isNullOrEmpty check");
                            }
                        }
                        QyW qyW = new QyW();
                        qyW.A01 = rq7;
                        qyW.A02 = strA02;
                        qyW.A00 = iBI7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        int i2 = mn6A00.A01;
                        D9y.setSpan(qyW, i2, mn6A00.A00 + i2, 17);
                    }
                } catch (UBN e) {
                    0sS.A0S("LinkableTextWithEntitiesComponentSpec", e, "Error processing text %s with offset %d and length %d", ANR.A1a(strA0T, Integer.valueOf(r5.getIntValue(-1019779949)), r5.getIntValue(-1106363674)));
                }
            }
        } else {
            D9y = vln.D9y(67, "");
        }
        if (D9y == 0) {
            return null;
        }
        return A06(r21, vfr, r26, D9y, vln.BGS(68), z);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:58:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:59:0x0201  */
    /* JADX WARN: Code duplicated, block: B:60:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0205  */
    /* JADX WARN: Code duplicated, block: B:62:0x020a  */
    /* JADX WARN: Code duplicated, block: B:63:0x020f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static CharSequence A06(1DG r48, Vfr vfr, 9Ae r50, CharSequence charSequence, List list, boolean z) {
        String strA0M;
        boolean zEquals;
        char cCharAt;
        int i;
        DateFormat dateInstance;
        int i2;
        if (list.isEmpty()) {
            return charSequence;
        }
        18m.A1C(r50, vfr, r48);
        LG3 lg3 = new LG3(charSequence);
        lg3.A03 = 001.A13();
        ((AbstractC1698LAo) lg3).A02 = new C5397Mnh(lg3);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lg3.A02 = r50;
        lg3.A01 = vfr;
        lg3.A00 = r48;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Vln vln = (Vln) it.next();
            int iDAb = vln.DAb();
            if (iDAb == 49847) {
                i2 = 40;
            } else if (iDAb == 50091) {
                i2 = 48;
            } else if (iDAb == 49848) {
                LG3.A03.A01(lg3, vln, r50, charSequence, vln.getInt(38, 0), vln.getInt(36, 0), 40, 61, 41, 62, 43, 44, 53, 45, 46, 49, 56, 57, z);
            } else if (UwI.A01(r50).A01.A00.A02(lg3, vln, r50) == null) {
                UuL.A01(r50, 0SF.A05("Can't handle Fb:Data style: ", iDAb));
            }
            arrayListA0z.add(new Pair(Integer.valueOf(vln.getInt(i2, 0)), vln));
        }
        Collections.sort(arrayListA0z, A04);
        Collections.reverse(arrayListA0z);
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            Vln vln2 = (Vln) ((Pair) it2.next()).second;
            int iDAb2 = vln2.DAb();
            if (iDAb2 == 49847) {
                Vln vlnCIu = vln2.CIu(38);
                if (vlnCIu != null) {
                    String string = vln2.getString(46);
                    9Ae r9 = lg3.A02;
                    VjA vjAA05 = Ssq.A05(vlnCIu, r9);
                    int i3 = vln2.getInt(40, 0);
                    vjAA05.FNS(new C5802Mvm(lg3, string, AbstractC4978Mem.A00(vln2.BlD(41, 0.0f)), AbstractC4978Mem.A00(vln2.BlD(36, 0.0f)), i3));
                    Vln vlnCIu2 = vln2.CIu(43);
                    if (vlnCIu2 != null) {
                        int i4 = i3 + 1;
                        if (!z) {
                            lg3.setSpan(new C1706LAw(Ssq.A03(vlnCIu2, r9), 0), i3, i4, 0);
                        }
                    }
                }
            } else if (iDAb2 == 50091) {
                long j = vln2.getLong(52, Long.MIN_VALUE);
                if (j == Long.MIN_VALUE) {
                    strA0M = "";
                } else {
                    long j2 = 1000 * j;
                    boolean z2 = vln2.getBoolean(50, false);
                    4Xp r12 = lg3.A01;
                    Locale localeA01 = lg3.A00.A01();
                    String string2 = vln2.getString(65);
                    if (string2 != null) {
                        try {
                            strA0M = new SimpleDateFormat(string2, localeA01).format(Long.valueOf(j2));
                            if (strA0M == null) {
                                if (z2) {
                                    strA0M = 4Xp.A0M(r12, j2);
                                } else {
                                    String strA00 = Fv2.A00(79);
                                    String strD9y = vln2.D9y(54, strA00);
                                    csz.A0a(strD9y);
                                    zEquals = strA00.equals(strD9y);
                                    String strD9y2 = vln2.D9y(43, "MEDIUM");
                                    csz.A0a(strD9y2);
                                    cCharAt = 0;
                                    try {
                                        cCharAt = strD9y2.charAt(0);
                                    } catch (Exception unused) {
                                    }
                                    if (cCharAt != 'F') {
                                        if (cCharAt != 'S') {
                                            if (cCharAt != 'L') {
                                                i = 2;
                                            } else {
                                                i = 1;
                                            }
                                        } else if (zEquals) {
                                            dateInstance = DateFormat.getDateTimeInstance(3, 3, localeA01);
                                        } else {
                                            dateInstance = DateFormat.getDateInstance(3, localeA01);
                                        }
                                        strA0M = dateInstance.format(Long.valueOf(j2));
                                        csz.A0p(strA0M);
                                    } else {
                                        i = 0;
                                    }
                                    if (zEquals) {
                                        dateInstance = DateFormat.getDateTimeInstance(i, 3, localeA01);
                                    } else {
                                        dateInstance = DateFormat.getDateInstance(i, localeA01);
                                    }
                                    strA0M = dateInstance.format(Long.valueOf(j2));
                                    csz.A0p(strA0M);
                                }
                            }
                        } catch (Exception e) {
                            0sS.A0N("NTMountableCharSequence", e, "nt:fb:timestamp custom-format is invalid");
                        }
                    } else if (z2) {
                        strA0M = 4Xp.A0M(r12, j2);
                    } else {
                        String strA01 = Fv2.A00(79);
                        String strD9y3 = vln2.D9y(54, strA01);
                        csz.A0a(strD9y3);
                        zEquals = strA01.equals(strD9y3);
                        String strD9y4 = vln2.D9y(43, "MEDIUM");
                        csz.A0a(strD9y4);
                        cCharAt = 0;
                        cCharAt = strD9y4.charAt(0);
                        if (cCharAt != 'F') {
                            if (cCharAt != 'S') {
                                if (cCharAt != 'L') {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                            } else if (zEquals) {
                                dateInstance = DateFormat.getDateTimeInstance(3, 3, localeA01);
                            } else {
                                dateInstance = DateFormat.getDateInstance(3, localeA01);
                            }
                            strA0M = dateInstance.format(Long.valueOf(j2));
                            csz.A0p(strA0M);
                        } else {
                            i = 0;
                        }
                        if (zEquals) {
                            dateInstance = DateFormat.getDateTimeInstance(i, 3, localeA01);
                        } else {
                            dateInstance = DateFormat.getDateInstance(i, localeA01);
                        }
                        strA0M = dateInstance.format(Long.valueOf(j2));
                        csz.A0p(strA0M);
                    }
                }
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA0M);
                LG3.A03.A01(spannableStringBuilderA0A, vln2, lg3.A02, spannableStringBuilderA0A, 0, strA0M.length(), 35, 62, 36, 63, 41, 42, 56, 51, 55, 53, 59, 61, z);
                lg3.insert(vln2.getInt(48, 0), (CharSequence) spannableStringBuilderA0A);
            } else {
                UuL.A01(r50, 0SF.A05("Can't handle Fb:Data style: ", iDAb2));
            }
        }
        return lg3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0152  */
    public 1Jx A0w(1PS r31) {
        TextUtils.TruncateAt truncateAt;
        Typeface typefaceA00;
        2QN r2;
        Vln vln = this.A00;
        9Ae r8 = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        4O7 r6 = Fv7.A0y();
        Vfr vfr = (Vfr) 195.A02(66025);
        1DG r23 = (1DG) 195.A02(16562);
        62q r5 = (62q) 195.A02(98727);
        Rq7 rq7 = (Rq7) 195.A02(166175);
        Ute ute = (Ute) 195.A02(181202);
        try {
            truncateAt = vln.D9y(75, "NONE").length() == 3 ? TextUtils.TruncateAt.END : null;
        } catch (Exception unused) {
        }
        CharSequence charSequenceA05 = A05(r23, vfr, rq7, ute, vln, r8, z2);
        if (charSequenceA05 == null) {
            return null;
        }
        Context context = r31.A0B;
        int i = vln.getInt(66, Integer.MAX_VALUE);
        Vln vlnCIu = vln.CIu(235);
        if (vlnCIu != null) {
            String string = vlnCIu.getString(38);
            if (!TextUtils.isEmpty(string)) {
                java.util.Map mapA04 = UwP.A04(string);
                float f = 18l.A09(context).fontScale;
                Iterator itA17 = 001.A17(mapA04);
                double d = -2.147483648E9d;
                while (itA17.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA17);
                    int iA00 = 001.A00(entryA1A.getValue());
                    double d2 = Double.parseDouble(001.A0p(entryA1A));
                    if (f > d2 && d2 > d) {
                        i = iA00;
                        d = d2;
                    }
                }
            }
        }
        2RU r0 = 1Rq.A04(r31, 0);
        if (!z) {
            if (i != Integer.MAX_VALUE) {
                CharSequence string2 = vln.getString(83);
                if (string2 != null) {
                    string2 = A06(r23, vfr, r8, string2, vln.BGS(87), z2);
                }
                r0.A2B(i);
                r0.A01.A0a = string2;
            } else {
                int i2 = vln.getInt(82, -1);
                if (i2 != -1 && charSequenceA05.length() > i2) {
                    try {
                        int iOffsetByCodePoints = Character.offsetByCodePoints(charSequenceA05, 0, i2);
                        if (iOffsetByCodePoints < charSequenceA05.length()) {
                            String strD9y = vln.D9y(81, "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceA05, 0, iOffsetByCodePoints);
                            if (!"".equals(strD9y)) {
                                spannableStringBuilder.append((CharSequence) strD9y);
                            }
                            charSequenceA05 = spannableStringBuilder;
                        }
                    } catch (IndexOutOfBoundsException unused2) {
                    }
                }
            }
        }
        float fBlD = vln.BlD(58, 14.0f);
        if (vln.D9y(57, "").equals("Facebook Narrow App")) {
            5KG r7 = 5KG.A0A;
            if (r5.A03(r7) != null) {
                typefaceA00 = r5.A03(r7);
            } else {
                typefaceA00 = AbstractC5207Mjj.A00(vln, 59);
            }
        } else {
            typefaceA00 = AbstractC5207Mjj.A00(vln, 59);
        }
        if (r6 != null) {
            charSequenceA05 = r6.EHG(0AL.A02(context, fBlD), charSequenceA05);
        }
        r0.A2K(charSequenceA05);
        1Rq r12 = r0.A01;
        r12.A0c = true;
        r0.A2L(false);
        r0.A2A(fBlD);
        Context context2 = r8.A00;
        1js r9 = 1js.A1h;
        1k9 r4 = 1k7.A02;
        r0.A2C(vln.BI7(r8, 50, 238, r4.A04(context2, r9)));
        r0.A23(AbstractC5207Mjj.A01(vln.D9y(61, "START")));
        r12.A0U = 1VA.A03;
        try {
            char cCharAt = vln.D9y(227, "TOP").charAt(0);
            if (cCharAt != 'B') {
                r2 = cCharAt == 'C' ? 2QN.A03 : 2QN.A04;
            } else {
                r2 = 2QN.A02;
            }
        } catch (Exception unused3) {
        }
        r0.A2J(r2);
        r0.A2I(truncateAt);
        float fBlD2 = vln.BlD(63, -1.0f);
        float fFloatValue = 0.0f;
        if (fBlD2 >= 0.0f) {
            Pair pair = new Pair(Float.valueOf(fBlD), typefaceA00);
            java.util.Map map = AbstractC5207Mjj.A03;
            Number numberA0m = 18k.A0m(pair, map);
            if (numberA0m == null) {
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(fBlD * AbstractC5207Mjj.A00);
                textPaint.setTypeface(typefaceA00);
                numberA0m = Float.valueOf(textPaint.getFontMetrics(null));
                map.put(pair, numberA0m);
            }
            fFloatValue = (fBlD2 * AbstractC5207Mjj.A00) - numberA0m.floatValue();
        }
        r12.A01 = fFloatValue;
        r0.A2M(false);
        r0.A2H(typefaceA00);
        r12.A0M = vln.BI7(r8, 71, 240, r4.A04(context2, r9));
        r12.A05 = AbstractC4978Mem.A00(vln.BlD(72, 0.0f));
        r12.A06 = AbstractC4978Mem.A00(vln.BlD(73, 0.0f));
        r12.A07 = (vln.DOH(70) == null && vln.DOH(72) == null && vln.DOH(73) == null && vln.DOH(71) == null) ? 0 : Math.max(AbstractC4978Mem.A00(vln.BlD(70, 0.0f)), 1);
        Vln vlnCIu2 = vln.CIu(78);
        if (vlnCIu2 != null) {
            r0.A1O(r31.A0C(C3767LyQ.class, "NTFBTextComponent", new Object[]{vlnCIu2, r8}, -927130530));
        }
        return r0.A24();
    }

    public Object A11(5nA r5, Object obj) {
        int i = r5.A01;
        if (i == -1048037474) {
            7Bs.A1G(r5, obj);
        } else if (i == -927130530) {
            Object[] objArr = r5.A03;
            Ssq.A03((Vln) objArr[0], (9Ae) objArr[1]).A05();
            return true;
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, null, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), this.A00};
    }
}
