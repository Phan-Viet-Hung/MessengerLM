package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.meta.metaai.imagine.model.ImagineSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCD implements Runnable {
    public static final String __redex_internal_original_name = "AiBotLauncherImpl$launchImagineCreateBottomSheet$launchImagine$1$1$onSuccess$3";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MediaResource A02;
    public final /* synthetic */ 5i2 A03;
    public final /* synthetic */ C4842McZ A04;
    public final /* synthetic */ ImagineSource A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ Function1 A08;
    public final /* synthetic */ boolean A09;

    public NCD(Context context, FbUserSession fbUserSession, MediaResource mediaResource, 5i2 r4, C4842McZ c4842McZ, ImagineSource imagineSource, String str, String str2, Function1 function1, boolean z) {
        this.A03 = r4;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = mediaResource;
        this.A08 = function1;
        this.A09 = z;
        this.A06 = str;
        this.A04 = c4842McZ;
        this.A05 = imagineSource;
        this.A07 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri = new 5Uw(this.A00).A02(this.A01, this.A02).A0H;
        Function1 function1 = this.A08;
        AOU aou = new AOU();
        aou.A00(uri);
        aou.A0R = this.A09 ? 8Ie.A0H : 8Ie.A0F;
        AbstractC1604L6x.A0w(aou);
        aou.A0t = this.A06;
        C4842McZ c4842McZ = this.A04;
        aou.A0h = c4842McZ.A07;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA02 = 5xj.A02(this.A05);
        aou.A0s = msgrGenAiImagineIntentFeatureA02 != null ? msgrGenAiImagineIntentFeatureA02.value : null;
        aou.A00 = c4842McZ.A00;
        aou.A04 = c4842McZ.A01;
        aou.A0w = this.A07;
        function1.invoke(new MediaResource(aou));
    }
}
