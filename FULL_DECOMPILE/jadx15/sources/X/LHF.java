package X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButtonGroup;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHF extends AbstractC3495Ltz {
    public int A00;
    public CallerContext A01;
    public C5172MiB A02;
    public MQS A03;
    public 5nA A04;
    public 5nA A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[PHI: r6
      0x00c0: PHI (r6v1 boolean) = (r6v0 boolean), (r6v2 boolean) binds: [B:23:0x0047, B:28:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103 A[PHI: r8
      0x0103: PHI (r8v2 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v0 java.lang.Integer), (r8v0 java.lang.Integer), (r8v3 java.lang.Integer) binds: [B:52:0x010a, B:49:0x0101, B:15:0x0038, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r22, MM5 mm5) throws 0S4, 0Up {
        Integer num;
        boolean z;
        boolean z2;
        MQS mqs;
        String strA07;
        MEC mec;
        FDSButtonGroup fDSButtonGroupA0D;
        csz.A0q(r22, 0);
        C5172MiB c5172MiB = this.A02;
        Integer num2 = c5172MiB.A01;
        if (!AbstractC4863Mcu.A01(this.A06)) {
            return Fv8.A0a(1Rt.A02, false);
        }
        boolean z3 = this.A08;
        boolean z4 = false;
        if (z3 || num2 == (num = 0Rv.A01) || c5172MiB.A03()) {
            LHp lHp = (LHp) this.A03;
            Integer num3 = lHp.A08;
            num = 0Rv.A01;
            if (num3 != num ? lHp.A0G || lHp.A07 == 0Rv.A0C ? c5172MiB.A00() == 0 : !c5172MiB.A03() : c5172MiB.A00() <= 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        if (this.A07) {
            z2 = z ? false : true;
        }
        1PS r0 = r22.A0D;
        Context context = r0.A0B;
        if (z3) {
            z4 = c5172MiB.A03() ? false : true;
            if (this.A09) {
                MQS mqs2 = this.A03;
                String strA08 = mqs2.A07(context, this.A00);
                Integer num4 = 0Rv.A00;
                C4691MZy c4691MZy = new C4691MZy(num4, strA08, C6610NOh.A03(this, 105), z2, false);
                C4691MZy c4691MZy2 = new C4691MZy(0Rv.A0Y, mqs2.A06(context), C6610NOh.A03(this, 106), this.A07, false);
                C2497Ld8 c2497Ld8 = new C2497Ld8();
                c2497Ld8.A00 = c4691MZy;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C2497Ld8 c2497Ld9 = new C2497Ld8();
                c2497Ld9.A00 = c4691MZy2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                fDSButtonGroupA0D = new FDSButtonGroup(c2497Ld8, c2497Ld9, null, num, num4, num);
            } else {
                LGI lgiA0B = AbstractC5347Mmr.A0B(r0);
                mqs = this.A03;
                if (z4) {
                    strA07 = mqs.A06(context);
                } else {
                    strA07 = mqs.A07(context, this.A00);
                }
                lgiA0B.A0a(strA07);
                lgiA0B.A04 = MDy.A02;
                if (z4) {
                    mec = MEC.A06;
                } else {
                    mec = MEC.A02;
                }
                lgiA0B.A05 = mec;
                lgiA0B.A07 = this.A04;
                lgiA0B.A0B = z2;
                fDSButtonGroupA0D = lgiA0B.A0D(this.A01);
                if (fDSButtonGroupA0D == null) {
                    return null;
                }
            }
        } else {
            LGI lgiA0B2 = AbstractC5347Mmr.A0B(r0);
            mqs = this.A03;
            if (z4) {
                strA07 = mqs.A06(context);
            } else {
                strA07 = mqs.A07(context, this.A00);
            }
            lgiA0B2.A0a(strA07);
            lgiA0B2.A04 = MDy.A02;
            if (z4) {
                mec = MEC.A06;
            } else {
                mec = MEC.A02;
            }
            lgiA0B2.A05 = mec;
            lgiA0B2.A07 = this.A04;
            lgiA0B2.A0B = z2;
            fDSButtonGroupA0D = lgiA0B2.A0D(this.A01);
            if (fDSButtonGroupA0D == null) {
                return null;
            }
        }
        LGT lgt = new LGT(r0);
        lgt.A02 = 0Rv.A00;
        lgt.A01 = fDSButtonGroupA0D;
        LI6 li6 = new LI6();
        li6.A02 = null;
        li6.A00 = EnumC4059MAe.TOP;
        lgt.A00 = new LI9(li6);
        return lgt.A0D(this.A01);
    }
}
