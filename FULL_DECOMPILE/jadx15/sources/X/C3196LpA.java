package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.contextualmessage.FDSContextualMessage;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3196LpA extends 1NX {
    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        r28.A09(-2059114104, 0);
        try {
            2Vu r2 = 2Vk.A01(r28, C6566NMo.A07(105), 1OA.A00);
            if (Fv8.A1W(r28, r2)) {
                return AbstractC1600L6t.A0P();
            }
            1Rt r17 = 2QL.A0Q(1Rt.A02, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r28, 2132018421);
            Integer num = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0I, null, num);
            C5072MgU c5072MgUA00 = C5072MgU.A00(r28, 2132018420);
            Integer num2 = 0Rv.A0N;
            Integer num3 = 0Rv.A01;
            C6610NOh c6610NOhA03 = C6610NOh.A03(r2, 131);
            String strA0I2 = 2ZT.A0I(r28, 2132018422);
            MEC mec = MEC.A02;
            MDy mDy = MDy.A03;
            EnumC4139MDi enumC4139MDi = EnumC4139MDi.A03;
            C6610NOh c6610NOhA04 = C6610NOh.A03(r28, 132);
            C2434Lbv c2434Lbv = new C2434Lbv();
            c2434Lbv.A03 = strA0I2;
            c2434Lbv.A04 = c6610NOhA04;
            c2434Lbv.A01 = mec;
            c2434Lbv.A05 = true;
            c2434Lbv.A00 = mDy;
            c2434Lbv.A02 = enumC4139MDi;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            CallerContext callerContext = CallerContext.A08;
            FDSContextualMessage fDSContextualMessage = new FDSContextualMessage("FDSContextualMessage");
            fDSContextualMessage.A03 = c5078MgbA00;
            fDSContextualMessage.A02 = c5072MgUA00;
            fDSContextualMessage.A05 = num;
            fDSContextualMessage.A04 = num2;
            fDSContextualMessage.A06 = num3;
            fDSContextualMessage.A09 = true;
            fDSContextualMessage.A07 = c6610NOhA03;
            fDSContextualMessage.A01 = c2434Lbv;
            fDSContextualMessage.A00 = callerContext;
            fDSContextualMessage.A08 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(fDSContextualMessage);
            return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
