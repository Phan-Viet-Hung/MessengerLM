package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.payments.checkout.errors.model.PaymentsError;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3724Lxj extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public PaymentsError A01;

    public C3724Lxj() {
        super("PaymentsErrorComponent");
    }

    public static C2577LfA A04(1PS r4) {
        C3724Lxj c3724Lxj = new C3724Lxj();
        C2577LfA c2577LfA = new C2577LfA(c3724Lxj, r4, 0);
        c2577LfA.A03 = new String[]{"fbUserSession", "paymentsError"};
        BitSet bitSetA12 = Fv5.A12();
        c2577LfA.A02 = bitSetA12;
        c2577LfA.A01 = c3724Lxj;
        c2577LfA.A00 = r4;
        bitSetA12.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2577LfA;
    }

    public 1Jx A0w(1PS r7) {
        FbUserSession fbUserSession = this.A00;
        PaymentsError paymentsError = this.A01;
        2pS r3 = 2pQ.A00(r7, 0);
        WtD wtD = paymentsError.A03;
        2KB r0 = null;
        if (wtD != null && wtD.ordinal() == 0) {
            2KG r1 = 2KB.A04(r7);
            r1.A25(2132476311);
            r1.A0D();
            r1.A23(Fv5.A01(1js.A18, r7));
            r1.A0B();
            r0 = r1.A00;
        }
        r3.A27(r0);
        String str = paymentsError.A06;
        C2598LfV c2598LfVA04 = C3757LyG.A04(r7);
        c2598LfVA04.A24(fbUserSession);
        c2598LfVA04.A00.A06 = str;
        c2598LfVA04.A23(130);
        c2598LfVA04.A1B(2132410382);
        r3.A27(C2598LfV.A02(c2598LfVA04));
        String str2 = paymentsError.A05;
        C2598LfV c2598LfVA05 = C3757LyG.A04(r7);
        c2598LfVA05.A24(fbUserSession);
        c2598LfVA05.A00.A06 = str2;
        c2598LfVA05.A23(136);
        c2598LfVA05.A1B(2132410395);
        c2598LfVA05.A1g(2J8.A03, 2132410395);
        r3.A27(C2598LfV.A02(c2598LfVA05));
        r3.A1g(2J8.A05, 2132410395);
        r3.A1B(2132410395);
        return AbstractC1604L6x.A0E(r3, r7);
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
