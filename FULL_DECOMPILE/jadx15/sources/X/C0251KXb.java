package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* JADX INFO: renamed from: X.KXb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0251KXb implements Function {
    public static final C0251KXb A00 = new C0251KXb();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        JuD juD = (JuD) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (juD != null) {
            byte[] bArrA06 = 1Td.A01.A06(juD.A03);
            HashSet hashSetA13 = 001.A13();
            Integer num = 0Rv.A01;
            HashSet hashSetA0o = 4HX.A0o("deviceEndpointType", hashSetA13, hashSetA13);
            String strA00 = Jbl.A00(bArrA06);
            2nh.A06(strA00, "publicIdentityKey");
            builder.add(new JuC(num, Long.valueOf(juD.A00), (String) null, strA00, hashSetA0o, false));
        }
        return builder.build();
    }
}
