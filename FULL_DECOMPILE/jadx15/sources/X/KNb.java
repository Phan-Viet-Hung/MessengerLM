package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNb implements InterfaceC0748Koz {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ IzT A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KNb(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, IzT izT, String str, String str2) {
        this.A03 = izT;
        this.A05 = str;
        this.A01 = fbUserSession;
        this.A04 = str2;
        this.A02 = threadSummary;
        this.A00 = context;
    }

    @Override // X.InterfaceC0748Koz
    public void EOd() {
        IzT izT = this.A03;
        String str = this.A05;
        FbUserSession fbUserSession = this.A01;
        String str2 = this.A04;
        IzT.A03(this.A00, fbUserSession, this.A02, izT, str, str2);
    }

    @Override // X.InterfaceC0748Koz
    public void FFG() {
        IzT izT = this.A03;
        String str = this.A05;
        String str2 = this.A04;
        IzT.A04(this.A00, this.A01, this.A02, izT, str, str2);
    }
}
