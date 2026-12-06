package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNa implements InterfaceC0748Koz {
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ 6ff A03;
    public final /* synthetic */ ImmutableList A04;

    public KNa(View view, FbUserSession fbUserSession, ThreadKey threadKey, 6ff r4, ImmutableList immutableList) {
        this.A03 = r4;
        this.A01 = fbUserSession;
        this.A00 = view;
        this.A02 = threadKey;
        this.A04 = immutableList;
    }

    @Override // X.InterfaceC0748Koz
    public void EOd() {
        this.A03.A00(18l.A08(this.A00), this.A01, this.A02, this.A04, false);
    }

    @Override // X.InterfaceC0748Koz
    public void FFG() {
        this.A03.A00(18l.A08(this.A00), this.A01, this.A02, this.A04, true);
    }
}
