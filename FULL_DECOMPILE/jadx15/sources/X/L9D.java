package X;

import android.content.Context;
import android.os.Handler;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9D {
    public FrameLayout A00;
    public final Context A01;
    public final Handler A02 = 001.A07();
    public final NQF A03;
    public final NSU A04;
    public final Vlc A05;

    public L9D(Context context, NQF nqf, NSU nsu, Vlc vlc) {
        this.A01 = context;
        this.A05 = vlc;
        this.A04 = nsu;
        this.A03 = nqf;
    }

    public final void A00(FrameLayout frameLayout, boolean z, boolean z2) {
        csz.A0n(frameLayout);
        this.A02.post(new NBN(frameLayout, this, z, z2));
    }
}
