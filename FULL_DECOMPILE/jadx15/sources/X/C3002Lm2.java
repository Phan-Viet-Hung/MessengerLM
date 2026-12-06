package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3002Lm2 extends 1NX {
    public long A00;
    public FbUserSession A01;
    public C2411LbY A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        C2411LbY c2411LbY = this.A02;
        fth fthVar = c2411LbY.A00;
        List list = c2411LbY.A01;
        boolean z = c2411LbY.A02;
        boolean z2 = this.A05;
        2JS r15 = 2JS.A04;
        20X r1 = 1Rt.A02;
        1Rt r8 = 20Y.A0B(r1);
        long j = this.A00;
        if (!z2) {
            1Rt r10 = 2H1.A0H(r8, 1S9.A06(j));
            ArrayList arrayListA0z = 001.A0z();
            String strCin = fthVar.Cin();
            FbUserSession fbUserSession = this.A01;
            L7G l7gA03 = L7G.A03(this, 12);
            C3517LuM c3517LuM = new C3517LuM();
            c3517LuM.A01 = strCin;
            c3517LuM.A00 = fbUserSession;
            c3517LuM.A03 = z;
            c3517LuM.A02 = l7gA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3517LuM);
            if (!list.isEmpty()) {
                L7G l7gA04 = L7G.A03(this, 13);
                1Rt r0 = 2H1.A0I(r1, Fv5.A0t());
                C3329LrJ c3329LrJ = new C3329LrJ();
                c3329LrJ.A01 = list;
                c3329LrJ.A03 = z;
                c3329LrJ.A02 = l7gA04;
                c3329LrJ.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3329LrJ);
            }
            return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        1Rt r11 = 2H1.A0F(r8, 1S9.A06(j));
        ArrayList arrayListA0z2 = 001.A0z();
        if (!list.isEmpty()) {
            ArrayList arrayListA0z3 = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strCin2 = ((fth) it.next()).Cin();
                if (strCin2 != null) {
                    arrayListA0z3.add(strCin2);
                }
            }
            list.size();
            L7G l7gA05 = L7G.A03(this, 10);
            1Rt r2 = 2H1.A0L(r1, Fv5.A0t());
            C3366Lru c3366Lru = new C3366Lru();
            c3366Lru.A02 = arrayListA0z3;
            c3366Lru.A00 = 4;
            c3366Lru.A04 = z;
            c3366Lru.A03 = l7gA05;
            c3366Lru.A01 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3366Lru);
        }
        String strCin3 = fthVar.Cin();
        FbUserSession fbUserSession2 = this.A01;
        L7G l7gA06 = L7G.A03(this, 11);
        C3517LuM c3517LuM2 = new C3517LuM();
        c3517LuM2.A01 = strCin3;
        c3517LuM2.A00 = fbUserSession2;
        c3517LuM2.A03 = z;
        c3517LuM2.A02 = l7gA06;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c3517LuM2);
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }
}
