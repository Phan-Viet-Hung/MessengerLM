package X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3088LnQ extends 1NX {
    public MQA A00;
    public MPK A01;
    public MB0 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r18) {
        csz.A0q(r18, 0);
        r18.A09(-2042079685, 0);
        try {
            MQA mqa = this.A00;
            MGV mgv = mqa.A0A;
            int i = mqa.A04;
            Integer numValueOf = Integer.valueOf(i);
            MB0 mb0 = this.A02;
            1Rt r15 = (1Rt) C1664L9f.A02(r18, this, new Object[]{mgv, numValueOf, mb0}, 144);
            r18.A07();
            MPK mpk = this.A01;
            String str = mpk.A02;
            boolean z = !this.A05;
            String str2 = mpk.A01;
            Function1 function1 = this.A03;
            boolean z2 = this.A07;
            List list = !z2 ? mpk.A03 : QJa.A00;
            int i2 = mqa.A06;
            boolean z3 = z2 ? false : this.A06;
            List list2 = mpk.A04;
            boolean z4 = this.A04;
            Integer numValueOf2 = Integer.valueOf(i2);
            MGY mgy = MGY.A06;
            AbstractC1602L6v.A19(0, 2, str, r15, list);
            csz.A0l(mgv);
            AbstractC1602L6v.A1O(mb0, 13, list2);
            C3639LwL c3639LwL = new C3639LwL();
            c3639LwL.A07 = str;
            c3639LwL.A0C = z;
            c3639LwL.A01 = r15;
            c3639LwL.A00 = i;
            c3639LwL.A06 = str2;
            c3639LwL.A08 = list;
            c3639LwL.A0A = function1;
            c3639LwL.A04 = mgv;
            c3639LwL.A0D = z3;
            c3639LwL.A03 = mgy;
            c3639LwL.A05 = numValueOf2;
            c3639LwL.A0E = true;
            c3639LwL.A02 = mb0;
            c3639LwL.A09 = list2;
            c3639LwL.A0B = z4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3639LwL;
        } catch (Throwable th) {
            r18.A07();
            throw th;
        }
    }
}
