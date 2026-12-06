package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXI implements Function {
    public static final KXI A00 = new KXI();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ImmutableList immutableList = ((9M8) obj).A00;
        ArrayList arrayListA02 = 39B.A02(immutableList);
        Iterator it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA02.add(((OIO) it.next()).A0E);
        }
        return QJb.A1Z(arrayListA02);
    }
}
