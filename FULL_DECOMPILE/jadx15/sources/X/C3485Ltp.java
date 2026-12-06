package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3485Ltp extends 1NX {
    public final 1Rt A00;
    public final CharSequence A01;
    public final Integer A02;
    public final Integer A03;
    public final Function0 A04;
    public final boolean A05;
    public final 1Rt A06;
    public final 7HS A07;
    public final MGY A08;
    public final MGY A09;
    public final MGY A0A;
    public final MGT A0B;
    public final MGV A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final boolean A0G;

    public C3485Ltp(1Rt r2, 1Rt r3, 7HS r4, MGY mgy, MGY mgy2, MGY mgy3, MGT mgt, MGV mgv, CharSequence charSequence, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Function0 function0, boolean z, boolean z2) {
        csz.A0n(charSequence);
        this.A01 = charSequence;
        this.A02 = num;
        this.A03 = num2;
        this.A0D = num3;
        this.A09 = mgy;
        this.A0A = mgy2;
        this.A0C = mgv;
        this.A08 = mgy3;
        this.A05 = z;
        this.A07 = r4;
        this.A0F = num4;
        this.A0E = num5;
        this.A04 = function0;
        this.A0B = mgt;
        this.A00 = r2;
        this.A0G = z2;
        this.A06 = r3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    public 1Jx render(2Gk r21) throws 0Up {
        EnumC4079MAz enumC4079MAz;
        MBU mbu;
        EnumC4078MAy enumC4078MAy;
        csz.A0q(r21, 0);
        85X.A00();
        boolean z = 18k.A1Y(1B2.A09(), 36319196938189397L);
        Integer num = this.A0D;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            enumC4079MAz = EnumC4079MAz.FLEXIBLE;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            enumC4079MAz = EnumC4079MAz.CONSTRAINED;
        }
        if (!this.A0G && z) {
            Context context = r21.A0D.A0B;
            csz.A0n(context);
            boolean zA00 = 1bu.A00();
            2CW r4 = new 2CW(NS1.class);
            C5582MsE c5582MsE = new C5582MsE();
            c5582MsE.A00 = zA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            02y[] r5 = 02y.A01(r4, c5582MsE);
            CharSequence charSequence = this.A01;
            int iIntValue2 = this.A03.intValue();
            if (iIntValue2 == 0) {
                mbu = MBU.Primary;
            } else if (iIntValue2 == 1) {
                mbu = MBU.Secondary;
            } else if (iIntValue2 == 2) {
                mbu = MBU.Text;
            } else if (iIntValue2 != 3) {
                if (iIntValue2 != 4) {
                    throw 18k.A1A();
                }
                mbu = MBU.Primary;
            } else {
                mbu = MBU.Secondary;
            }
            Function0 function0 = this.A04;
            boolean z2 = this.A05;
            int iIntValue3 = this.A02.intValue();
            if (iIntValue3 == 0) {
                enumC4078MAy = EnumC4078MAy.Medium;
            } else {
                if (iIntValue3 != 1) {
                    throw 18k.A1A();
                }
                enumC4078MAy = EnumC4078MAy.Large;
            }
            return Fv3.A0Y(AbstractC4514MSr.A00(context, new C3211LpP(this.A00, enumC4078MAy, mbu, enumC4079MAz, charSequence, function0, z2), zA00), (02y[]) null, r5);
        }
        CharSequence charSequence2 = this.A01;
        Integer num2 = this.A02;
        Integer num3 = this.A03;
        MGY mgy = this.A09;
        MGY mgy2 = this.A0A;
        MGV mgv = this.A0C;
        MGY mgy3 = this.A08;
        MGT mgt = this.A0B;
        7HS r6 = this.A07;
        Integer num4 = this.A0F;
        Integer num5 = this.A0E;
        csz.A0q(num2, 0);
        csz.A0q(num3, 1);
        C6039Mzn c6039Mzn = new C6039Mzn();
        c6039Mzn.A06 = num2;
        c6039Mzn.A07 = num3;
        c6039Mzn.A08 = num;
        c6039Mzn.A02 = mgy;
        c6039Mzn.A03 = mgy2;
        c6039Mzn.A05 = mgv;
        c6039Mzn.A01 = mgy3;
        c6039Mzn.A04 = mgt;
        c6039Mzn.A00 = r6;
        c6039Mzn.A0A = num4;
        c6039Mzn.A09 = num5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function1 = this.A04;
        boolean z3 = this.A05;
        1Rt r13 = this.A06;
        if (r13 == null && (r13 = this.A00) == null) {
            r13 = null;
        }
        return new C3535Lue(r13, c6039Mzn, charSequence2, charSequence2, function1, z3, false);
    }
}
