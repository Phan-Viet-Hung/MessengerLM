package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.presence.api.model.NoteWithUserInfo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPX implements InterfaceC0757Kp8 {
    public final /* synthetic */ 0YG A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ InterfaceC0808Kpy A03;
    public final /* synthetic */ WeakReference A04;

    public KPX(0YG r1, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC0808Kpy interfaceC0808Kpy, WeakReference weakReference) {
        this.A04 = weakReference;
        this.A01 = fbUserSession;
        this.A00 = r1;
        this.A02 = threadKey;
        this.A03 = interfaceC0808Kpy;
    }

    @Override // X.InterfaceC0757Kp8
    public void ETm(View view, MontageBucketInfo montageBucketInfo, VuZ vuZ) {
        csz.A0o(vuZ);
        HqA.A13(16550);
        Object obj = this.A04.get();
        if (obj != null) {
            FbUserSession fbUserSession = this.A01;
            0YG r5 = this.A00;
            ThreadKey threadKey = this.A02;
            HqE.A0P(fbUserSession, threadKey).A00(new KKS(0, obj, view, r5, fbUserSession, fbUserSession, threadKey, montageBucketInfo, this.A03, vuZ));
        }
    }

    @Override // X.InterfaceC0757Kp8
    public void EsW(View view, MontageBucketInfo montageBucketInfo, NoteWithUserInfo noteWithUserInfo, VuZ vuZ) {
        csz.A0o(vuZ);
        HqA.A13(16550);
        Context context = (Context) this.A04.get();
        if (context != null) {
            FbUserSession fbUserSession = this.A01;
            0YG r4 = this.A00;
            ThreadKey threadKey = this.A02;
            HqE.A0P(fbUserSession, threadKey).A00(new KKR(context, view, r4, fbUserSession, fbUserSession, threadKey, montageBucketInfo, this.A03, noteWithUserInfo, vuZ));
        }
    }
}
