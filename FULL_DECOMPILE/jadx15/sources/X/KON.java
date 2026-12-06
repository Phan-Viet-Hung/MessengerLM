package X;

import com.facebook.messaging.analytics.ttrc.surface.threadsettings.event.ThreadSettingsSharedMediaFetch;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KON implements Q7y {
    public final /* synthetic */ int A00;
    public final /* synthetic */ HtJ A01;
    public final /* synthetic */ 5mG A02;

    public KON(HtJ htJ, 5mG r2, int i) {
        this.A01 = htJ;
        this.A02 = r2;
        this.A00 = i;
    }

    public void Aou(PA2 pa2) {
        ImmutableList immutableList;
        if (pa2 == null || (immutableList = pa2.A01) == null) {
            immutableList = QJa.A00;
        }
        HtJ htJ = this.A01;
        htJ.A0z = true;
        boolean zIsEmpty = immutableList.isEmpty();
        5mG r3 = this.A02;
        int i = this.A00;
        if (zIsEmpty) {
            r3.FOQ(ThreadSettingsSharedMediaFetch.A00(0Rv.A01, i));
        } else {
            r3.FOQ(ThreadSettingsSharedMediaFetch.A00(0Rv.A00, i));
            htJ.A0U = immutableList;
        }
        HtJ.A00(htJ.A04, htJ, 0Rv.A0N, (Integer) null);
    }

    public void Aoy(Throwable th) {
        csz.A0n(th);
        HtJ htJ = this.A01;
        htJ.A10 = true;
        htJ.A0z = true;
        this.A02.FOQ(ThreadSettingsSharedMediaFetch.A00(0Rv.A0C, this.A00));
        0sS.A0I("ThreadSettingsLiveData", "loadSharedMediaHistory failed", th);
        HtJ.A00(htJ.A04, htJ, 0Rv.A0N, (Integer) null);
    }
}
