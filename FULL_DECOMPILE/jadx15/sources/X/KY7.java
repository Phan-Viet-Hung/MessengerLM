package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.accountswitch.protocol.SwitchAccountFetchResult;
import com.facebook.messaging.analytics.ttrc.surface.threadsettings.event.ThreadSettingsSharedMediaFetch;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY7 implements 655 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public KY7(int i, int i2, Object obj, Object obj2) {
        this.$t = i2;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = i;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                19I.A0D(((JsA) this.A02).A02).markerEnd(this.A00, (short) 3);
                InterfaceC0739Koq interfaceC0739Koq = (InterfaceC0739Koq) this.A01;
                if (interfaceC0739Koq != null) {
                    interfaceC0739Koq.FEs();
                }
                break;
            case 3:
                csz.A0n(th);
                HtJ htJ = (HtJ) this.A02;
                htJ.A10 = true;
                htJ.A0z = true;
                ((5mG) this.A01).FOQ(ThreadSettingsSharedMediaFetch.A00(0Rv.A0C, this.A00));
                0sS.A0I("ThreadSettingsLiveData", "loadMediaAttachment failed", th);
                HtJ.A00(htJ.A04, htJ, 0Rv.A0N, (Integer) null);
                break;
            case 4:
                csz.A0q(th, 0);
                0sS.A0O("ChainedViewerController", th, "Failed to resolve thread key for chained viewer.");
                C5045Mfw c5045Mfw = (C5045Mfw) this.A02;
                c5045Mfw.A0E = false;
                C5045Mfw.A00(c5045Mfw);
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        SwitchAccountFetchResult switchAccountFetchResult;
        switch (this.$t) {
            case 0:
                java.util.Map map = (java.util.Map) obj;
                csz.A0n(map);
                boolean zIsEmpty = map.isEmpty();
                QuickPerformanceLogger quickPerformanceLoggerA0D = 19I.A0D(((JsA) this.A02).A02);
                int i = this.A00;
                if (zIsEmpty) {
                    quickPerformanceLoggerA0D.markerEnd(i, (short) 3);
                    InterfaceC0739Koq interfaceC0739Koq = (InterfaceC0739Koq) this.A01;
                    if (interfaceC0739Koq != null) {
                        interfaceC0739Koq.FEs();
                        return;
                    }
                    return;
                }
                quickPerformanceLoggerA0D.markerEnd(i, (short) 2);
                InterfaceC0739Koq interfaceC0739Koq2 = (InterfaceC0739Koq) this.A01;
                if (interfaceC0739Koq2 != null) {
                    interfaceC0739Koq2.FF6(map);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                OperationResult operationResult = (OperationResult) obj;
                KGC kgc = (KGC) this.A02;
                FbUserSession fbUserSessionA00 = ((5gj) this.A01).A00();
                csz.A0a(fbUserSessionA00);
                int i2 = this.A00;
                if (operationResult == null || (switchAccountFetchResult = (SwitchAccountFetchResult) operationResult.A08()) == null) {
                    return;
                }
                19I.A0H(kgc.A03);
                long j = i2;
                long j2 = switchAccountFetchResult.A00;
                0K2 r6 = 1Nf.A00(fbUserSessionA00).A5Z(18j.A00(992));
                if (r6.isSampled()) {
                    r6.A9w("profile_badge_type", "switch_account");
                    r6.A8Y("server_count", Long.valueOf(j2));
                    r6.A8Y("client_count", Long.valueOf(j));
                    r6.EAs();
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                OmT omT = (OmT) obj;
                csz.A0q(omT, 0);
                try {
                    Nde nde = (Nde) this.A02;
                    PBc pBc = (PBc) this.A01;
                    int i3 = this.A00;
                    String str = Nde.A0R;
                    if (omT.A00.isEmpty() || nde.A0P != pBc) {
                        return;
                    }
                    OkO okO = new OkO();
                    okO.A00 = i3;
                    okO.A01 = omT;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AtomicReference atomicReference = nde.A0N;
                    atomicReference.set(okO);
                    try {
                        nde.A0C.EXX(Nde.A00(nde, pBc, (String) null, false), nde, (PFD) null, pBc);
                        return;
                    } finally {
                        1HD.A00(atomicReference, okO, (Object) null);
                    }
                } catch (RuntimeException e) {
                    0sS.A0I(Nc0.A00(347), "Failed to publish late top contacts", e);
                    return;
                }
            case 3:
                Gl2 gl2 = (Gl2) obj;
                HtJ htJ = (HtJ) this.A02;
                htJ.A0z = true;
                htJ.A0h = gl2 == null ? JEW.A07 : JEW.A04;
                ((5mG) this.A01).FOQ(ThreadSettingsSharedMediaFetch.A00(0Rv.A00, this.A00));
                if (gl2 != null) {
                    htJ.A0T = gl2;
                }
                HtJ.A00(htJ.A04, htJ, 0Rv.A0N, (Integer) null);
                return;
            default:
                if (obj == null) {
                    C5045Mfw c5045Mfw = (C5045Mfw) this.A02;
                    c5045Mfw.A0E = false;
                    C5045Mfw.A00(c5045Mfw);
                    return;
                }
                8eU r7 = 8eU.A0G;
                1zm r9 = 1zm.A0V;
                NavigationTrigger navigationTriggerA05 = NavigationTrigger.A05(18j.A00(315));
                int i4 = this.A00;
                C5045Mfw c5045Mfw2 = (C5045Mfw) this.A02;
                NoteViewerDataModel noteViewerDataModel = new NoteViewerDataModel(c5045Mfw2.A02, r7, null, navigationTriggerA05, r9, i4, false);
                1X3 r2 = c5045Mfw2.A0C;
                if (r2 != null) {
                    NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) this.A01;
                    r2.invoke(noteWithUserInfo.A00, noteWithUserInfo.A01, obj, noteViewerDataModel);
                }
                c5045Mfw2.A00 = i4;
                c5045Mfw2.A0E = false;
                return;
        }
    }
}
