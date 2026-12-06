package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KWz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0249KWz implements 78N {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ 6ff A02;
    public final /* synthetic */ MigColorScheme A03;
    public final /* synthetic */ ImmutableList A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public C0249KWz(FbUserSession fbUserSession, ThreadKey threadKey, 6ff r3, MigColorScheme migColorScheme, ImmutableList immutableList, String str, boolean z) {
        this.A00 = fbUserSession;
        this.A06 = z;
        this.A03 = migColorScheme;
        this.A02 = r3;
        this.A01 = threadKey;
        this.A04 = immutableList;
        this.A05 = str;
    }

    public void EQv(View view, String str, int i) {
        csz.A0o(view);
        6ff r4 = this.A02;
        FbUserSession fbUserSession = this.A00;
        new Jo4(view, fbUserSession, new KNa(view, fbUserSession, this.A01, r4, this.A04), this.A03, this.A06).A00.A01();
    }

    public void EQw() {
        SmU.A00(this.A00, 18j.A00(1053));
    }

    public /* synthetic */ void ERB(View view, String str, String str2, int i) {
        csz.A0f(view);
        EQv(view, str, i);
    }

    public void EnI(View view, int i) {
    }
}
