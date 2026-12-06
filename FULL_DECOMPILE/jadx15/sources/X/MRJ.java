package X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRJ {
    public static final void A00(C2479Lcn c2479Lcn, String str, String str2) {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
        csz.A0a(privacyContextNewPrivacyContextWithTransportKeyNative);
        String str3 = c2479Lcn.A03;
        long j = c2479Lcn.A02;
        long j2 = c2479Lcn.A00;
        String str4 = c2479Lcn.A04;
        long j3 = c2479Lcn.A01;
        Integer numA0l = 4HW.A0l();
        Long lA0b = 18m.A0b();
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        Long lValueOf3 = Long.valueOf(j3);
        Object[] objArr = new Object[28];
        System.arraycopy(new Object[]{numA0l, lA0b, (byte) 0, str3, numA0l, lA0b, (byte) 0, str2, numA0l, lA0b, (byte) 1, str, 0, lA0b, (byte) 1, lValueOf, 0, lA0b, (byte) 1, lValueOf2, numA0l, lA0b, (byte) 1, str4, 0, lA0b, (byte) 1}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{lValueOf3}, 0, objArr, 27, 1);
        TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, 0, false, 7, objArr, MVK.A00);
    }
}
