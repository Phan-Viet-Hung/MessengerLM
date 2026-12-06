package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.media.ephemeralmedia.viewer.gesture.EphemeralMediaViewerGestureContainer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRJ implements InterfaceC0701KoE {
    public final int $t;
    public final Object A00;

    public KRJ(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0701KoE
    public final void onClick(View view) {
        EphemeralMediaViewerGestureContainer ephemeralMediaViewerGestureContainer;
        switch (this.$t) {
            case 0:
                IzP izP = (IzP) this.A00;
                izP.A02.FFE(izP.A03);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((IxK) this.A00).A03.invoke();
                break;
            default:
                Jht jht = ((9r3) this.A00).A06;
                if (jht != null && (ephemeralMediaViewerGestureContainer = jht.A00.A0K) != null) {
                    EphemeralMediaViewerGestureContainer.A01(ephemeralMediaViewerGestureContainer, true);
                    break;
                }
                break;
        }
    }
}
