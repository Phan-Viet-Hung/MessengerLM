package X;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2775LiN extends 1NX {
    public MAZ A00;
    public Object A01;
    public List A02;

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        r12.A09(-266530050, 0);
        try {
            62i r3 = AbstractC1601L6u.A0b(r12);
            r12.A09(-266530049, 0);
            C5042Mft c5042Mft = (C5042Mft) 2Gp.A00(r12, C6559NMh.A02(r3, 79), new Object[]{r3});
            r12.A07();
            r12.A09(-266530048, 0);
            List list = this.A02;
            List listA15 = Fv6.A15(r12, C6559NMh.A02(this, 77), new Object[]{list});
            r12.A09(-266530047, 0);
            Function0 function0A11 = Fv3.A11(r12, C6559NMh.A02(c5042Mft, 78));
            r12.A09(-266530046, 0);
            2Vw.A00(r12, C6559NMh.A02(c5042Mft, 75), new Object[]{r3});
            r12.A07();
            r12.A09(-266530045, 0);
            2Vw.A00(r12, C6571NMt.A02(c5042Mft, listA15, this, 59), new Object[]{listA15, this.A01});
            r12.A07();
            r12.A09(-266530044, 0);
            List listA13 = Fv7.A13(r12, C6559NMh.A02(this, 76), new Object[]{list});
            r12.A09(-266530043, 0);
            C2458LcP c2458LcP = (C2458LcP) C1664L9f.A01(r12, r3, function0A11, new Object[]{r3, function0A11}, 50);
            r12.A07();
            MAY may = MAY.VARIABLE_WIDTH;
            EnumC4113MCi enumC4113MCi = EnumC4113MCi.A02;
            MAZ maz = this.A00;
            AtomicInteger atomicInteger = LHU.A09;
            Integer num = 0Rv.A00;
            1js r4 = 1js.A2N;
            2As r2 = 2As.A03;
            csz.A0q(listA13, 0);
            csz.A0l(maz);
            LHU lhu = new LHU("FDSHScroll");
            lhu.A07 = listA13;
            lhu.A01 = may;
            lhu.A02 = enumC4113MCi;
            lhu.A06 = num;
            lhu.A00 = r4;
            lhu.A05 = r2;
            lhu.A04 = maz;
            lhu.A03 = c2458LcP;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return lhu;
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
