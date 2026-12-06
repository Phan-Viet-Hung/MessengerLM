package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXZ implements Function {
    public static final KXZ A00 = new KXZ();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        AbstractCollection<JuD> abstractCollection = (AbstractCollection) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        csz.A0p(abstractCollection);
        for (JuD juD : abstractCollection) {
            byte[] bArrA06 = 1Td.A01.A06(juD.A03);
            String str = juD.A01;
            Integer num = "65539".equals(str) ? 0Rv.A01 : ("65540".equals(str) || juD.A00() == 0Rv.A0C) ? 0Rv.A0C : 0Rv.A00;
            HashSet hashSetA13 = 001.A13();
            HashSet hashSetA0o = 4HX.A0o("deviceEndpointType", hashSetA13, hashSetA13);
            String strA00 = Jbl.A00(bArrA06);
            2nh.A06(strA00, "publicIdentityKey");
            builder.add(new JuC(num, Long.valueOf(juD.A00), juD.A02, strA00, hashSetA0o, juD.A04));
        }
        return builder.build();
    }
}
