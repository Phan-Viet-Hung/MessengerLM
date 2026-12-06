package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOI {
    public int A00;
    public int A01;
    public List A02;

    public final C5145Mhk A00() {
        return (C5145Mhk) QJb.A13(this.A02, this.A01);
    }

    public final void A01(C5145Mhk c5145Mhk) {
        int i = this.A01;
        List list = this.A02;
        if (i < 18k.A0C(list)) {
            list.subList(this.A01 + 1, list.size()).clear();
        }
        list.add(c5145Mhk);
        this.A01 = 18k.A0C(list);
    }

    public final void A02(Function1 function1) {
        List list = this.A02;
        int size = list.size();
        int i = this.A01;
        if (i < 0 || i >= size) {
            return;
        }
        list.set(i, function1.invoke(list.get(i)));
    }
}
