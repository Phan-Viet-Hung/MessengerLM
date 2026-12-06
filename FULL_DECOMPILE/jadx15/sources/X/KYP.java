package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetostory.ShareToStoryHscrollButtonImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYP implements 655 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ShareToStoryHscrollButtonImplementation A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KYP(Context context, FbUserSession fbUserSession, ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation, String str, String str2, String str3, String str4, String str5) {
        this.A02 = shareToStoryHscrollButtonImplementation;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = str;
        this.A07 = str2;
        this.A03 = str3;
        this.A06 = str4;
        this.A05 = str5;
    }

    public void Edf(Throwable th) {
        ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = this.A02;
        19I.A0H(shareToStoryHscrollButtonImplementation.A01);
        FbUserSessionImpl fbUserSessionImpl = this.A01;
        ReU.A00(this.A00, fbUserSessionImpl, fbUserSessionImpl.A00, this.A04, shareToStoryHscrollButtonImplementation.A04, this.A05, this.A07, this.A03, this.A06);
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC0995Kt0 interfaceC0995Kt0;
        InterfaceC0994Ksz interfaceC0994KszCFa;
        63B r12 = (63B) obj;
        String strCif = (r12 == null || (interfaceC0995Kt0 = (InterfaceC0995Kt0) r12.Cue()) == null || (interfaceC0994KszCFa = interfaceC0995Kt0.CFa()) == null) ? null : interfaceC0994KszCFa.Cif();
        ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = this.A02;
        19I.A0H(shareToStoryHscrollButtonImplementation.A01);
        FbUserSessionImpl fbUserSessionImpl = this.A01;
        ReU.A00(this.A00, fbUserSessionImpl, fbUserSessionImpl.A00, this.A04, shareToStoryHscrollButtonImplementation.A04, strCif, this.A07, this.A03, this.A06);
    }
}
