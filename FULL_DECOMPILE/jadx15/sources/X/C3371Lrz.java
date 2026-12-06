package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.common.callercontext.CallerContext;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3371Lrz extends 1NX {
    public CallerContext A00;
    public MQS A01;
    public C5035Mfm A02;
    public C2416Lbd A03;
    public C4351MLy A04;
    public String A05;

    private final CharSequence A03(String str, CharSequence charSequence) {
        int length;
        if (charSequence != null && str != null && (length = str.length()) != 0) {
            String string = charSequence.toString();
            Locale locale = Locale.getDefault();
            csz.A0a(locale);
            String lowerCase = string.toLowerCase(locale);
            Locale locale2 = Locale.getDefault();
            csz.A0a(locale2);
            int iA0V = QJX.A0V(lowerCase, str.toLowerCase(locale2), 0, false);
            if (iA0V != -1) {
                StyleSpan styleSpanA0J = AbstractC1600L6t.A0J(1);
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
                spannableStringBuilderA0A.setSpan(styleSpanA0J, iA0V, length + iA0V, 18);
                return spannableStringBuilderA0A;
            }
        }
        return charSequence;
    }

    public 1Jx render(2Gk r12) {
        CharSequence charSequence;
        LH3 lh3;
        CharSequence charSequence2;
        csz.A0q(r12, 0);
        r12.A09(1062428631, 0);
        try {
            2Vu r5 = 2Vk.A01(r12, C6566NMo.A07(82), 1OA.A00);
            r12.A07();
            r12.A09(1062428632, 0);
            1js r0 = 1js.A2C;
            1PS r7 = r12.A0D;
            int iA04 = AbstractC5343Mmn.A04(r0, r7, r12);
            C5035Mfm c5035Mfm = this.A02;
            if (!csz.areEqual(c5035Mfm, C5035Mfm.A04)) {
                if (c5035Mfm.A03) {
                    MK0 mk0 = this.A01.A03;
                    if (mk0 instanceof LHo) {
                        LGM lgmA0C = AbstractC5347Mmr.A0C(r7);
                        CharSequence charSequence3 = c5035Mfm.A02;
                        String str = this.A05;
                        lgmA0C.A0Y(A03(str, charSequence3));
                        LI4 li4 = c5035Mfm.A01;
                        if (li4 != null && str != null && str.length() != 0 && (charSequence = li4.A02) != null) {
                            li4.A02 = A03(str, charSequence);
                        }
                        lgmA0C.A0W(li4);
                        ((AbstractC1830LGw) lgmA0C).A01 = c5035Mfm.A00;
                        lgmA0C.A0F = true;
                        csz.A0q(mk0, 0);
                        LH0 lh0 = new LH0(r7);
                        lh0.A04 = true;
                        lh0.A03 = this.A03.A03;
                        lh0.A00 = iIP.A02;
                        lh0.A0P(String.valueOf(c5035Mfm.A02));
                        lh0.A01 = lgmA0C;
                        lh0.A02 = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r12, this, 22));
                        LH3.A08(lh0).A1T(new 2LP((1PS) null, (Function0) null, L89.A00(r5, this, r12, 7)));
                        lh0.A04 = true;
                        lh3 = lh0;
                    }
                } else {
                    LGM lgmA0C2 = AbstractC5347Mmr.A0C(r7);
                    CharSequence charSequence4 = c5035Mfm.A02;
                    CharSequence charSequence5 = charSequence4;
                    if (charSequence4 != null) {
                        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence4);
                        spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(iA04), 0, spannableStringBuilderA0A.length(), 18);
                        charSequence5 = spannableStringBuilderA0A;
                    }
                    lgmA0C2.A0Y(charSequence5);
                    LI4 li5 = c5035Mfm.A01;
                    if (li5 != null && (charSequence2 = li5.A02) != null) {
                        SpannableStringBuilder spannableStringBuilderA0A2 = Fv3.A0A(charSequence2);
                        spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(iA04), 0, spannableStringBuilderA0A2.length(), 18);
                        li5.A02 = spannableStringBuilderA0A2;
                    }
                    lgmA0C2.A0W(li5);
                    ((AbstractC1830LGw) lgmA0C2).A01 = c5035Mfm.A00;
                    lgmA0C2.A0F = true;
                    CharSequence charSequence6 = c5035Mfm.A02;
                    LI4 li6 = c5035Mfm.A01;
                    lgmA0C2.A0P(002.A0J(li6 != null ? li6.A02 : null, " ", 18m.A0m(charSequence6)));
                    LH3.A08(lgmA0C2).A1T(ANR.A0T(L89.A00(r5, this, r12, 6)));
                    lh3 = lgmA0C2;
                }
                return lh3.A0D(this.A00);
            }
            return null;
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
