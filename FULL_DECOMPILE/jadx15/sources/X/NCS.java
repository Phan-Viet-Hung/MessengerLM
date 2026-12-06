package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCS implements Function1 {
    public KdK A00;

    public boolean equals(Object obj) {
        return (obj instanceof NCS) && csz.areEqual(this.A00, ((NCS) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        this.A00.A00.invoke();
        return Unit.INSTANCE;
    }
}
