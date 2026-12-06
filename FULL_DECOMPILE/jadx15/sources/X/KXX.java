package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXX implements Function {
    public static final KXX A00 = new KXX();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Iterable iterable = (Iterable) obj;
        if (iterable == null) {
            return ImmutableList.of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator itA0p = Fv4.A0p(iterable);
        while (itA0p.hasNext()) {
            builder.addAll((Iterable) itA0p.next());
        }
        return builder.build();
    }
}
