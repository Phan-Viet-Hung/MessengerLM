package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.LGn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1821LGn extends LH3 {
    public gZ6 A00;
    public EnumC4155MDz A01;
    public boolean A02;

    public C1821LGn(1PS r2) {
        super(r2);
        this.A01 = EnumC4155MDz.A03;
        this.A00 = gZ6.A03;
        this.A02 = true;
    }

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        1PS r1 = super.A02;
        4MF r8 = 4MF.A01(r1);
        float fA03 = r8.A03(5vf.A0y);
        float fA04 = r8.A03(this.A00.token);
        try {
            18l.A1N(AbstractC4567MUs.A00);
        } catch (Throwable unused) {
        }
        C2499LdA c2499LdAA0B = r8.A0B(5eT.A06);
        if (!this.A01.contentProtection) {
            c2499LdAA0B = null;
        }
        String strA0M = r1.A0M(2132023781);
        C2569Les c2569LesA04 = C3752LyB.A04(r1);
        c2569LesA04.A00.A04 = c4439MPo.A00(this.A01.outline);
        c2569LesA04.A02.set(2);
        c2569LesA04.A00.A05 = c4439MPo.A00(this.A01.progress);
        c2569LesA04.A02.set(4);
        c2569LesA04.A00.A01 = c2499LdAA0B != null ? c4439MPo.A00((1js) c2499LdAA0B.A01) : 0;
        c2569LesA04.A00.A02 = c2499LdAA0B != null ? this.A03.A03(c2499LdAA0B.A00) : 0;
        1PW r7 = this.A03;
        c2569LesA04.A00.A06 = r7.A03(fA04);
        c2569LesA04.A02.set(5);
        int iA03 = r7.A03(fA03);
        C3752LyB c3752LyB = c2569LesA04.A00;
        c3752LyB.A07 = iA03;
        BitSet bitSet = c2569LesA04.A02;
        bitSet.set(6);
        c3752LyB.A0A = false;
        bitSet.set(1);
        c3752LyB.A00 = 0.0f;
        bitSet.set(3);
        c2569LesA04.A00.A03 = r8.A07(5aM.A02);
        c2569LesA04.A02.set(0);
        c2569LesA04.A0S(fA04);
        c2569LesA04.A00.A08 = null;
        c2569LesA04.A1y(this.A02);
        c2569LesA04.A1m(strA0M);
        c2569LesA04.A0f(fA04);
        return c2569LesA04;
    }
}
