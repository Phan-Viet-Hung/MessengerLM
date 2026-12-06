package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXE implements Function {
    public static final KXE A00 = new KXE();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        if (immutableList.isEmpty()) {
            throw 001.A0X(18j.A00(254));
        }
        return immutableList.get(0);
    }
}
