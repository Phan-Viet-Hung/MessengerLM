package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.ui.media.attachments.model.MediaResource;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N58 implements NT7 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 5xj A02;
    public final /* synthetic */ 6VJ A03;
    public final /* synthetic */ Function1 A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public N58(Context context, FbUserSession fbUserSession, 5xj r3, 6VJ r4, Function1 function1, boolean z, boolean z2) {
        this.A06 = z;
        this.A02 = r3;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = r4;
        this.A05 = z2;
        this.A04 = function1;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        MQ2 mq2;
        MPP mpp = (MPP) obj;
        csz.A0q(mpp, 0);
        if (this.A06) {
            5xj.A08(this.A01, mpp.A00.A05);
            return;
        }
        MQC mqc = mpp.A00;
        Uri uriA04 = 09E.A04(mqc.A06);
        Comparator comparator = MediaResource.A1K;
        AOU aou = new AOU();
        aou.A0H = uriA04;
        aou.A0R = 8Ie.A0F;
        aou.A0h = mqc.A08;
        aou.A0i = mqc.A05;
        AbstractC1604L6x.A0w(aou);
        5wd[] r1 = 5xj.A07;
        6VJ r5 = this.A03;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA02 = 5xj.A02(MSR.A00(r5));
        String str = null;
        aou.A0s = msgrGenAiImagineIntentFeatureA02 != null ? msgrGenAiImagineIntentFeatureA02.value : null;
        MediaResource mediaResource = new MediaResource(aou);
        List listA11 = ANR.A11(EnumC4208MGa.STYLES, mpp.A04);
        if (listA11 != null && (mq2 = (MQ2) QJb.A13(listA11, 0)) != null) {
            str = mq2.A07;
        }
        if (this.A05) {
            4HX.A0t().execute(new NC8(this.A00, this.A01, mediaResource, r5, (5i2) 190.A03(147812), mqc, str, this.A04));
            return;
        }
        Function1 function1 = this.A04;
        boolean z = mqc.A0C;
        C2412LbZ c2412LbZ = new C2412LbZ();
        c2412LbZ.A00 = mediaResource;
        c2412LbZ.A01 = str;
        c2412LbZ.A02 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c2412LbZ);
    }
}
