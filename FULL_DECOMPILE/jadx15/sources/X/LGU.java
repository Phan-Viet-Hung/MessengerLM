package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGU extends LH3 {
    public int A00;
    public EnumC4090MBk A01;
    public ANb A02;
    public LGZ A03;

    /* JADX WARN: Code duplicated, block: B:21:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x0105  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        1Jx r7;
        1Jx r8;
        1Jx r1;
        1Jx r9;
        csz.A0q(c4439MPo, 0);
        C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
        EnumC4090MBk enumC4090MBk = this.A01;
        c4697Ma5A02.A02 = enumC4090MBk;
        C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
        ANb aNb = this.A02;
        if (aNb == null) {
            throw 001.A0P();
        }
        1PS r2 = super.A02;
        5T1 r0 = AbstractC4916Mdl.A00(r2);
        r0.A0p(4MF.A02(r2).A04(69D.A0f));
        r0.A0M();
        r0.A0Y(4MF.A01(r2).A03(5vf.A0N));
        r0.A0v(c4439MPoA00.A01(c4439MPoA00.A01));
        if (this.A03 == null) {
            r8 = null;
        } else {
            20X r10 = 1Rt.A02;
            Float fValueOf = Float.valueOf(0.0f);
            1Rt r11 = 2H1.A0y(2QL.A0Q(r10, (1S9) null, fValueOf, fValueOf, (Float) null), (1S9) null, (1S9) null, AbstractC1603L6w.A0W(4MF.A01(r2), 69D.A0R), (1S9) null, (1S9) null, AbstractC1603L6w.A0W(4MF.A01(r2), 69D.A0P), (1S9) null, (1S9) null, (1S9) null);
            1Rz r12 = Fv3.A0a();
            LGZ lgz = this.A03;
            if (lgz != null) {
                lgz.A01 = aNb;
                3DF r13 = lgz.ASx(c4439MPoA00);
                if (r13 != null) {
                    r7 = r13.A22();
                } else {
                    r7 = null;
                }
            } else {
                r7 = null;
            }
            r8 = new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r7, r12), false);
        }
        r0.A27(r8);
        if (this.A00 == 0) {
            r9 = null;
        } else {
            2JR r15 = 2JR.A03;
            1Rt r14 = 2H1.A0a(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), AbstractC1603L6w.A0W(4MF.A01(r2), 69D.A0P), AbstractC1603L6w.A0W(4MF.A01(r2), 69D.A0R));
            1Rz r16 = Fv3.A0a();
            int i = this.A00;
            if (i != 0) {
                C1808LGa c1808LGa = new C1808LGa(r2);
                c1808LGa.A03 = MAN.DEFAULT;
                c1808LGa.A02 = aNb;
                if (enumC4090MBk == null) {
                    ((AbstractC5347Mmr) c1808LGa).A00 = true;
                    enumC4090MBk = null;
                }
                c1808LGa.A01 = enumC4090MBk;
                c1808LGa.A00 = i;
                3DF r3 = c1808LGa.ASx(c4439MPoA00);
                if (r3 != null) {
                    r1 = r3.A22();
                } else {
                    r1 = null;
                }
            } else {
                r1 = null;
            }
            r9 = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r15, (5tT) null, (String) null, Fv3.A10(r1, r16), false);
        }
        r0.A27(r9);
        return r0;
    }
}
