package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNQ implements cNh {
    public final /* synthetic */ I11 A00;

    public KNQ(I11 i11) {
        this.A00 = i11;
    }

    public Context Avc() {
        I11 i11 = this.A00;
        if (!i11.isAdded() || ((Fragment) i11).mView == null) {
            return null;
        }
        return i11.getContext();
    }

    public MigColorScheme Cbu() {
        return ANS.A0W(this.A00.A0O);
    }

    public 0YG Cbv() {
        return 18l.A0E(this.A00);
    }

    public void Ev0(Uri uri, String str) {
        csz.A0n(uri);
        I11 i11 = this.A00;
        i11.A0A = str;
        i11.A01 = uri;
        I11.A08(i11);
    }
}
