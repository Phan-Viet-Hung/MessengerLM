package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmA extends Vuw implements fum {
    public final /* synthetic */ int $noteBubbleOverhangDp;
    public final /* synthetic */ fum $onMemberClick;
    public final /* synthetic */ fum $onNoteClick;
    public final /* synthetic */ Function1 $onStoryClick;
    public final /* synthetic */ 2sW $profileConfig;
    public final /* synthetic */ int $profileTopMarginDp;
    public final /* synthetic */ float $tileWidthDp;
    public final /* synthetic */ Iso this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmA(Iso iso, 2sW r3, Function1 function1, fum fumVar, fum fumVar2, float f, int i, int i2) {
        super(2);
        this.this$0 = iso;
        this.$tileWidthDp = f;
        this.$profileConfig = r3;
        this.$profileTopMarginDp = i;
        this.$noteBubbleOverhangDp = i2;
        this.$onMemberClick = fumVar;
        this.$onStoryClick = function1;
        this.$onNoteClick = fumVar2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        IpU ipU = (IpU) obj2;
        csz.A0o(ipU);
        Iso iso = this.this$0;
        FbUserSession fbUserSession = iso.A00;
        92W r0 = iso.A01;
        MigColorScheme migColorScheme = r0.A03;
        Uri uri = r0.A02;
        float f = this.$tileWidthDp;
        2sW r6 = this.$profileConfig;
        int i = this.$profileTopMarginDp;
        int i2 = this.$noteBubbleOverhangDp;
        fum fumVar = this.$onMemberClick;
        Function1 function1 = this.$onStoryClick;
        fum fumVar2 = this.$onNoteClick;
        csz.A0n(fbUserSession);
        csz.A0o(migColorScheme);
        csz.A0i(r6);
        csz.A0l(fumVar);
        csz.A0m(function1);
        csz.A0d(fumVar2);
        IxL ixL = new IxL();
        ixL.A04 = fbUserSession;
        ixL.A07 = migColorScheme;
        ixL.A05 = ipU;
        ixL.A03 = uri;
        ixL.A00 = f;
        ixL.A06 = r6;
        ixL.A02 = i;
        ixL.A01 = i2;
        ixL.A09 = fumVar;
        ixL.A08 = function1;
        ixL.A0A = fumVar2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ixL;
    }
}
