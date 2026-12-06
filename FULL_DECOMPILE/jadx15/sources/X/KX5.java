package X;

import android.util.Base64;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX5 implements Function {
    public final /* synthetic */ long A00;
    public final /* synthetic */ String A01;

    public KX5(String str, long j) {
        this.A01 = str;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean z;
        String str;
        AbstractCollection<JuD> abstractCollection = (AbstractCollection) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        csz.A0p(abstractCollection);
        String str2 = this.A01;
        long j = this.A00;
        for (JuD juD : abstractCollection) {
            1Td r4 = (5yT) 1Td.A01;
            if (((5yT) r4).A01 != null) {
                r4 = r4.A07(((5yT) r4).A00, (Character) null);
            }
            byte[] bArrA06 = r4.A06(juD.A03);
            if (Long.parseLong(str2) <= 0 || j <= 0 || Long.parseLong(str2) != j) {
                z = false;
            } else {
                z = true;
                String str3 = juD.A02;
                if (str3 != null) {
                    try {
                        byte[] bArrDecode = Base64.decode(str3, 0);
                        csz.A0a(bArrDecode);
                        str = new String(bArrDecode, 1Hf.A05);
                    } catch (IllegalArgumentException unused) {
                        str = str3;
                    }
                }
                HashSet hashSetA13 = 001.A13();
                Integer num = 0Rv.A0N;
                HashSet hashSetA0o = 4HX.A0o("deviceEndpointType", hashSetA13, hashSetA13);
                String strA00 = Jbl.A00(bArrA06);
                2nh.A06(strA00, "publicIdentityKey");
                builder.add(new JuC(num, Long.valueOf(juD.A00), str, strA00, hashSetA0o, z));
            }
            str = null;
            HashSet hashSetA14 = 001.A13();
            Integer num2 = 0Rv.A0N;
            HashSet hashSetA0o2 = 4HX.A0o("deviceEndpointType", hashSetA14, hashSetA14);
            String strA01 = Jbl.A00(bArrA06);
            2nh.A06(strA01, "publicIdentityKey");
            builder.add(new JuC(num2, Long.valueOf(juD.A00), str, strA01, hashSetA0o2, z));
        }
        return builder.build();
    }
}
