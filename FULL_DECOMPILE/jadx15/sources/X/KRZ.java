package X;

import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRZ implements 60H {
    public final /* synthetic */ String A00;
    public final /* synthetic */ Function0 A01;

    public KRZ(String str, Function0 function0) {
        this.A00 = str;
        this.A01 = function0;
    }

    public final void F8S(Set set) {
        if (set.contains(this.A00)) {
            this.A01.invoke();
        }
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
