package X;

import java.util.TimeZone;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KfI extends ct3 implements Function0 {
    public static final KfI A00 = new KfI();

    public KfI() {
        super(0, TimeZone.class, "getDefault", "getDefault()Ljava/util/TimeZone;", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        return TimeZone.getDefault();
    }
}
