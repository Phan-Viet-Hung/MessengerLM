package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.KYd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0279KYd implements NT7 {
    public final int $t;
    public final Object A00;

    public C0279KYd(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        JVz jVz = (JVz) it.next();
        abstractCollection.add(new Iq6(jVz.A00, jVz.A01, false));
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
        String message;
        Object[] objArr;
        String str;
        String message2;
        switch (this.$t) {
            case 0:
                ((J3m) this.A00).A04 = false;
                if (th == null || (message2 = th.getMessage()) == null) {
                    message2 = "null";
                }
                objArr = new Object[]{message2};
                str = "LikenessSettingsFragment";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (th == null || (message = th.getMessage()) == null) {
                    message = "null";
                }
                objArr = new Object[]{message};
                str = "MemuSettingFragment";
                break;
            default:
                if (th != null) {
                    th.getMessage();
                    return;
                }
                return;
        }
        0sS.A0L(str, "launchMEmuOnboarding failed with error %s", objArr);
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        7HC r0;
        0V3 r1;
        C5107Mh7 c5107Mh7 = (C5107Mh7) obj;
        switch (this.$t) {
            case 0:
                csz.A0q(c5107Mh7, 0);
                J3m j3m = (J3m) this.A00;
                j3m.A04 = false;
                Hvb hvbA02 = J3m.A02(j3m);
                Yod yod = c5107Mh7.A00;
                ArrayList arrayListA02 = 39B.A02(yod);
                Iterator it = yod.iterator();
                while (it.hasNext()) {
                    A00(arrayListA02, it);
                }
                Yod yodA02 = EyS.A02(arrayListA02);
                z = true;
                Hvb.A00(hvbA02, true, yodA02, true, true);
                r0 = (7HC) 195.A02(98383);
                J3m.A01(j3m);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(c5107Mh7, 0);
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                Hvb hvbA0Q = HqC.A0Q(memuSettingFragment);
                Yod yod2 = c5107Mh7.A00;
                ArrayList arrayListA03 = 39B.A02(yod2);
                Iterator it2 = yod2.iterator();
                while (it2.hasNext()) {
                    A00(arrayListA03, it2);
                }
                Yod yodA03 = EyS.A02(arrayListA03);
                z = true;
                Hvb.A00(hvbA0Q, true, yodA03, true, true);
                r0 = (7HC) 195.A02(98383);
                r1 = memuSettingFragment.A07;
                r1.getValue();
                break;
            default:
                csz.A0q(c5107Mh7, 0);
                J3a j3a = (J3a) this.A00;
                Hvb hvb = (Hvb) j3a.A04.getValue();
                Yod yod3 = c5107Mh7.A00;
                ArrayList arrayListA04 = 39B.A02(yod3);
                Iterator it3 = yod3.iterator();
                while (it3.hasNext()) {
                    A00(arrayListA04, it3);
                }
                Yod yodA04 = EyS.A02(arrayListA04);
                z = true;
                Hvb.A00(hvb, (Boolean) null, yodA04, true, true);
                r0 = (7HC) 195.A02(98383);
                r1 = j3a.A02;
                r1.getValue();
                break;
        }
        r0.A0O(z);
    }
}
