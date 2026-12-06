package X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;

/* JADX INFO: renamed from: X.N1b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6078N1b implements InterfaceC7029Nby {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ Gq7 A01;

    public C6078N1b(ThreadKey threadKey, Gq7 gq7) {
        this.A01 = gq7;
        this.A00 = threadKey;
    }

    @Override // X.InterfaceC7029Nby
    public /* synthetic */ boolean E5C() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC7029Nby
    public void Ej9(View view, InterfaceC6707NSb interfaceC6707NSb, AbstractC4347MLs abstractC4347MLs, float f, float f2) throws 0Up {
        if (abstractC4347MLs instanceof M7U) {
            C4444MPt c4444MPt = ((M7U) abstractC4347MLs).A00;
            AISearchSource aISearchSource = new AISearchSource(c4444MPt.A02, (String) null, c4444MPt.A03, (String) null, (String) null);
            Gq7 gq7 = this.A01;
            2QH r0 = Gq7.A0g;
            gq7.A0E.ETd(this.A00, aISearchSource, (String) null, "", f, f2);
            return;
        }
        if (!(abstractC4347MLs instanceof M7V) && !(abstractC4347MLs instanceof M7W) && !(abstractC4347MLs instanceof C3984M7h) && !(abstractC4347MLs instanceof M7Y) && !(abstractC4347MLs instanceof C3978M7b) && !(abstractC4347MLs instanceof C3982M7f) && !(abstractC4347MLs instanceof C3981M7e) && !(abstractC4347MLs instanceof C3977M7a) && !(abstractC4347MLs instanceof C3979M7c) && !(abstractC4347MLs instanceof M7X) && !(abstractC4347MLs instanceof M7Z) && !(abstractC4347MLs instanceof C3980M7d) && !(abstractC4347MLs instanceof C3983M7g)) {
            throw 18k.A1A();
        }
    }
}
