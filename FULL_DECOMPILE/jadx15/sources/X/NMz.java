package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMz extends Vuw implements Function1 {
    public final /* synthetic */ int $optionIndex;
    public final /* synthetic */ String $payloadFingerprint;
    public final /* synthetic */ int $questionIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMz(int i, int i2, String str) {
        super(1);
        this.$questionIndex = i;
        this.$optionIndex = i2;
        this.$payloadFingerprint = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        69K r9 = (69K) obj;
        csz.A0q(r9, 0);
        java.util.Map mapA0K = 4NS.A0K(r9.A04, 4HX.A0v(Integer.valueOf(this.$questionIndex), this.$optionIndex));
        String str = this.$payloadFingerprint;
        if (str == null) {
            str = r9.A03;
        }
        Integer numValueOf = Integer.valueOf(this.$questionIndex);
        Integer num = r9.A01;
        boolean z = r9.A06;
        csz.A0n(mapA0K);
        return new 69K(numValueOf, (Integer) null, num, str, mapA0K, false, z);
    }
}
