package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1822LGo extends LH3 {
    public NQO A00;
    public NQP A01;
    public C5210Mjm A02;
    public MWO A03;
    public LI4 A04;
    public 5nA A05;
    public Integer A06;
    public Integer A07;

    public C1822LGo(1PS r3) {
        super(r3);
        LI4 li4 = new LI4();
        li4.A00 = 4;
        this.A04 = li4;
        this.A06 = 0Rv.A00;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        boolean z;
        C5210Mjm c5210MjmA00;
        csz.A0n(c4439MPo);
        Integer num = this.A07;
        5nA r10 = this.A05;
        NQO nqo = this.A00;
        if (this.A03 == null) {
            z = 18k.A1Y(AbstractC1603L6w.A0S(), 72343312442341051L);
        }
        1PS r5 = super.A02;
        2Ib r11 = 2IW.A00(r5);
        LI7 li7 = new LI7(this.A04);
        if (num != null) {
            LGP lgp = new LGP(r5);
            lgp.A00 = 0Rv.A01;
            lgp.A00 = num;
            c5210MjmA00 = C5210Mjm.A00(lgp, null);
        } else {
            c5210MjmA00 = this.A02;
        }
        MWO mwo = this.A03;
        NQP nqp = this.A01;
        NQO nqo2 = this.A00;
        Integer num2 = this.A06;
        csz.A0f(num2);
        LHD lhd = new LHD("FDSInstantFeedback");
        lhd.A00 = c4439MPo;
        lhd.A05 = li7;
        lhd.A06 = num2;
        lhd.A03 = c5210MjmA00;
        lhd.A04 = mwo;
        lhd.A02 = nqp;
        lhd.A01 = nqo2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r11.A24(lhd);
        if (!z) {
            r11.A0H();
        }
        if (r10 == null) {
            return r11;
        }
        C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r5);
        r11.A1q("FDSInstantFeedback");
        c1839LHrA00.A04 = r11;
        c1839LHrA00.A06 = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r10, nqo, 20));
        c1839LHrA00.A0A = this.A04.A02;
        LGO lgoA0E = AbstractC5347Mmr.A0E(r5);
        lgoA0E.A01 = EnumC4056MAb.RECTANGLE;
        lgoA0E.A03 = 0Rv.A01;
        Context context = r5.A0B;
        csz.A0n(context);
        lgoA0E.A01(0AL.A01(context, context.getResources() == null ? 0.0f : context.getResources().getDimension(2132410373)));
        c1839LHrA00.A0X(lgoA0E);
        AbstractC5347Mmr.A0Z(c1839LHrA00);
        return c1839LHrA00.A0W();
    }
}
