package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCQ implements 0V4, Function1 {
    public final int $t;
    public final Object A00;
    public final String A01;

    public NCQ(1PS r1, String str, int i) {
        this.$t = i;
        this.A01 = str;
        this.A00 = r1;
    }

    public final Object invoke(Object obj) {
        ((MME) obj).A00(this.A01, null, new FJv(this.A00, this.$t != 0 ? 19 : 18));
        return Unit.INSTANCE;
    }
}
