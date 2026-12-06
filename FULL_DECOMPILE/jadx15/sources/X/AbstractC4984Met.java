package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Met, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4984Met {
    public static final CallerContext A00 = CallerContext.A0A("ArenaFriendsFacepile");

    public static final C3457LtN A00(Integer num, List list) {
        csz.A0n(list);
        List listA09 = 1qe.A09(1qe.A0K(new 1qc(L82.A01(75), new Vuv(list, 1)), 3));
        if (listA09.isEmpty()) {
            return null;
        }
        int size = list.size();
        ArrayList arrayListA02 = 39B.A02(listA09);
        Iterator it = listA09.iterator();
        while (it.hasNext()) {
            arrayListA02.add(18k.A1B(it).first);
        }
        ArrayList arrayListA03 = 39B.A02(listA09);
        Iterator it2 = listA09.iterator();
        while (it2.hasNext()) {
            arrayListA03.add(18k.A1B(it2).second);
        }
        Integer num2 = 0Rv.A00;
        CallerContext callerContext = A00;
        MGS mgs = MGS.A0J;
        20X r1 = 1Rt.A02;
        EnumC4077MAx enumC4077MAx = EnumC4077MAx.HORIZONTAL;
        C3457LtN c3457LtN = new C3457LtN();
        c3457LtN.A09 = arrayListA02;
        c3457LtN.A07 = num2;
        c3457LtN.A01 = size;
        c3457LtN.A00 = 3;
        c3457LtN.A0A = true;
        c3457LtN.A05 = mgs;
        c3457LtN.A06 = num;
        c3457LtN.A02 = callerContext;
        c3457LtN.A03 = r1;
        c3457LtN.A08 = arrayListA03;
        c3457LtN.A04 = enumC4077MAx;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3457LtN;
    }
}
