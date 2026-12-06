package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3617Lvy extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 1Pz A02;
    public C5421Mpc A03;
    public StatusElementModel.StatusActivityElementModel A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function3 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public static final 0V3 A0L = 0Uz.A01(L7B.A06(25));
    public static final 0V3 A0K = 0Uz.A01(L7B.A06(24));

    public static final int A03(EditText editText, CharSequence charSequence, int i) {
        int compoundPaddingLeft = editText.getCompoundPaddingLeft() + editText.getCompoundPaddingRight();
        int length = charSequence.length();
        TextPaint paint = editText.getPaint();
        int i2 = i - compoundPaddingLeft;
        if (i2 < 1) {
            i2 = 1;
        }
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, length, paint, i2).setBreakStrategy(editText.getBreakStrategy()).setHyphenationFrequency(editText.getHyphenationFrequency()).build();
        csz.A0a(staticLayoutBuild);
        5dB it = 1Zw.A0H(0, staticLayoutBuild.getLineCount()).iterator();
        if (it.hasNext()) {
            5dB r3 = it;
            Integer numValueOf = Integer.valueOf(AbstractC1600L6t.A05(staticLayoutBuild.getLineWidth(r3.A00())));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(AbstractC1600L6t.A05(staticLayoutBuild.getLineWidth(r3.A00())));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            int iIntValue = numValueOf.intValue();
            if (iIntValue > 0) {
                return iIntValue + compoundPaddingLeft;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    private final FDSText A04(Integer num, String str, List list, int i, int i2) {
        L78 l78;
        boolean z;
        String str2 = str;
        Object obj = str2;
        if (list != null) {
            obj = str2;
            if (!list.isEmpty()) {
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str2);
                4aj r23 = (4aj) 195.A02(147469);
                FbUserSession fbUserSession = this.A01;
                if (this.A0I) {
                    z = num == 0Rv.A00;
                }
                4aj.A06((Typeface) (this.A0G ? A0L : A0K).getValue(), spannableStringA0I, fbUserSession, r23, list, (Function0) null, z);
                obj = spannableStringA0I;
            }
        }
        CharSequence charSequence = (CharSequence) obj;
        L78 l78A0Q = L78.A00.A0Q(Fv5.A06(i));
        20X r2 = 1Rt.A02;
        AbstractC1610L7d abstractC1610L7dA06 = AbstractC1610L7d.A06(((AbstractC1610L7d) l78A0Q.A0F(null, 2H1.A01(r2))).A0L(2JS.A04), Fv6.A0o());
        5Hc r18 = 5Hc.A0K;
        1js r16 = 1js.A1h;
        C2496Ld7 c2496Ld7 = new C2496Ld7(TextUtils.TruncateAt.END, null, 2Qs.A02, null, null, null, i2, 384951, 0L, false, true);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            l78 = iIntValue != 1 ? (L78) abstractC1610L7dA06.A0F(null, 2Jv.A05(r2, 2qs.A04)) : (L78) abstractC1610L7dA06.A0F(null, 20Y.A0C(r2, 0.0f)).A0F(null, 2Jv.A05(r2, 2qs.A04));
        } else {
            l78 = (L78) abstractC1610L7dA06.A0K();
        }
        return new FDSText(r16, l78, r18, null, c2496Ld7, charSequence);
    }

    public static final C4319MKq A05(Context context, String str) {
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
        Typeface typefaceA04 = 6jp.A04(context, 4MF.A00((4sq) null), MEL.HEADLINE4);
        if (typefaceA04 == null) {
            typefaceA04 = Typeface.DEFAULT;
        }
        csz.A0p(typefaceA04);
        return MS3.A00(typefaceA04, str, displayMetricsA0D.density, displayMetricsA0D.scaledDensity, 15.0f, 80, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:56:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:67:0x0202  */
    /* JADX WARN: Code duplicated, block: B:70:0x0279  */
    /* JADX WARN: Code duplicated, block: B:72:0x0290  */
    /* JADX WARN: Code duplicated, block: B:76:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:97:0x0395  */
    /* JADX WARN: Code duplicated, block: B:98:0x03a5  */
    public 1Jx render(2Gk r67) {
        boolean z;
        boolean z2;
        int iIntValue;
        String strA0J;
        2Vu r49;
        2np r47;
        2Vu r50;
        2np r48;
        C4319MKq c4319MKq;
        int iA03;
        20X r8;
        long jA07;
        ArrayList arrayListA0z;
        String str;
        Object objA04;
        NPF npf;
        Object objInvoke;
        2JS r41;
        2JR r42;
        ArrayList arrayListA0z2;
        L79 l79;
        long jA0O;
        String str2;
        csz.A0q(r67, 0);
        r67.A09(1596950006, 0);
        try {
            C6559NMh c6559NMhA02 = C6559NMh.A02(this, 49);
            Object[] objArr = 1OA.A00;
            2Vu r51 = ANR.A0U(r67, c6559NMhA02, objArr);
            String str3 = (String) r51.getValue();
            StatusElementModel.StatusActivityElementModel statusActivityElementModel = this.A04;
            String str4 = statusActivityElementModel.A03;
            String str5 = str4;
            if (str4 == null) {
                str4 = "";
            }
            if (str4.length() > 0) {
                String str6 = statusActivityElementModel.A05;
                if (str6 == null) {
                    str6 = "";
                }
                z = str6.length() > 0;
            }
            4MF r7 = 4MF.A00((4sq) null);
            Context context = r67.A0D.A0B;
            Typeface typefaceA04 = 6jp.A04(context, r7, MEL.HEADLINE4);
            if (typefaceA04 == null) {
                typefaceA04 = Typeface.DEFAULT;
            }
            DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
            if (this.A0H && this.A02 != null) {
                z2 = this.A03 != null;
            }
            Integer num = statusActivityElementModel.A02;
            if (statusActivityElementModel.A0A) {
                iIntValue = 2132038401;
            } else {
                if (num != null) {
                    iIntValue = num.intValue();
                    if (iIntValue == 2132038436) {
                        Configuration configuration = 18l.A0A(context).getConfiguration();
                        String str7 = Fv6.A14("LLL", configuration.getLocales().isEmpty() ? Locale.getDefault() : configuration.getLocales().get(0)).format(new Date());
                        csz.A0p(str7);
                        strA0J = 2ZT.A0J(r67, str7, iIntValue);
                    }
                    r67.A09(1596950007, 0);
                    int iA04 = Fv8.A03(r67, new C6553NMb(displayMetricsA0D, typefaceA04, strA0J, 10), new Object[]{strA0J});
                    r67.A09(1596950008, 0);
                    r49 = 2Vk.A01(r67, L7B.A06(27), objArr);
                    r67.A07();
                    r67.A09(1596950009, 0);
                    r47 = L7B.A01(r67, 29);
                    r67.A09(1596950010, 0);
                    r50 = ANR.A0U(r67, L7B.A06(28), objArr);
                    r67.A09(1596950011, 0);
                    r48 = L7B.A01(r67, 30);
                    r67.A09(1596950012, 0);
                    2Vu r20 = ANR.A0U(r67, L7B.A06(26), objArr);
                    r67.A09(1596950013, 0);
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    c4319MKq = (C4319MKq) 2Gp.A00(r67, new C6525NKz(r67, str3, 1, z2), new Object[]{str3, boolValueOf});
                    r67.A07();
                    r67.A09(1596950014, 0);
                    iA03 = Fv8.A03(r67, new C6531NLf(typefaceA04, displayMetricsA0D, r49, r50, c4319MKq, this, str3, iA04, z2), new Object[]{str3, boolValueOf, Integer.valueOf(iA04), r49.getValue(), r50.getValue()});
                    r8 = 1Rt.A02;
                    if (z) {
                        jA07 = 2J6.A0S();
                    } else {
                        jA07 = ANS.A07();
                    }
                    1Rt r56 = 20Y.A0B(20Y.A0S(Fv6.A0R(r8, jA07), "StatusBubbleActivityContainer"));
                    arrayListA0z = 001.A0z();
                    if (z) {
                        r41 = 2JS.A04;
                        r42 = 2JR.A03;
                        1Rt r36 = Fv6.A0S(r8, 2J6.A0T());
                        arrayListA0z2 = 001.A0z();
                        if (str5 == null) {
                            str5 = "";
                        }
                        5Hc r60 = 5Hc.A0K;
                        1js r58 = 1js.A1h;
                        2Qs r26 = 2Qs.A02;
                        C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, r26, null, null, null, 0, 516095, 0L, false, false);
                        l79 = L78.A00;
                        jA0O = 2J6.A0O();
                        arrayListA0z2.add(new FDSText(r58, (L78) AbstractC1610L7d.A09(l79, 1S9.A06(jA0O)).A0K(), r60, null, c2496Ld7, str5));
                        str2 = statusActivityElementModel.A05;
                        if (str2 == null) {
                            str2 = "";
                        }
                        arrayListA0z2.add(new FDSText(1js.A2C, (L78) l79.A0K(), r60, null, new C2496Ld7(null, null, r26, null, null, null, 0, 516095, 0L, false, false), str2));
                        if (this.A0J) {
                            1Rt r24 = C6611NOi.A01(20Y.A0B(Fv6.A0X(r8, jA0O)), this, 15);
                            ArrayList arrayListA0z3 = 001.A0z();
                            arrayListA0z3.add(new C1834LHb(ady.A78, EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED, 1js.A29, (L78) AbstractC1610L7d.A0A((AbstractC1610L7d) l79.A0G(2ZT.A0I(r67, 2132036325)), 1S9.A06(jA0O)), false));
                            arrayListA0z2.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z3, false));
                        }
                        arrayListA0z.add(new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z2, false));
                    }
                    if (z2) {
                        npf = new NPF(r67, r47, r48, r49, r50, r51, this, str3, strA0J, z);
                        if (18m.A1b(this.A06)) {
                            objInvoke = new 2tA(2QL.A04(r8), new C6626NOx(iA03, 2, displayMetricsA0D, npf));
                        } else {
                            objInvoke = npf.invoke(Integer.valueOf(iA03), null);
                        }
                        arrayListA0z.add(objInvoke);
                    } else {
                        str = statusActivityElementModel.A07;
                        if ((str != null ? str : "").length() > 0) {
                            if (c4319MKq != null || c4319MKq.A01 < 3 || !18m.A1b(this.A07)) {
                                objA04 = A04(0Rv.A00, str3, statusActivityElementModel.A08, iA03, 3);
                            } else if (csz.areEqual(r20.getValue(), str3) || !18m.A1b(this.A05)) {
                                List list = statusActivityElementModel.A08;
                                FDSText fDSTextA04 = A04(0Rv.A00, str3, list, iA03, Integer.MAX_VALUE);
                                FDSText fDSTextA05 = A04(0Rv.A01, str3, list, iA03, 3);
                                Function1 function1 = this.A0C;
                                C2863Ljn c2863Ljn = new C2863Ljn();
                                c2863Ljn.A01 = fDSTextA04;
                                c2863Ljn.A00 = fDSTextA05;
                                c2863Ljn.A03 = function1;
                                c2863Ljn.A02 = null;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                objA04 = c2863Ljn;
                            } else {
                                List list2 = statusActivityElementModel.A08;
                                int iA01 = 20T.A01(c4319MKq.A00 - (displayMetricsA0D.density * 8.0f));
                                if (iA01 < 0) {
                                    iA01 = 0;
                                }
                                Integer numValueOf = Integer.valueOf(iA01);
                                C6516NKq c6516NKq = new C6516NKq(str3, r20, 8);
                                FDSText fDSTextA06 = A04(0Rv.A00, str3, list2, iA03, Integer.MAX_VALUE);
                                FDSText fDSTextA07 = A04(0Rv.A01, str3, list2, iA03, 3);
                                Function1 function2 = this.A0C;
                                int iIntValue2 = numValueOf.intValue();
                                FDSText fDSTextA08 = A04(0Rv.A0C, str3, list2, iA03, Integer.MAX_VALUE);
                                csz.A0q(str3, 0);
                                MLA mla = new MLA();
                                mla.A02 = str3;
                                mla.A01 = fDSTextA08;
                                mla.A00 = iIntValue2;
                                mla.A03 = c6516NKq;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C2863Ljn c2863Ljn2 = new C2863Ljn();
                                c2863Ljn2.A01 = fDSTextA06;
                                c2863Ljn2.A00 = fDSTextA07;
                                c2863Ljn2.A03 = function2;
                                c2863Ljn2.A02 = mla;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                objA04 = c2863Ljn2;
                            }
                            arrayListA0z.add(objA04);
                        }
                    }
                    return new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                iIntValue = 2132038400;
            }
            strA0J = 2ZT.A0I(r67, iIntValue);
            r67.A09(1596950007, 0);
            int iA05 = Fv8.A03(r67, new C6553NMb(displayMetricsA0D, typefaceA04, strA0J, 10), new Object[]{strA0J});
            r67.A09(1596950008, 0);
            r49 = 2Vk.A01(r67, L7B.A06(27), objArr);
            r67.A07();
            r67.A09(1596950009, 0);
            r47 = L7B.A01(r67, 29);
            r67.A09(1596950010, 0);
            r50 = ANR.A0U(r67, L7B.A06(28), objArr);
            r67.A09(1596950011, 0);
            r48 = L7B.A01(r67, 30);
            r67.A09(1596950012, 0);
            2Vu r21 = ANR.A0U(r67, L7B.A06(26), objArr);
            r67.A09(1596950013, 0);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            c4319MKq = (C4319MKq) 2Gp.A00(r67, new C6525NKz(r67, str3, 1, z2), new Object[]{str3, boolValueOf2});
            r67.A07();
            r67.A09(1596950014, 0);
            iA03 = Fv8.A03(r67, new C6531NLf(typefaceA04, displayMetricsA0D, r49, r50, c4319MKq, this, str3, iA05, z2), new Object[]{str3, boolValueOf2, Integer.valueOf(iA05), r49.getValue(), r50.getValue()});
            r8 = 1Rt.A02;
            if (z) {
                jA07 = 2J6.A0S();
            } else {
                jA07 = ANS.A07();
            }
            1Rt r57 = 20Y.A0B(20Y.A0S(Fv6.A0R(r8, jA07), "StatusBubbleActivityContainer"));
            arrayListA0z = 001.A0z();
            if (z) {
                r41 = 2JS.A04;
                r42 = 2JR.A03;
                1Rt r37 = Fv6.A0S(r8, 2J6.A0T());
                arrayListA0z2 = 001.A0z();
                if (str5 == null) {
                    str5 = "";
                }
                5Hc r61 = 5Hc.A0K;
                1js r59 = 1js.A1h;
                2Qs r27 = 2Qs.A02;
                C2496Ld7 c2496Ld8 = new C2496Ld7(null, null, r27, null, null, null, 0, 516095, 0L, false, false);
                l79 = L78.A00;
                jA0O = 2J6.A0O();
                arrayListA0z2.add(new FDSText(r59, (L78) AbstractC1610L7d.A09(l79, 1S9.A06(jA0O)).A0K(), r61, null, c2496Ld8, str5));
                str2 = statusActivityElementModel.A05;
                if (str2 == null) {
                    str2 = "";
                }
                arrayListA0z2.add(new FDSText(1js.A2C, (L78) l79.A0K(), r61, null, new C2496Ld7(null, null, r27, null, null, null, 0, 516095, 0L, false, false), str2));
                if (this.A0J) {
                    1Rt r25 = C6611NOi.A01(20Y.A0B(Fv6.A0X(r8, jA0O)), this, 15);
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(new C1834LHb(ady.A78, EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED, 1js.A29, (L78) AbstractC1610L7d.A0A((AbstractC1610L7d) l79.A0G(2ZT.A0I(r67, 2132036325)), 1S9.A06(jA0O)), false));
                    arrayListA0z2.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z4, false));
                }
                arrayListA0z.add(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z2, false));
            }
            if (z2) {
                npf = new NPF(r67, r47, r48, r49, r50, r51, this, str3, strA0J, z);
                if (18m.A1b(this.A06)) {
                    objInvoke = new 2tA(2QL.A04(r8), new C6626NOx(iA03, 2, displayMetricsA0D, npf));
                } else {
                    objInvoke = npf.invoke(Integer.valueOf(iA03), null);
                }
                arrayListA0z.add(objInvoke);
            } else {
                str = statusActivityElementModel.A07;
                if ((str != null ? str : "").length() > 0) {
                    if (c4319MKq != null) {
                        objA04 = A04(0Rv.A00, str3, statusActivityElementModel.A08, iA03, 3);
                    } else {
                        objA04 = A04(0Rv.A00, str3, statusActivityElementModel.A08, iA03, 3);
                    }
                    arrayListA0z.add(objA04);
                }
            }
            return new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
