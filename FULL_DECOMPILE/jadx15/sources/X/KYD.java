package X;

import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.realtime.mqttprotocol.MQTTProtocolImp;
import com.facebook.realtime.mqttprotocol.PublishCallback;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYD implements 655 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public KYD(Object obj, Object obj2, String str, int i, long j) {
        this.$t = i;
        this.A03 = str;
        this.A02 = obj2;
        this.A00 = j;
        this.A01 = obj;
    }

    public void Edf(Throwable th) {
        Object[] objArr;
        String strA00;
        if (this.$t == 0) {
            csz.A0n(th);
            7Br.A1W("Extend story mutation failed for storyId=", this.A03, th, "StoryExtendManager");
            Hs1 hs1 = (Hs1) this.A02;
            hs1.A05.A03(hs1.A07, th, this.A00);
            return;
        }
        csz.A0q(th, 0);
        boolean z = th instanceof R7Q;
        String strA01 = Nc0.A00(250);
        if (z || (th instanceof RemoteException)) {
            objArr = new Object[]{this.A03};
            strA00 = QJC.A00(315);
        } else {
            objArr = new Object[]{this.A03};
            strA00 = "Publish on topic %s failed with unexpected exception";
        }
        0sS.A0R(strA01, th, strA00, objArr);
        PublishCallback publishCallback = (PublishCallback) this.A01;
        if (publishCallback != null) {
            publishCallback.onFailure();
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC1164Kvj interfaceC1164KvjBfe;
        ImmutableList immutableList;
        NoB noB;
        if (this.$t != 0) {
            PublishCallback publishCallback = (PublishCallback) this.A01;
            if (publishCallback != null) {
                publishCallback.onSuccess(((0J1) ((MQTTProtocolImp) this.A02).monotonicClock$delegate.DRE()).now() - this.A00);
                return;
            }
            return;
        }
        InterfaceC1165Kvk interfaceC1165Kvk = (InterfaceC1165Kvk) HqB.A0X((63B) obj);
        int i = 0;
        if (interfaceC1165Kvk == null || (interfaceC1164KvjBfe = interfaceC1165Kvk.Bfe()) == null || !interfaceC1164KvjBfe.E5d()) {
            0sS.A0E("StoryExtendManager", 0SF.A0b("Extend story mutation returned is_success=false for storyId=", this.A03));
            Hs1 hs1 = (Hs1) this.A02;
            hs1.A05.A03(hs1.A07, 001.A0Q("story_extend_mutation_not_successful"), this.A00);
            return;
        }
        String str = this.A03;
        Hs1 hs2 = (Hs1) this.A02;
        Hs0 hs0 = hs2.A05;
        String str2 = hs2.A07;
        long j = this.A00;
        csz.A0n(str2);
        FbUserSession fbUserSession = hs0.A00;
        2Or r7 = HqB.A07(fbUserSession);
        if (0K2.A00(r7)) {
            r7.A0H("benefit_usage_success");
            r7.A0F("benefit_type", "STORY_EXTEND");
            HqE.A18(r7, "subscriber", str2, j);
            r7.EAs();
        }
        Long lA0z = HqC.A0z(fbUserSession);
        if (lA0z != null) {
            long jLongValue = lA0z.longValue();
            if (jLongValue > 0) {
                try {
                    HsS hsSA00 = NmC.A00(fbUserSession);
                    if (((1gy) 1DJ.A04(fbUserSession, 98939)).A03("STORY_EXTEND")) {
                        HsS.A00(hsSA00, Long.valueOf(j), Nc0.A00(57), "STORY_EXTEND", "story_viewer_sheet_extend_button", "button", str2, "benefit_usage_success", "msgr_story_viewer_sheet", (Throwable) null, 4NS.A0N(), jLongValue);
                    }
                } catch (Exception e) {
                    0sS.A0O("StoryExtendLogger", e, "Failed to dual-emit canonical Story Extend benefit event");
                }
            }
        }
        hs2.A01 = true;
        MontageBucket montageBucket = (MontageBucket) this.A01;
        if (montageBucket == null || (immutableList = montageBucket.A03) == null) {
            return;
        }
        Iterator it = immutableList.iterator();
        while (it.hasNext()) {
            if (csz.areEqual(((MontageCard) it.next()).A0K, str)) {
                if (i < 0 || (noB = hs2.A06.A00.A09) == null) {
                    return;
                }
                noB.A06.add(Integer.valueOf(i));
                0g2.A00(noB, 1581162566);
                return;
            }
            i++;
        }
    }
}
