package X;

import android.graphics.drawable.Drawable;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1818LGk extends LH3 {
    public MD5 A00;
    public ME3 A01;
    public 5nA A02;
    public Integer A03;
    public boolean A04;
    public 3DF A05;
    public CharSequence A06;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        C4701MaC c4701MaC;
        csz.A0n(c4439MPo);
        4MF r1 = c4439MPo.A04;
        float fA08 = r1.A08(this.A00.cornerRadius);
        1PS r3 = super.A02;
        float fA09 = r1.A09(this.A00.cornerRadius, r3);
        3DF r4 = this.A05;
        if (r4 == null) {
            return null;
        }
        ME3 me3 = this.A01;
        if (!this.A04) {
            9A6 r2 = 9A6.A00();
            r2.setColor(c4439MPo.A00(me3.background));
            r2.setCornerRadius(fA09);
            r4.A1D(r2);
        }
        r4.A1E((Drawable) null);
        r4.A1w(true);
        C1717LBj c1717LBj = new C1717LBj();
        c1717LBj.A00 = (int) fA09;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r4.A1G(c1717LBj);
        r4.A1H((1Oi) null);
        if (this.A03 == 0Rv.A01) {
            r4.A0H();
        }
        if (this.A02 == null) {
            r4.A1m(this.A06);
            r4.A1o("android.view.View");
            if (this.A01.elevated) {
                AbstractC5181MiQ.A02(5eT.A07, r4, r3, fA08);
            }
            return r4;
        }
        C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r3);
        c1839LHrA00.A04 = r4;
        c1839LHrA00.A06 = this.A02;
        c1839LHrA00.A0A = this.A06;
        if (this.A01.elevated) {
            c4701MaC = new C4701MaC(0Rv.A0C);
            c4701MaC.A02 = fA08;
            c4701MaC.A06 = 5eT.A07;
        } else {
            c4701MaC = new C4701MaC(0Rv.A00);
        }
        ((AbstractC1820LGm) c1839LHrA00).A02 = c4701MaC.A00();
        c1839LHrA00.A0D = "android.widget.Button";
        return c1839LHrA00.A0W();
    }

    public C1818LGk A0V(3DF r3) {
        2Rl r0;
        this.A05 = r3;
        boolean z = false;
        1OB r1 = r3.A00.A00;
        if (r1 != null && (r0 = r1.A03) != null && r0.A02 != null) {
            z = true;
        }
        this.A04 = z;
        return this;
    }

    @Override // X.LH3
    /* JADX INFO: renamed from: A0W, reason: merged with bridge method [inline-methods] */
    public C1818LGk A0P(CharSequence charSequence) {
        this.A06 = charSequence;
        super.A0P(charSequence);
        return this;
    }
}
