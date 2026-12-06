package X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZt {
    public final MHW A00;
    public final String A01;
    public final AtomicBoolean A02;
    public final /* synthetic */ C1747LDa A03;

    public MZt(MHW mhw, C1747LDa c1747LDa, String str) {
        csz.A0f(str);
        this.A03 = c1747LDa;
        this.A00 = mhw;
        this.A01 = str;
        this.A02 = new AtomicBoolean();
        C1747LDa.A06(EnumC4239MHo.PAGE_LOAD_STARTED, mhw, c1747LDa, (C5333Mmd) c1747LDa.A0O.getValue(), str);
    }

    public final void A00(C5333Mmd c5333Mmd, Throwable th) {
        EnumC4226MHb enumC4226MHb;
        Integer num;
        csz.A0q(c5333Mmd, 0);
        if (Dhh.A1Z(this.A02)) {
            C1747LDa c1747LDa = this.A03;
            EnumC4239MHo enumC4239MHo = EnumC4239MHo.PAGE_LOAD_FINISHED;
            if (th != null) {
                if (th instanceof CancellationException) {
                    enumC4226MHb = EnumC4226MHb.CANCELED;
                } else {
                    enumC4226MHb = EnumC4226MHb.FAILED;
                    num = 0Rv.A05;
                }
                C1747LDa.A05(enumC4226MHb, enumC4239MHo, this.A00, c1747LDa, c5333Mmd, num, this.A01, null);
            }
            enumC4226MHb = EnumC4226MHb.SUCCESS;
            num = null;
            C1747LDa.A05(enumC4226MHb, enumC4239MHo, this.A00, c1747LDa, c5333Mmd, num, this.A01, null);
        }
    }
}
