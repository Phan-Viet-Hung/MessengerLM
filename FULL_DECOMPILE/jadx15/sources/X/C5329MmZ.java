package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5329MmZ {
    public static final C5329MmZ A00 = new C5329MmZ();

    public static final LayerDrawable A00(Integer num, float f, int i, int i2) {
        9A6 r3 = Fv6.A0j();
        r3.setCornerRadius(f);
        r3.setColor(i);
        if (num != null && i2 > 0.0f) {
            r3.setStroke(i2, num.intValue());
        }
        return new LayerDrawable((Drawable[]) 3Bc.A0C(new Drawable[]{r3}).toArray(new Drawable[0]));
    }

    public static final C2394LbH A01(emx emxVar, 1PS r4, Integer num, Function0 function0, int i, long j, long j2) {
        1P0 r0 = A04(emxVar, r4, null, num, function0, i, j, j2);
        C2394LbH c2394LbH = new C2394LbH();
        c2394LbH.A02 = r0;
        c2394LbH.A01 = j;
        c2394LbH.A00 = j2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2394LbH;
    }

    public static final 1P0 A02(emx emxVar, 1PS r7, long j, boolean z) {
        int i;
        1js r0;
        csz.A0n(emxVar);
        C4850Mch c4850Mch = emxVar.A0O;
        if (z) {
            i = 2132476356;
            r0 = 1js.A01;
        } else {
            i = 2132476359;
            r0 = 1js.A29;
        }
        return A05(emxVar, r7, Integer.valueOf(C4850Mch.A00(c4850Mch, r0)), i, j, j);
    }

    public static final 1P0 A03(emx emxVar, 1PS r8, CharSequence charSequence, long j, boolean z) {
        csz.A0q(emxVar, 0);
        Context context = emxVar.A00;
        C4850Mch c4850Mch = emxVar.A0O;
        Drawable drawable = context != null ? context.getDrawable(z ? 2132476354 : 2132476337) : null;
        1PW r0 = r8.A0E;
        int iA08 = AbstractC1600L6t.A08(r0, 1, j);
        int iA09 = AbstractC1600L6t.A08(r0, 1, j);
        if (drawable != null) {
            drawable.setBounds(0, 0, iA08, iA09);
        }
        int iA00 = C4850Mch.A00(c4850Mch, 1js.A29);
        if (drawable != null) {
            AbstractC1602L6v.A1A(drawable, iA00);
        }
        2Ib r1 = 2IW.A00(r8);
        AbstractC1602L6v.A1B(drawable, ImageView.ScaleType.FIT_CENTER, r1, true);
        r1.A18(iA08);
        r1.A0z(iA09);
        if (charSequence != null) {
            r1.A1m(charSequence);
        }
        return r1.A23();
    }

    public static final 1P0 A04(emx emxVar, 1PS r8, CharSequence charSequence, Integer num, Function0 function0, int i, long j, long j2) {
        boolean zA1Q = 18m.A1Q(emxVar, r8);
        Context context = emxVar.A00;
        Drawable drawable = (context == null || i == 0) ? null : context.getDrawable(i);
        1PW r3 = r8.A0E;
        int iA08 = AbstractC1600L6t.A08(r3, zA1Q ? 1 : 0, j);
        int iA09 = AbstractC1600L6t.A08(r3, zA1Q ? 1 : 0, j2);
        if (drawable != null) {
            drawable.setBounds(0, 0, iA08, iA09);
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (drawable != null) {
                AbstractC1602L6v.A1A(drawable, iIntValue);
            }
        }
        2Ib r2 = 2IW.A00(r8);
        AbstractC1602L6v.A1B(drawable, ImageView.ScaleType.FIT_CENTER, r2, zA1Q);
        r2.A18(iA08);
        r2.A0z(iA09);
        r2.A0b(0.0f);
        if (function0 != null) {
            r2.A1I(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(function0, 51)));
            Fv3.A1N(r2);
        }
        if (charSequence != null) {
            r2.A1m(charSequence);
        }
        return r2.A23();
    }

    public static final 1P0 A05(emx emxVar, 1PS r5, Integer num, int i, long j, long j2) {
        return A04(emxVar, r5, null, num, null, i, j, j2);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    public final SpannableStringBuilder A06(emx emxVar, String str, int i) {
        String strGroup;
        List listAsList;
        Integer numA1Q;
        int iIntValue;
        C2457LcO c2457LcO;
        String string = str;
        csz.A0q(emxVar, 0);
        Context context = emxVar.A00;
        if (context != null) {
            String string2 = str == null ? context.getString(i) : string;
            if (Pattern.compile("%(\\d+)\\$s").matcher(string2).find()) {
                Context context2 = emxVar.A00;
                if (context2 != null) {
                    String string3 = context2.getString(2132017540);
                    String string4 = context2.getString(2132017539);
                    String string5 = context2.getString(2132017536);
                    String string6 = context2.getString(2132017538);
                    String string7 = context2.getString(2132017537);
                    String string8 = context2.getString(2132017545);
                    String string9 = context2.getString(2132017544);
                    String string10 = context2.getString(2132017541);
                    String string11 = context2.getString(2132017543);
                    String string12 = context2.getString(2132017542);
                    listAsList = Arrays.asList(new C2457LcO(string3, string8), new C2457LcO(string4, string9));
                    List listSingletonList = Collections.singletonList(new C2457LcO(string5, string10));
                    if (i != 2132017533 && i != 2132017535 && i != 2132017534) {
                        if (i == 2132017546 || i == 2132017524) {
                            listAsList = listSingletonList;
                        } else {
                            if (i == 2132017528) {
                                c2457LcO = new C2457LcO(string6, string11);
                            } else if (i == 2132017532 || i == 2132017529) {
                                c2457LcO = new C2457LcO(string7, string12);
                            } else if (i == 2132017530 || i == 2132017531) {
                                c2457LcO = new C2457LcO(string6, string10);
                            } else {
                                listAsList = QJa.A00;
                            }
                            listAsList = Collections.singletonList(c2457LcO);
                        }
                    }
                } else {
                    listAsList = QJa.A00;
                }
                if (!listAsList.isEmpty()) {
                    Context context3 = emxVar.A00;
                    if (context3 != null) {
                        if (str == null) {
                            string = context3.getString(i);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        ArrayList<0Li> arrayListA0z = 001.A0z();
                        Matcher matcher = Pattern.compile("%(\\d+)\\$s").matcher(string);
                        int iEnd = 0;
                        while (matcher.find()) {
                            spannableStringBuilder.append((CharSequence) string.substring(iEnd, matcher.start()));
                            String strGroup2 = matcher.group(1);
                            if (strGroup2 != null && (numA1Q = Skh.A1Q(strGroup2)) != null && (iIntValue = numA1Q.intValue()) > 0 && iIntValue <= listAsList.size()) {
                                C2457LcO c2457LcO2 = (C2457LcO) listAsList.get(iIntValue - 1);
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) c2457LcO2.A00);
                                arrayListA0z.add(new 0Li(Integer.valueOf(length), Integer.valueOf(spannableStringBuilder.length()), c2457LcO2));
                            }
                            iEnd = matcher.end();
                        }
                        spannableStringBuilder.append((CharSequence) string.substring(iEnd));
                        for (0Li r1 : arrayListA0z) {
                            int iA00 = 001.A00(r1.first);
                            int iA01 = 001.A00(r1.second);
                            spannableStringBuilder.setSpan(new LB0(r1.third, emxVar, 1), iA00, iA01, 33);
                            AbstractC1601L6u.A1G(spannableStringBuilder, C4850Mch.A00(emxVar.A0O, 1js.A0E), iA00, iA01, 33);
                        }
                        Matcher matcher2 = Pattern.compile("\\*\\*(.*?)\\*\\*").matcher(spannableStringBuilder);
                        ArrayList arrayListA0z2 = 001.A0z();
                        while (matcher2.find()) {
                            Integer numValueOf = Integer.valueOf(matcher2.start());
                            String strGroup3 = matcher2.group(1);
                            if (strGroup3 != null) {
                                18l.A1P(numValueOf, strGroup3, arrayListA0z2);
                            }
                        }
                        Iterator it = QJb.A1M(arrayListA0z2).iterator();
                        while (it.hasNext()) {
                            02y r0 = 18k.A1B(it);
                            int iA0E = AbstractC1602L6v.A0E(r0);
                            String str2 = (String) r0.second;
                            int length2 = str2.length() + iA0E;
                            spannableStringBuilder.replace(iA0E, length2 + 4, (CharSequence) str2);
                            spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(1), iA0E, length2, 33);
                        }
                        return spannableStringBuilder;
                    }
                }
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            Matcher matcher3 = Pattern.compile("\\[(.*?)\\]\\s*\\((.*?)\\)").matcher(string2);
            int iEnd2 = 0;
            while (matcher3.find()) {
                String strSubstring = string2.substring(iEnd2, matcher3.start());
                String strGroup4 = matcher3.group(1);
                if (strGroup4 != null && (strGroup = matcher3.group(2)) != null) {
                    spannableStringBuilder2.append((CharSequence) strSubstring);
                    int length3 = spannableStringBuilder2.length();
                    spannableStringBuilder2.append((CharSequence) strGroup4);
                    int length4 = spannableStringBuilder2.length();
                    spannableStringBuilder2.setSpan(new LB1(strGroup, emxVar, 0), length3, length4, 33);
                    AbstractC1601L6u.A1G(spannableStringBuilder2, C4850Mch.A00(emxVar.A0O, 1js.A0E), length3, length4, 33);
                    iEnd2 = matcher3.end();
                }
            }
            spannableStringBuilder2.append((CharSequence) string2.substring(iEnd2));
            Matcher matcher4 = Pattern.compile("\\*\\*(.*?)\\*\\*").matcher(spannableStringBuilder2);
            ArrayList arrayListA0z3 = 001.A0z();
            while (matcher4.find()) {
                Integer numValueOf2 = Integer.valueOf(matcher4.start());
                String strGroup5 = matcher4.group(1);
                if (strGroup5 != null) {
                    18l.A1P(numValueOf2, strGroup5, arrayListA0z3);
                }
            }
            Iterator it2 = QJb.A1M(arrayListA0z3).iterator();
            while (it2.hasNext()) {
                02y r2 = 18k.A1B(it2);
                int iA0E2 = AbstractC1602L6v.A0E(r2);
                String str3 = (String) r2.second;
                int length5 = str3.length() + iA0E2;
                spannableStringBuilder2.replace(iA0E2, length5 + 4, (CharSequence) str3);
                spannableStringBuilder2.setSpan(AbstractC1600L6t.A0J(1), iA0E2, length5, 33);
            }
            return spannableStringBuilder2;
        }
        return new SpannableStringBuilder();
    }
}
