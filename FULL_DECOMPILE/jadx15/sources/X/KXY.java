package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXY implements Function {
    public static final KXY A00 = new KXY();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        List list = (List) obj;
        if (list == null) {
            return ImmutableList.of();
        }
        boolean z = false;
        ImmutableCollection immutableCollection = (ImmutableCollection) QJb.A13(list, 0);
        ImmutableCollection immutableCollection2 = (ImmutableCollection) QJb.A13(list, 1);
        AbstractCollection abstractCollection = (AbstractCollection) QJb.A13(list, 2);
        AbstractCollection abstractCollection2 = (AbstractCollection) QJb.A13(list, 3);
        if ((abstractCollection != null && !abstractCollection.isEmpty()) || (abstractCollection2 != null && !abstractCollection2.isEmpty())) {
            z = true;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        if (immutableCollection != null) {
            builder.addAll(immutableCollection);
        }
        if (z) {
            if (abstractCollection != null) {
                builder.addAll(abstractCollection);
            }
            if (abstractCollection2 != null) {
                builder.addAll(abstractCollection2);
            }
        } else if (immutableCollection2 != null) {
            builder.addAll(immutableCollection2);
        }
        return builder.build();
    }
}
