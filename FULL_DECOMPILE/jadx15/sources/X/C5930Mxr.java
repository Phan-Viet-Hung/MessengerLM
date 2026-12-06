package X;

import android.os.Handler;
import android.text.SpannedString;
import android.view.View;
import com.facebook.rendercore.text.RCTextView;

/* JADX INFO: renamed from: X.Mxr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5930Mxr implements 52v {
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2np A01;
    public final /* synthetic */ 2np A02;
    public final /* synthetic */ 2np A03;
    public final /* synthetic */ 2np A04;
    public final /* synthetic */ 2np A05;
    public final /* synthetic */ 2Vu A06;
    public final /* synthetic */ 2Vu A07;
    public final /* synthetic */ C3128Lo4 A08;
    public final /* synthetic */ CharSequence A09;

    public C5930Mxr(2np r1, 2np r2, 2np r3, 2np r4, 2np r5, 2np r6, 2Vu r7, 2Vu r8, C3128Lo4 c3128Lo4, CharSequence charSequence) {
        this.A07 = r7;
        this.A08 = c3128Lo4;
        this.A09 = charSequence;
        this.A06 = r8;
        this.A00 = r1;
        this.A04 = r2;
        this.A03 = r3;
        this.A01 = r4;
        this.A05 = r5;
        this.A02 = r6;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0137  */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    public /* synthetic */ 2bA ARi(1RF r11, Object obj, Object obj2) {
        int iA04;
        SpannedString spannedString;
        2np r1;
        int i;
        csz.A0o(r11);
        ?? A1S = 18m.A1S(r11, obj);
        if (4HX.A1X(this.A07)) {
            C3128Lo4 c3128Lo4 = this.A08;
            if (c3128Lo4.A07) {
                int length = this.A09.length();
                SpannedString spannedString2 = c3128Lo4.A05;
                if (length != spannedString2.length()) {
                    2Vu r4 = this.A06;
                    int iA05 = Fv7.A04(r4);
                    int i2 = 0;
                    if (spannedString2.length() != 0 && iA05 <= spannedString2.length()) {
                        int length2 = spannedString2.length();
                        while (iA05 < length2) {
                            if (spannedString2.charAt(iA05) == ' ') {
                                i2++;
                            }
                            iA05++;
                        }
                        i2++;
                    }
                    int i3 = c3128Lo4.A01;
                    if (i2 > i3) {
                        int i4 = i2 - i3;
                        int iA06 = Fv7.A04(r4);
                        int i5 = 0;
                        while (iA06 < spannedString2.length() && i5 < i4) {
                            if (1Ss.A00(spannedString2.charAt(iA06))) {
                                i5++;
                            }
                            iA06++;
                        }
                        int length3 = spannedString2.length();
                        if (iA06 <= length3) {
                            length3 = iA06;
                        }
                        r4.A05(new L88(length3, 25));
                    }
                    2np r3 = this.A00;
                    CharSequence charSequence = (CharSequence) Fv3.A0u(r3);
                    boolean z = spannedString2.length() == (charSequence != null ? charSequence.length() : 0);
                    if (c3128Lo4.A09 && !z) {
                        int iA07 = Fv7.A04(r4);
                        int i6 = 0;
                        if (spannedString2.length() == 0 || iA07 > spannedString2.length()) {
                            i = 1;
                        } else {
                            int length4 = spannedString2.length();
                            while (iA07 < length4) {
                                if (spannedString2.charAt(iA07) == ' ') {
                                    i6++;
                                }
                                iA07++;
                            }
                            i = i6 + 1;
                            if (i < A1S) {
                                i = 1;
                            }
                        }
                        long j = c3128Lo4.A03 / ((long) i);
                        if (j < 0) {
                            j = 0;
                        }
                        this.A04.A03(Long.valueOf(j));
                        r3.A03(spannedString2);
                    }
                    2np r2 = this.A03;
                    if (!Fv7.A1a(r2)) {
                        r2.A01();
                        ((Handler) Fv3.A0u(this.A01)).postDelayed(new RunnableC6335NBk(r2, r4, c3128Lo4, obj), 001.A04(Fv3.A0u(this.A04)));
                    }
                    2np r5 = this.A05;
                    if (!Fv7.A1a(r5)) {
                        r5.A01();
                    }
                    if (obj instanceof RCTextView) {
                        ((View) obj).requestLayout();
                    }
                } else {
                    iA04 = Fv7.A04(this.A06);
                    C3128Lo4 c3128Lo5 = this.A08;
                    spannedString = c3128Lo5.A05;
                    csz.A0n(spannedString);
                    if (iA04 >= spannedString.length() - 1 && !c3128Lo5.A07) {
                        r1 = this.A02;
                        if (!Fv7.A1a(r1)) {
                            r1.A01();
                        }
                    }
                }
            } else {
                iA04 = Fv7.A04(this.A06);
                C3128Lo4 c3128Lo6 = this.A08;
                spannedString = c3128Lo6.A05;
                csz.A0n(spannedString);
                if (iA04 >= spannedString.length() - 1) {
                    r1 = this.A02;
                    if (!Fv7.A1a(r1)) {
                        r1.A01();
                    }
                }
            }
        } else {
            iA04 = Fv7.A04(this.A06);
            C3128Lo4 c3128Lo7 = this.A08;
            spannedString = c3128Lo7.A05;
            csz.A0n(spannedString);
            if (iA04 >= spannedString.length() - 1) {
                r1 = this.A02;
                if (!Fv7.A1a(r1)) {
                    r1.A01();
                }
            }
        }
        return AbstractC1600L6t.A0a(C1655L8w.A01(29));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
