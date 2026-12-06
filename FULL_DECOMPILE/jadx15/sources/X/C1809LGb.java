package X;

import java.util.BitSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LGb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1809LGb extends LH3 {
    public float A00;
    public gZ7 A01;
    public EnumC4143MDm A02;
    public Long A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        1PS r2 = super.A02;
        4MF r7 = 4MF.A01(r2);
        float fA03 = r7.A03(5vf.A0y);
        float fA04 = r7.A03(this.A01.sizeToken);
        String strA0N = r2.A0N(2132023780, new Object[]{Integer.valueOf((int) (this.A00 * 100.0f))});
        C2569Les c2569LesA04 = C3752LyB.A04(r2);
        c2569LesA04.A00.A04 = c4439MPo.A00(this.A02.outline);
        c2569LesA04.A02.set(2);
        c2569LesA04.A00.A05 = c4439MPo.A00(this.A02.progress);
        c2569LesA04.A02.set(4);
        1PW r5 = super.A03;
        c2569LesA04.A00.A06 = r5.A03(fA04);
        c2569LesA04.A02.set(5);
        int iA03 = r5.A03(fA03);
        C3752LyB c3752LyB = c2569LesA04.A00;
        c3752LyB.A07 = iA03;
        BitSet bitSet = c2569LesA04.A02;
        bitSet.set(6);
        c3752LyB.A0A = this.A05;
        bitSet.set(1);
        c3752LyB.A00 = this.A00;
        bitSet.set(3);
        c2569LesA04.A00.A03 = r7.A07(5aM.A02);
        c2569LesA04.A02.set(0);
        c2569LesA04.A0S(fA04);
        Long l = this.A03;
        C3752LyB c3752LyB2 = c2569LesA04.A00;
        c3752LyB2.A08 = l;
        c3752LyB2.A09 = this.A04;
        c2569LesA04.A1y(this.A06);
        c2569LesA04.A1o("android.widget.ProgressBar");
        c2569LesA04.A1m(strA0N);
        c2569LesA04.A0f(fA04);
        return c2569LesA04;
    }
}
