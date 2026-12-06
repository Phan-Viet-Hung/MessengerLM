package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYZ implements 53G {
    public final int $t;
    public final Object A00;

    public KYZ(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void EM9(Set set) {
        View view;
        Runnable runnableC0289KYo;
        switch (this.$t) {
            case 0:
                J3N j3n = (J3N) this.A00;
                view = ((Fragment) j3n).mView;
                if (view == null) {
                    return;
                } else {
                    runnableC0289KYo = new RunnableC0287KYm(j3n);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                J3Q j3q = (J3Q) this.A00;
                view = ((Fragment) j3q).mView;
                if (view == null) {
                    return;
                } else {
                    runnableC0289KYo = new RunnableC0288KYn(j3q);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                J3S j3s = (J3S) this.A00;
                view = ((Fragment) j3s).mView;
                if (view == null) {
                    return;
                } else {
                    runnableC0289KYo = new RunnableC0289KYo(j3s);
                }
                break;
            case 3:
                4HW.A1R(this.A00);
                return;
            default:
                I0a i0a = (I0a) this.A00;
                view = ((Fragment) i0a).mView;
                if (view == null) {
                    return;
                } else {
                    runnableC0289KYo = new KZM(i0a);
                }
                break;
        }
        view.post(runnableC0289KYo);
    }
}
