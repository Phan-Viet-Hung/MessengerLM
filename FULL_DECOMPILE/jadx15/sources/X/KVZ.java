package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fury.context.ReqContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVZ implements 5yh, 5iC {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KVZ(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, 1Dh r7) {
        switch (this.$t) {
            case 0:
                19I.A06(((Rql) this.A01).A0D).A05(new RunnableC0282KYh((InterfaceC0677Knq) this.A00));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1S = 18m.A1S(fbSharedPreferences, r7);
                1Dh r2 = (1Dh) this.A01;
                if (r7.equals(r2)) {
                    ((5jS) this.A00).G1D(Boolean.valueOf(fbSharedPreferences.BA7(r2, zA1S)));
                    return;
                }
                return;
            default:
                ReqContext reqContextA04 = 02t.A04("ContactsSyncingPreference", 0);
                HvL hvL = (HvL) this.A01;
                Jh3 jh3 = (Jh3) this.A00;
                try {
                    hvL.setSummary(((b8h) 19I.A0F(hvL.A01)).A02(hvL.A00) ? 2132035241 : 2132035239);
                    jh3.A00.A1q();
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ct0.A00(reqContextA04, th);
                        throw th2;
                    }
                }
        }
    }
}
