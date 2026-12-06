package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1814LGg extends LH3 {
    public MXR A00;
    public MD1 A01;
    public LI4 A02;
    public LI5 A03;
    public LI6 A04;
    public Boolean A05;
    public Integer A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) throws 0Up {
        1js r3;
        InterfaceC6740NTi interfaceC6740NTi;
        InterfaceC6740NTi interfaceC6740NTi2;
        csz.A0q(c4439MPo, 0);
        C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
        c4697Ma5A02.A02 = this.A01.hierarchyLevel;
        int iIntValue = this.A06.intValue();
        if (iIntValue == 0) {
            r3 = 1js.A2N;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            r3 = 1js.A0M;
        }
        c4697Ma5A02.A01 = new C5224Mk3(r3);
        C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
        Boolean bool = this.A05;
        boolean z = this.A08;
        EnumC4090MBk enumC4090MBk = c4439MPoA00.A02;
        if (enumC4090MBk == null) {
            enumC4090MBk = EnumC4090MBk.LEVEL_3;
        }
        LHT lht = (bool == null ? z || enumC4090MBk != EnumC4090MBk.LEVEL_2 : !bool.booleanValue()) ? null : new LHT(null, EnumC4112MCh.A02, 0Rv.A00, 1, true);
        1PS r4 = super.A02;
        float fA00 = AbstractC4861Mcs.A00(69D.A1O, r4);
        float fA01 = AbstractC4861Mcs.A00(this.A09 ? 69D.A1N : 69D.A1M, r4);
        LI5 li5 = this.A03;
        LI4 li4 = this.A02;
        LI6 li6 = this.A04;
        EnumC4090MBk enumC4090MBk2 = c4439MPoA00.A02;
        if (enumC4090MBk2 == null) {
            enumC4090MBk2 = EnumC4090MBk.LEVEL_3;
        }
        MZs mZs = new MZs();
        mZs.A00 = null;
        2JS r9 = 2JS.A07;
        mZs.A02 = r9;
        LI8 li8 = new LI8(li5);
        csz.A0n(r4);
        C1829LGv c1829LGv = new C1829LGv(r4);
        c1829LGv.A00 = enumC4090MBk2;
        c1829LGv.A0X(li8);
        c1829LGv.A02 = mZs;
        c1829LGv.A0B = true;
        c1829LGv.A0D = false;
        c1829LGv.A0W(new LI7(li4));
        c1829LGv.A0Y(new LI9(li6));
        MXR mxr = this.A00;
        if (mxr == null || (interfaceC6740NTi2 = mxr.A01) == null) {
            AbstractC5347Mmr.A0U(c1829LGv, ((LH3) c1829LGv).A03, 2J8.A05, AbstractC4861Mcs.A00(69D.A0f, r4));
            AbstractC5347Mmr.A0U(c1829LGv, ((LH3) c1829LGv).A03, 2J8.A09, fA00);
            AbstractC5347Mmr.A0U(c1829LGv, ((LH3) c1829LGv).A03, 2J8.A03, fA01);
            interfaceC6740NTi = c1829LGv;
        } else {
            interfaceC6740NTi2.Aqo(0.0f);
            LI6 li7 = this.A04;
            EnumC4059MAe enumC4059MAe = li7.A00;
            EnumC4059MAe enumC4059MAe2 = EnumC4059MAe.TOP;
            if (enumC4059MAe == enumC4059MAe2) {
                LI6 li9 = new LI6();
                li9.A00 = enumC4059MAe2;
                li9.A02 = li7.A02;
                li9.A01 = li7.A01;
                li9.A03 = li7.A03;
                ((MYP) li9).A00 = Math.min(((MYP) li7).A00, 1);
                c1829LGv.A0Y(new LI9(li9));
            }
            c1829LGv.A0L(2J8.A04, AbstractC4861Mcs.A00(69D.A1L, r4));
            int iIntValue2 = this.A07.intValue();
            if (iIntValue2 == 1) {
                LH3.A08(c1829LGv).A0X(66.666664f);
            } else {
                if (iIntValue2 != 0) {
                    throw 18k.A1A();
                }
                interfaceC6740NTi2.EH4(mxr.A00);
            }
            LGY lgy = new LGY(r4);
            lgy.A02 = AbstractC4916Mdl.A01(r4, "FDSBaselineAlignedRow");
            lgy.A03 = 001.A0z();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lgy.A01 = c1829LGv;
            interfaceC6740NTi = lgy;
            lgy.A00 = (int) fA00;
            2J8 r8 = 2J8.A05;
            float fA02 = AbstractC4861Mcs.A00(69D.A0f, r4);
            1PW r1 = ((LH3) lgy).A03;
            AbstractC5347Mmr.A0U(lgy, r1, r8, fA02);
            AbstractC5347Mmr.A0U(lgy, r1, 2J8.A03, fA01);
            2JR r2 = 2JR.A08;
            5T1 r0 = lgy.A02;
            ((2Ik) r0).A04 = r2;
            ((2Ik) r0).A03 = r9;
            lgy.A03.add(interfaceC6740NTi2);
        }
        3DF r5 = interfaceC6740NTi.ASx(c4439MPoA00);
        if (r5 == null) {
            return null;
        }
        r5.A1I((5nA) null);
        if (lht != null) {
            3DF r6 = 2pQ.A01(r4, "FDSHeader");
            r6.A27(lht);
            r6.A26(r5);
            r5 = r6;
        }
        r5.A0v(c4439MPoA00.A01(c4439MPoA00.A01));
        if (4nZ.A00(r4.A0B)) {
            r5.A1y(true);
        }
        return r5;
    }
}
