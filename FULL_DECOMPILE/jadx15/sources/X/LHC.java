package X;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHC extends AbstractC3495Ltz {
    public MQS A00;
    public 1Pz A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A04;

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r12, MM5 mm5) {
        csz.A0n(r12);
        csz.A0o(mm5);
        this.A00.A05.set(new MXX(this, r12));
        Context context = r12.A0D.A0B;
        csz.A0n(context);
        String string = context.getString(2132023764);
        return new LHW((C1836LHj) C1836LHj.A00.A0I("fds_multiselectpattern_search_bar_component"), aZM.A02, this.A01, 0Rv.A00, string, this.A03, this.A02, null, 6, !this.A04);
    }
}
