package X;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdK implements Function0 {
    public Function0 A00;
    public Object[] A01;

    public boolean equals(Object obj) {
        return (obj instanceof KdK) && Arrays.equals(this.A01, ((KdK) obj).A01);
    }

    public int hashCode() {
        return Arrays.hashCode(this.A01);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        this.A00.invoke();
        return Unit.INSTANCE;
    }
}
