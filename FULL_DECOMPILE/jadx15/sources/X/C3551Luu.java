package X;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Luu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3551Luu extends 1NX {
    public static final int A08 = 2RK.A0A.textSizeSp;
    public int A00;
    public long A01;
    public 1Rt A02;
    public 2Qs A03;
    public XLx A04;
    public String A05;
    public Function0 A06;
    public boolean A07;

    public static final int A03(String str, int i) {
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

    public 1Jx render(2Gk r24) {
        int iA0O;
        int iA03;
        csz.A0q(r24, 0);
        r24.A09(944323743, 0);
        try {
            C1655L8w c1655L8wA01 = C1655L8w.A01(94);
            Object[] objArr = 1OA.A00;
            2Vu r13 = Fv5.A0I(r24, c1655L8wA01, objArr);
            r24.A09(944323744, 0);
            2Vu r11 = ANR.A0U(r24, C1655L8w.A01(96), objArr);
            r24.A09(944323745, 0);
            2np r9 = C1655L8w.A00(r24, 93);
            r24.A09(944323746, 0);
            2Vu r6 = ANR.A0U(r24, C1655L8w.A01(95), objArr);
            r24.A09(944323747, 0);
            2Vu r3 = ANR.A0U(r24, C1655L8w.A01(97), objArr);
            r24.A09(944323748, 0);
            2Vw.A00(r24, new NMU(18, r9, r3, r11, r6, r13, this), new Object[]{this.A05});
            r24.A07();
            r24.A09(944323749, 0);
            2Vw.A00(r24, NMD.A00(this, 53), new Object[]{r3.getValue()});
            String str = (String) Fv4.A0i(r24, r6);
            int iA04 = Fv7.A04(r13);
            int iA05 = Fv7.A04(r11);
            CharSequence charSequence = str;
            if (this.A07) {
                int length = str.length();
                if (length == 0 || iA04 <= 0) {
                    charSequence = "";
                } else {
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str);
                    int i = 0;
                    while (characterInstance.next() != -1) {
                        i++;
                    }
                    int iA06 = iA04 >= i ? length : A03(str, iA04);
                    if (iA06 >= length || (iA0O = QJX.A0O(str, ' ', iA06 + 1)) < 0) {
                        iA0O = length;
                    }
                    if (Fv7.A04(r3) != iA0O) {
                        Fv3.A1R(r3, iA0O);
                    }
                    SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(str.substring(0, iA0O));
                    for (int iMin = Math.min(iA04, 5); -1 < iMin; iMin--) {
                        int i2 = iA04 - iMin;
                        if (i2 >= iA05) {
                            if (i2 >= i || (iA03 = A03(str, i2)) >= length) {
                                break;
                            }
                            int iA07 = A03(str, i2 + 1);
                            float f = iMin / 5.0f;
                            if (f > 1.0f) {
                                f = 1.0f;
                            }
                            int i3 = this.A00;
                            AbstractC1601L6u.A1G(spannableStringBuilderA0A, Color.argb((int) (f * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3)), iA03, iA07, 33);
                        }
                    }
                    if (spannableStringBuilderA0A.length() > iA06) {
                        spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(0), iA06, spannableStringBuilderA0A.length(), 33);
                    }
                    charSequence = spannableStringBuilderA0A;
                }
            }
            1Rt r7 = this.A02;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(8hY.A0I(r24, 2Jv.A02(1Rt.A02), this.A03, 2QN.A02, 1S9.A06(2J6.A0b(A08)), (1S9) null, charSequence, this.A00, 0, 0, -2176016, 2J6.A0b(2RK.A07.textSizeSp), false));
            return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
