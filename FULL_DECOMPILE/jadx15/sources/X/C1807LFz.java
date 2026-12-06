package X;

import android.os.Handler;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.LFz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1807LFz extends 4xW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ 5j7 A02;
    public final /* synthetic */ C3822LzK A03;

    public C1807LFz(Handler handler, 5j7 r2, C3822LzK c3822LzK, long j) {
        this.A01 = handler;
        this.A02 = r2;
        this.A03 = c3822LzK;
        this.A00 = j;
    }

    public void A02(Throwable th) {
        csz.A0n(th);
        0V3 r2 = this.A03.A0A;
        ((Mm9) r2.getValue()).A07("thread_creation_failed");
        ((Mm9) r2.getValue()).A06(0Rv.A01);
        throw new RuntimeException(4HV.A00(438), th);
    }

    public /* bridge */ /* synthetic */ void A04(Object obj) {
        Number number = (Number) obj;
        this.A01.removeCallbacksAndMessages(null);
        this.A02.dismiss();
        C3822LzK c3822LzK = this.A03;
        0V3 r2 = c3822LzK.A0A;
        Mm9 mm9 = (Mm9) r2.getValue();
        if (number == null) {
            mm9.A07("thread_creation_failed");
            ((Mm9) r2.getValue()).A06(0Rv.A01);
            throw new RuntimeException("Error while creating AI Group Activity: null thread key returned");
        }
        mm9.A07("thread_creation_succeeded");
        ((Mm9) r2.getValue()).A05();
        6iP r4 = c3822LzK.A07;
        ThreadKey threadKeyA05 = ThreadKey.A05(number.longValue());
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c3822LzK.A05;
        r4.A01(aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, threadKeyA05, Long.valueOf(this.A00), (String) null, (String) null);
    }
}
