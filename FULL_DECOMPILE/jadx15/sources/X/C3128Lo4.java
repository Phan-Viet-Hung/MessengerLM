package X;

import android.text.SpannedString;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lo4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3128Lo4 extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public SpannedString A05;
    public fum A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        r25.A09(-609534364, 0);
        try {
            2np r14 = C1655L8w.A00(r25, 23);
            r25.A09(-609534363, 0);
            2np r15 = Fv3.A0Q(r25, C6562NMk.A04(this, 53));
            r25.A09(-609534362, 0);
            C6562NMk c6562NMkA04 = C6562NMk.A04(this, 50);
            Object[] objArr = 1OA.A00;
            2Vu r6 = Fv5.A0I(r25, c6562NMkA04, objArr);
            r25.A09(-609534361, 0);
            2np r18 = C1655L8w.A00(r25, 28);
            r25.A09(-609534360, 0);
            2np r19 = C1655L8w.A00(r25, 25);
            r25.A09(-609534359, 0);
            2Vu r5 = Fv5.A0I(r25, C6562NMk.A04(this, 52), objArr);
            r25.A09(-609534358, 0);
            2Vu r11 = Fv5.A0I(r25, C1655L8w.A01(27), objArr);
            boolean z = this.A08;
            SpannedString spannedString = this.A05;
            Object objA0w = spannedString;
            if (!z) {
                objA0w = 18k.A0w(spannedString);
            }
            r25.A09(-609534357, 0);
            CharSequence charSequence = (CharSequence) 2Gp.A00(r25, new NMJ(5, r5, this, r6), new Object[]{objA0w, r6.getValue(), r5.getValue()});
            r25.A07();
            csz.A0p(charSequence);
            r25.A09(-609534356, 0);
            2np r16 = C1655L8w.A00(r25, 26);
            r25.A09(-609534355, 0);
            2np r10 = C1655L8w.A00(r25, 24);
            r25.A09(-1715696021, 0);
            2Vw.A00(r25, L7M.A00(r6, this, r5, r10, 59), new Object[]{Boolean.valueOf(this.A07)});
            r25.A07();
            r25.A09(-1715696020, 0);
            Integer numValueOf = Integer.valueOf(this.A02);
            Integer numValueOf2 = Integer.valueOf(this.A00);
            List listA13 = Fv7.A13(r25, C6562NMk.A04(this, 51), new Object[]{numValueOf, false, numValueOf2});
            1Rt r7 = Fv8.A0X(1Rt.A02, 8fz.A03, new C5930Mxr(r14, r15, r16, r10, r18, r19, r5, r6, this, charSequence), new Object[]{001.A0V()}, (Function0) null);
            int iA04 = Fv7.A04(r6);
            csz.A0q(spannedString, 0);
            if (iA04 >= spannedString.length() - 1 && Fv7.A04(r11) != charSequence.length()) {
                C6612NOj.A05(r11, charSequence, 154);
            }
            r25.A09(-1715696019, 0);
            2Gp.A00(r25, new NMJ(6, charSequence, this, listA13), new Object[]{charSequence, numValueOf2});
            return (1Jx) this.A06.invoke(charSequence, r7);
        } finally {
            r25.A07();
        }
    }
}
