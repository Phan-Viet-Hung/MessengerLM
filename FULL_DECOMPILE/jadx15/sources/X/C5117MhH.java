package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: X.MhH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5117MhH {
    public 5tF A00;
    public InterfaceC6707NSb A01;
    public 0V3 A02;

    public static final C5138Mhd A00(InterfaceC6942NaX interfaceC6942NaX) {
        return new C5138Mhd(interfaceC6942NaX.D6Q(), interfaceC6942NaX.Bbf(), interfaceC6942NaX.Bqg(), interfaceC6942NaX.Bqp(), interfaceC6942NaX.BVR(), null);
    }

    public static final void A01(5Mf r6, C5117MhH c5117MhH, String str, int i) {
        long millis;
        if (i != 3) {
            FbUserSession fbUserSession = c5117MhH.A01;
            csz.A0n(fbUserSession);
            Enum[] enumArrValues = 7HZ.values();
            int length = enumArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    millis = 300000;
                    break;
                }
                Enum r1 = enumArrValues[i2];
                if (AbstractC1601L6u.A1a(r1, str)) {
                    millis = TimeUnit.SECONDS.toMillis(6aG.A00(r1, fbUserSession));
                    break;
                }
                i2++;
            }
            r6.setFreshCacheAgeMs(millis);
            csz.A0n(c5117MhH.A01);
            r6.setMaxToleratedCacheAgeMs(0L);
        } else {
            r6.setEnsureCacheWrite(true);
        }
        r6.setRequestPurpose(i);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5117MhH) && csz.areEqual(this.A01, ((C5117MhH) obj).A01));
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    public String toString() {
        return 18n.A0V("AiStudioHomeNetworkService(foaUserSession=", this.A01);
    }
}
