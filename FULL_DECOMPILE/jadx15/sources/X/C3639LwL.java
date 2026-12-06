package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.Handler;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.facebook.litho.widget.LithoScrollView;
import java.text.BreakIterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3639LwL extends 1NX {
    public int A00;
    public 1Rt A01;
    public MB0 A02;
    public MGY A03;
    public MGV A04;
    public Integer A05;
    public String A06;
    public String A07;
    public List A08;
    public List A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static final int A03(String str, int i) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        int i2 = 0;
        while (characterInstance.next() != -1 && characterInstance.current() <= i) {
            i2++;
        }
        return i2;
    }

    public static final int A04(String str, int i) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        int i2 = 0;
        int iCurrent = 0;
        while (i2 < i && characterInstance.next() != -1) {
            iCurrent = characterInstance.current();
            i2++;
        }
        return i2 != i ? str.length() : iCurrent;
    }

    public static final 1Jx A05(1Jx r14, 65P r15, 1Rt r16, 1Rt r17, XLx xLx, C3639LwL c3639LwL) {
        if (c3639LwL.A02 == MB0.HOST_OWNED) {
            return Fv7.A0d(r16, 18l.A0w(r14));
        }
        return AbstractC5327MmX.A00(r15, r16, xLx, null, C6615NOm.A04(r14, r17, 33), null, null, null, 1, ANS.A07(), 2J6.A07(), false, true, true, false, false, true);
    }

    public static final 1Rq A06(2Gk r27, 1Rt r28, MPL mpl, CharSequence charSequence) {
        2Qs r10 = 2Qs.A08;
        2QN r11 = 2QN.A02;
        long jA0b = 2J6.A0b(mpl.A02);
        long jA0b2 = 2J6.A0b(mpl.A01);
        return 8hY.A01(mpl.A04, (TextUtils.TruncateAt) null, (5dD) null, (1PX) null, r27, r28, r10, r11, 1S9.A06(jA0b2), (1S9) null, charSequence, (CharSequence) null, (String) null, 0.0f, mpl.A00, mpl.A03, 0, 0, 0, -2430000, 255, jA0b, false, false, false);
    }

    public static final C5116MhG A07(MNF mnf, C5116MhG c5116MhG) {
        String str;
        boolean z = c5116MhG.A02;
        return (z && (str = c5116MhG.A01) != null && str.equals(mnf.A01)) ? new C5116MhG(str, Math.max(c5116MhG.A00, mnf.A00), z) : new C5116MhG(mnf.A01, mnf.A00, true);
    }

    public static final void A08(2Gk r3, 1Nv r4, 2Vu r5, C4749Mb1 c4749Mb1, MPL mpl, C3639LwL c3639LwL) {
        int i;
        int iFzs = r3.Fzs(2J6.A0b(mpl.A01));
        int i2 = 1;
        if (iFzs > 0 && (i = r4.A00) > 0) {
            int iA05 = AbstractC1600L6t.A05(i / iFzs);
            if (iA05 >= 1) {
                i2 = iA05;
            }
        } else if (r4.A00 <= 0) {
            i2 = 0;
        }
        if (!c4749Mb1.A01.equals(c3639LwL.A07) || i2 <= Fv7.A04(r5)) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i2);
        r5.A02(numValueOf);
        Function1 function1 = c3639LwL.A0A;
        if (function1 != null) {
            function1.invoke(numValueOf);
        }
    }

    public static final void A09(2Vu r2, 2Vu r3, XLx xLx, MQ3 mq3, C3639LwL c3639LwL, String str, String str2, int i, boolean z) {
        LithoScrollView lithoScrollView;
        2np r0 = mq3.A01;
        Dhj.A14(r0);
        r0.A00();
        r2.A02(new C4749Mb1(str, str2));
        int iA03 = A03(str, str.length()) + i;
        2Vu r1 = mq3.A09;
        Integer numValueOf = Integer.valueOf(iA03);
        r1.A02(numValueOf);
        mq3.A05.A03(numValueOf);
        mq3.A06.A03(numValueOf);
        mq3.A02.A03(0);
        if (z) {
            boolean zA1W = 001.A1W(c3639LwL.A02, MB0.HOST_OWNED);
            r3.A02(0);
            if (zA1W || (lithoScrollView = xLx.A01) == null) {
                return;
            }
            lithoScrollView.A0N(33);
        }
    }

    public static final void A0A(MQ3 mq3) {
        2np r2 = mq3.A04;
        Runnable runnable = (Runnable) Fv3.A0u(r2);
        if (runnable != null) {
            mq3.A00.removeCallbacks(runnable);
        }
        r2.A00();
    }

    public static final void A0B(MQ3 mq3) {
        Animator animatorA07 = AbstractC1601L6u.A07(mq3.A01);
        if (animatorA07 != null) {
            0Hq.A00(animatorA07);
            if (Fv7.A1a(mq3.A03)) {
                animatorA07.pause();
            }
        }
    }

    public static final void A0C(MQ3 mq3, C3639LwL c3639LwL, int i, int i2) {
        2np r4 = mq3.A01;
        NMI nmi = new NMI(mq3, c3639LwL, i2, 19);
        ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(i, i2);
        AbstractC1601L6u.A1C(valueAnimatorA08);
        valueAnimatorA08.setDuration(((long) (i2 - i)) * 45);
        L7F.A01(valueAnimatorA08, mq3, 47);
        valueAnimatorA08.addListener(new T4J(nmi, 6));
        r4.A03(valueAnimatorA08);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    public static final void A0D(MQ3 mq3, C3639LwL c3639LwL, String str, List list, int i, boolean z) {
        if (z) {
            A0A(mq3);
        }
        if (i >= list.size()) {
            int iA03 = A03(str, str.length());
            2np r2 = mq3.A05;
            if (iA03 > AbstractC1602L6v.A0C(r2)) {
                Integer numValueOf = Integer.valueOf(iA03);
                r2.A03(numValueOf);
                mq3.A09.A02(numValueOf);
            }
            mq3.A01.A00();
            return;
        }
        C4417MOs c4417MOs = (C4417MOs) list.get(i);
        int iA04 = A03(str, c4417MOs.A01);
        int i2 = c4417MOs.A00;
        csz.A0q(str, 0);
        int i3 = i2 + 1;
        int length = str.length();
        if (i3 > length) {
            i3 = length;
        }
        int iA05 = A03(str, i3);
        2np r1 = mq3.A05;
        int iMax = Math.max(iA04, AbstractC1602L6v.A0C(r1));
        int i4 = iA05 - iMax;
        if (iA05 <= AbstractC1602L6v.A0C(r1) || i4 <= 0) {
            int i5 = i + 1;
            AbstractC1600L6t.A1T(mq3.A02, i5);
            A0D(mq3, c3639LwL, str, list, i5, false);
            return;
        }
        int i6 = iA05 - iA04;
        long j = c4417MOs.A02 - c4417MOs.A03;
        boolean z2 = i == AbstractC1600L6t.A0C(list, 1);
        if (j <= 0) {
            if (z2 && !z) {
                mq3.A01.A00();
                NBL nbl = new NBL(mq3, c3639LwL, i);
                A0A(mq3);
                mq3.A04.A03(nbl);
                mq3.A00.postDelayed(nbl, 1500L);
                return;
            }
            C4417MOs c4417MOs2 = (C4417MOs) QJb.A13(list, i - 1);
            if (c4417MOs2 != null) {
                j = c4417MOs2.A02 - c4417MOs2.A03;
                if (j <= 0) {
                    j = ((long) i6) * 45;
                }
            } else {
                j = ((long) i6) * 45;
            }
        }
        if (i6 > 0 && iMax > iA04) {
            j = (j * ((long) i4)) / ((long) i6);
        }
        2np r6 = mq3.A01;
        NMI nmi = new NMI(mq3, c3639LwL, i, 20);
        ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(iMax, iA05);
        AbstractC1601L6u.A1C(valueAnimatorA08);
        valueAnimatorA08.setDuration(j);
        L7F.A01(valueAnimatorA08, mq3, 47);
        valueAnimatorA08.addListener(new T4J(nmi, 6));
        r6.A03(valueAnimatorA08);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0189  */
    public 1Jx render(2Gk r48) {
        int i;
        CharSequence charSequence;
        C5116MhG c5116MhGA07;
        int iA0O;
        int i2;
        int iA04;
        csz.A0q(r48, 0);
        boolean z = this.A0E;
        if (z && this.A06 == null) {
            throw 001.A0O("resetKey is required when intrinsic width stabilization is enabled");
        }
        r48.A09(-1367437190, 0);
        try {
            C6567NMp c6567NMpA08 = C6567NMp.A08(58);
            Object[] objArr = 1OA.A00;
            2Vu r16 = Fv5.A0I(r48, c6567NMpA08, objArr);
            r48.A09(-1367437189, 0);
            2np r8 = C6567NMp.A02(r48, 60);
            r48.A09(-1367437188, 0);
            2Vu r14 = C6567NMp.A04(r48, objArr, 61);
            r48.A09(-1367437187, 0);
            2np r33 = C6567NMp.A02(r48, 62);
            r48.A09(-1367437186, 0);
            2np r37 = C6567NMp.A02(r48, 63);
            r48.A09(-1367437185, 0);
            XLx xLx = (XLx) C6567NMp.A06(r48, new Object[0], 71);
            r48.A07();
            r48.A09(-1367437184, 0);
            Handler handler = (Handler) C6567NMp.A06(r48, new Object[0], 64);
            r48.A07();
            r48.A09(-1367437183, 0);
            2Vu r23 = C6567NMp.A04(r48, objArr, 59);
            r48.A09(-1367437182, 0);
            ChoreographerFrameCallbackC5431Mpm choreographerFrameCallbackC5431Mpm = (ChoreographerFrameCallbackC5431Mpm) C6567NMp.A06(r48, new Object[0], 73);
            r48.A07();
            r48.A09(-1367437181, 0);
            2np r13 = C6567NMp.A02(r48, 65);
            r48.A09(559120149, 0);
            2np r12 = C6567NMp.A02(r48, 66);
            r48.A09(559120150, 0);
            2np r11 = C6567NMp.A02(r48, 67);
            r48.A09(559120151, 0);
            2np r10 = C6567NMp.A02(r48, 68);
            r48.A09(559120152, 0);
            2np r9 = C6567NMp.A02(r48, 69);
            r48.A09(559120153, 0);
            2np r2 = C6567NMp.A02(r48, 70);
            r48.A09(559120154, 0);
            2np r1 = Fv3.A0Q(r48, C1618L7l.A04(this, 19));
            Fv6.A1X(r13, r12, r8);
            4HX.A1R(r11, r10, r9, r2);
            csz.A0l(handler);
            csz.A0m(r1);
            MQ3 mq3 = new MQ3();
            mq3.A01 = r13;
            mq3.A06 = r12;
            mq3.A05 = r8;
            mq3.A09 = r16;
            mq3.A02 = r11;
            mq3.A08 = r10;
            mq3.A07 = r9;
            mq3.A04 = r2;
            mq3.A00 = handler;
            mq3.A03 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r48.A09(559120155, 0);
            2Vw.A00(r48, L7M.A00(handler, this, choreographerFrameCallbackC5431Mpm, mq3, 40), new Object[]{Unit.INSTANCE});
            r48.A07();
            r48.A09(559120156, 0);
            MPL mpl = (MPL) C1664L9f.A02(r48, this, new Object[]{this.A04, this.A03, this.A05}, 149);
            r48.A07();
            r48.A09(559120157, 0);
            Boolean boolValueOf = Boolean.valueOf(z);
            TextPaint textPaint = (TextPaint) C6571NMt.A00(r48, mpl, this, new Object[]{mpl, boolValueOf}, 89);
            r48.A07();
            List list = this.A08;
            if (list.isEmpty()) {
                i = this.A0D ? 5 : 0;
            }
            r48.A09(559120158, 0);
            C1664L9f.A04(r48, mq3, this, new Object[]{Boolean.valueOf(this.A0C)}, 148);
            r48.A07();
            r48.A09(559120180, 0);
            String str = this.A07;
            String str2 = this.A06;
            Boolean boolValueOf2 = Boolean.valueOf(this.A0D);
            2Vw.A00(r48, L7M.A00(r23, this, choreographerFrameCallbackC5431Mpm, xLx, 41), new Object[]{str, str2, boolValueOf2, false, this.A09, Boolean.valueOf(this.A0B)});
            r48.A07();
            r48.A09(559120181, 0);
            2Vw.A00(r48, new NMY(i, 1, r8, r23, r14, r33, r16, xLx, this, r37, mq3), new Object[]{str, str2, list, boolValueOf2, false});
            r48.A07();
            r48.A09(559120182, 0);
            2Vw.A00(r48, L7M.A00(r23, this, xLx, handler, 42), new Object[]{r23.getValue()});
            C4749Mb1 c4749Mb1 = (C4749Mb1) Fv4.A0i(r48, r14);
            String str3 = c4749Mb1.A01;
            int iA05 = Fv7.A04(r16);
            int i3 = mpl.A03;
            int length = str3.length();
            if (length == 0 || iA05 <= 0) {
                charSequence = "";
            } else {
                int iA03 = A03(str3, length);
                int iA06 = iA05 >= iA03 ? length : A04(str3, iA05);
                if (iA06 >= length || (iA0O = QJX.A0O(str3, ' ', iA06 + 1)) < 0) {
                    iA0O = length;
                }
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(str3.substring(0, iA0O));
                for (int iMin = Math.min(iA05, i); -1 < iMin && (i2 = iA05 - iMin) < iA03 && (iA04 = A04(str3, i2)) < length; iMin--) {
                    int iA07 = A04(str3, i2 + 1);
                    float f = 1.0f;
                    if (i > 0) {
                        float f2 = iMin / i;
                        if (f2 <= 1.0f) {
                            f = f2;
                        }
                    }
                    AbstractC1601L6u.A1G(spannableStringBuilderA0A, Color.argb((int) (f * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3)), iA04, iA07, 33);
                }
                int length2 = spannableStringBuilderA0A.length();
                charSequence = spannableStringBuilderA0A;
                if (length2 > iA06) {
                    spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(0), iA06, spannableStringBuilderA0A.length(), 33);
                    charSequence = spannableStringBuilderA0A;
                }
            }
            r48.A09(559120183, 0);
            2Vu r3 = C6567NMp.A04(r48, objArr, 72);
            MNF mnf = null;
            if (!z || textPaint == null) {
                c5116MhGA07 = null;
            } else {
                int iCeil = charSequence.length() == 0 ? 0 : ((int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint))) + 1;
                String str4 = c4749Mb1.A00;
                mnf = new MNF();
                mnf.A01 = str4;
                mnf.A00 = iCeil;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5116MhGA07 = A07(mnf, (C5116MhG) r3.getValue());
            }
            r48.A09(559120184, 0);
            2Vw.A00(r48, C6571NMt.A02(mnf, r3, this, 88), new Object[]{boolValueOf, mnf});
            r48.A07();
            if (z) {
                if (c5116MhGA07 != null) {
                    return AbstractC1600L6t.A0T(new NPQ(r48, r23, xLx, c5116MhGA07, c4749Mb1, mpl, choreographerFrameCallbackC5431Mpm, this, charSequence));
                }
                throw 001.A0P();
            }
            VdJ vdJ = new VdJ(3, charSequence, this, r48, choreographerFrameCallbackC5431Mpm, mpl, r23, c4749Mb1);
            20X r4 = 1Rt.A02;
            return A05(new 2tA(r4, vdJ), r48, this.A01, r4, xLx, this);
        } catch (Throwable th) {
            r48.A07();
            throw th;
        }
    }
}
