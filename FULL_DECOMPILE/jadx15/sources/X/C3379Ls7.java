package X;

import android.os.Handler;
import android.text.SpannedString;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ls7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3379Ls7 extends 1NX {
    public final int A00;
    public final long A01;
    public final Handler A02;
    public final SpannedString A03;
    public final InterfaceC6707NSb A04;
    public final Function1 A05;

    @NeverInline
    public /* synthetic */ C3379Ls7(SpannedString spannedString, InterfaceC6707NSb interfaceC6707NSb, Function1 function1, int i, int i2, long j) {
        j = (i2 & 8) != 0 ? 1000L : j;
        Handler handlerA07 = 001.A07();
        csz.A0n(interfaceC6707NSb);
        csz.A0o(spannedString);
        this.A04 = interfaceC6707NSb;
        this.A03 = spannedString;
        this.A00 = i;
        this.A01 = j;
        this.A02 = handlerA07;
        this.A05 = function1;
    }

    public 1Jx render(2Gk r21) {
        List listA1O;
        csz.A0q(r21, 0);
        r21.A09(-402567232, 0);
        try {
            C1655L8w c1655L8wA01 = C1655L8w.A01(19);
            Object[] objArr = 1OA.A00;
            2Vu r8 = Fv5.A0I(r21, c1655L8wA01, objArr);
            r21.A09(-402567231, 0);
            2Vu r7 = 2Vk.A01(r21, C1655L8w.A01(21), objArr);
            r21.A07();
            r21.A09(-402567230, 0);
            2Vu r15 = ANR.A0U(r21, C6562NMk.A04(this, 49), objArr);
            r21.A09(-402567229, 0);
            2Vu r6 = ANR.A0U(r21, C1655L8w.A01(18), objArr);
            csz.A0n(this.A04);
            r21.A09(-402567228, 0);
            2Gp.A00(r21, new NMF(this), new Object[]{Integer.valueOf(this.A00), false, 20});
            r21.A07();
            r21.A09(-402567227, 0);
            2np r16 = C1655L8w.A00(r21, 22);
            r21.A09(-402567226, 0);
            2Vw.A00(r21, new FwV(10, r15, r16, this, r7, r6), new Object[]{r15.getValue(), r6.getValue()});
            r21.A07();
            r21.A09(-402567225, 0);
            2Vu r13 = Fv5.A0I(r21, C1655L8w.A01(20), objArr);
            SpannedString spannedString = this.A03;
            if (!3C9.A0J(spannedString, (CharSequence) r8.getValue())) {
                int length = spannedString.length();
                CharSequence charSequence = (CharSequence) r8.getValue();
                if (length < (charSequence != null ? charSequence.length() : 0)) {
                    listA1O = Collections.singletonList(Integer.valueOf(spannedString.length()));
                } else {
                    int iA04 = Fv7.A04(r15);
                    if (spannedString.length() == 0) {
                        listA1O = QJa.A00;
                    } else {
                        if (iA04 > spannedString.length()) {
                            iA04 = -1;
                        }
                        ArrayList arrayListA0z = 001.A0z();
                        int i = 0;
                        int i2 = 0;
                        while (i < spannedString.length()) {
                            char cCharAt = spannedString.charAt(i);
                            int i3 = i2 + 1;
                            if (i2 > iA04 && cCharAt == ' ') {
                                001.A1M(arrayListA0z, i2);
                            }
                            i++;
                            i2 = i3;
                        }
                        001.A1M(arrayListA0z, spannedString.length());
                        listA1O = QJb.A1O(arrayListA0z);
                    }
                    if (!listA1O.isEmpty()) {
                        long j = this.A01;
                        int size = listA1O.size();
                        r6.A02(Long.valueOf(size == 0 ? 16L : Math.max(16L, j / ((long) size))));
                        r15.A02(listA1O.get(0));
                    }
                }
                r7.A02(listA1O);
                r8.A02(spannedString);
            }
            if (Fv7.A04(r15) >= spannedString.length()) {
                Fv3.A1R(r15, spannedString.length());
            }
            Fv4.A1H(r13, ANS.A1S(Fv7.A04(r15), 4HX.A05((Number) QJb.A10((List) r7.getValue()))));
            if (Fv7.A04(r15) <= spannedString.length()) {
                CharSequence charSequenceSubSequence = spannedString.subSequence(0, Fv7.A04(r15));
                csz.A0t(charSequenceSubSequence, "null cannot be cast to non-null type android.text.SpannedString");
                spannedString = (SpannedString) charSequenceSubSequence;
            }
            2Ib r3 = 2IW.A00(r21.A0D);
            Function1 function1 = this.A05;
            if (Fv7.A04(r15) < 4HX.A05((Number) QJb.A10((List) r7.getValue()))) {
                spannedString.length();
            }
            r3.A24((1Jx) function1.invoke(spannedString));
            return r3.A23();
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
