package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNF extends Vuw implements Function1 {
    public final /* synthetic */ long $baselineSpacing;
    public final /* synthetic */ CharSequence $body;
    public final /* synthetic */ long $horizontalInset;
    public final /* synthetic */ long $pairingGap;
    public final /* synthetic */ CharSequence $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNF(CharSequence charSequence, CharSequence charSequence2, long j, long j2, long j3) {
        super(1);
        this.$pairingGap = j;
        this.$title = charSequence;
        this.$body = charSequence2;
        this.$baselineSpacing = j2;
        this.$horizontalInset = j3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        csz.A0q(obj, 0);
        1S9 r10 = 1S9.A06(this.$pairingGap);
        CharSequence charSequence = this.$title;
        CharSequence charSequence2 = this.$body;
        long j = this.$baselineSpacing;
        long j2 = this.$horizontalInset;
        20X r9 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        if (charSequence != null) {
            Integer num = 0Rv.A00;
            arrayListA0z.add(new C3524LuT(AbstractC5321MmQ.A01(1S9.A06(j2)), 1QN.A01, charSequence, num, num, 9221401712017801216L, j));
        }
        if (charSequence2 != null) {
            Integer num2 = 0Rv.A0C;
            Integer num3 = 0Rv.A00;
            arrayListA0z.add(new C3524LuT(AbstractC5321MmQ.A01(1S9.A06(j2)), 1QN.A01, charSequence2, num2, num3, 9221401712017801216L, j));
        }
        return new 2IP(r9, r10, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
