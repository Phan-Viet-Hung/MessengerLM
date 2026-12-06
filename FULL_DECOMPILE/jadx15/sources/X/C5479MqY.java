package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MqY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5479MqY implements 0MS {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C5479MqY(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = obj;
    }

    public final void Eg0(String str, Bundle bundle) {
        QSE qse;
        if (this.$t == 0) {
            csz.A0o(bundle);
            Sticker sticker = (Sticker) 0Da.A01(Sticker.CREATOR, bundle.getParcelable(4HV.A00(365)), Sticker.class);
            if (sticker != null) {
                ((HRf) this.A02).A00(sticker);
                ((M7F) this.A01).A04.invoke();
                ((C4339MLk) this.A00).A05.Amc(new GeneratedStickerSendEvent(sticker));
                return;
            }
            return;
        }
        csz.A0q(bundle, 1);
        String strA00 = QJC.A00(18);
        if (!bundle.containsKey(strA00)) {
            ANR.A1M(this.A00, bundle);
            return;
        }
        FragmentActivity activity = ((C5783MvT) this.A02).A00.getActivity();
        if ((activity == null || !activity.isChangingConfigurations()) && (qse = (QSE) ((Function0) this.A01).invoke()) != null) {
            qse.A0E(bundle.getBoolean(strA00), bundle.getBoolean(QJC.A00(456)));
        }
    }
}
