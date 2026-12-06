package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC8 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotLauncherImpl$launchImagineEditCanvasWithResult$resultListener$1$onSuccess$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MediaResource A02;
    public final /* synthetic */ 6VJ A03;
    public final /* synthetic */ 5i2 A04;
    public final /* synthetic */ MQC A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Function1 A07;

    public NC8(Context context, FbUserSession fbUserSession, MediaResource mediaResource, 6VJ r4, 5i2 r5, MQC mqc, String str, Function1 function1) {
        this.A04 = r5;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = mediaResource;
        this.A05 = mqc;
        this.A03 = r4;
        this.A07 = function1;
        this.A06 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri = new 5Uw(this.A00).A02(this.A01, this.A02).A0H;
        AOU aou = new AOU();
        aou.A00(uri);
        aou.A0R = 8Ie.A0F;
        MQC mqc = this.A05;
        aou.A0h = mqc.A08;
        aou.A0i = mqc.A05;
        AbstractC1604L6x.A0w(aou);
        5wd[] r0 = 5xj.A07;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA02 = 5xj.A02(MSR.A00(this.A03));
        aou.A0s = msgrGenAiImagineIntentFeatureA02 != null ? msgrGenAiImagineIntentFeatureA02.value : null;
        MediaResource mediaResource = new MediaResource(aou);
        Function1 function1 = this.A07;
        String str = this.A06;
        boolean z = mqc.A0C;
        C2412LbZ c2412LbZ = new C2412LbZ();
        c2412LbZ.A00 = mediaResource;
        c2412LbZ.A01 = str;
        c2412LbZ.A02 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c2412LbZ);
    }
}
