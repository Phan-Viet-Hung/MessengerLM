package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.facebook.ui.media.attachments.model.MediaUploadResult;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N57 implements NT7 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 5xj A02;
    public final /* synthetic */ ImagineSource A03;
    public final /* synthetic */ Function1 A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public N57(Context context, FbUserSession fbUserSession, 5xj r3, ImagineSource imagineSource, Function1 function1, boolean z, boolean z2) {
        this.A02 = r3;
        this.A01 = fbUserSession;
        this.A06 = z;
        this.A03 = imagineSource;
        this.A05 = z2;
        this.A04 = function1;
        this.A00 = context;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        C4367MMt c4367MMt = (C4367MMt) obj;
        csz.A0n(c4367MMt);
        5xj r1 = this.A02;
        5wd[] r0 = 5xj.A07;
        7HC r2 = (7HC) 19I.A0F(r1.A00);
        FbUserSession fbUserSession = this.A01;
        7HC.A02(r2).putBoolean(7HC.A07(r2).A00(4HV.A00(492)), true).commit();
        List list = c4367MMt.A00;
        if (list.isEmpty()) {
            return;
        }
        if (this.A06) {
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj2 : list) {
                if (((C4842McZ) obj2).A08) {
                    arrayListA0z.add(obj2);
                }
            }
            Iterator it = arrayListA0z.iterator();
            while (it.hasNext()) {
                5xj.A08(fbUserSession, ((C4842McZ) it.next()).A04);
            }
            return;
        }
        C4842McZ c4842McZ = (C4842McZ) QJb.A0x(list);
        MCF mcf = c4842McZ.A02;
        if (mcf != MCF.VIDEO) {
            z = mcf == MCF.FLASH_RECAP_VIDEO;
        }
        b4J b4j = new b4J();
        String str = c4842McZ.A04;
        b4j.A05 = str;
        MediaUploadResult mediaUploadResult = new MediaUploadResult(b4j);
        String string = (c4842McZ.A03 == MGL.MEMU ? AQb.A0A : AQb.A07).toString();
        Uri uriA04 = 09E.A04(c4842McZ.A06);
        String strA0B = ((57i) 195.A02(32864)).A0B(uriA04);
        Comparator comparator = MediaResource.A1K;
        AOU aou = new AOU();
        aou.A0H = uriA04;
        aou.A0E = uriA04;
        aou.A0R = z ? 8Ie.A0H : 8Ie.A0F;
        aou.A0U = mediaUploadResult;
        AbstractC1604L6x.A0w(aou);
        aou.A0t = string;
        aou.A0h = c4842McZ.A07;
        ImagineSource imagineSource = this.A03;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA02 = 5xj.A02(imagineSource);
        aou.A0s = msgrGenAiImagineIntentFeatureA02 != null ? msgrGenAiImagineIntentFeatureA02.value : null;
        aou.A00 = c4842McZ.A00;
        aou.A04 = c4842McZ.A01;
        aou.A0w = strA0B;
        aou.A1D = true;
        aou.A0i = str;
        MediaResource mediaResource = new MediaResource(aou);
        if (this.A05) {
            4HX.A0t().execute(new NCD(this.A00, fbUserSession, mediaResource, (5i2) 190.A03(147812), c4842McZ, imagineSource, string, strA0B, this.A04, z));
        } else {
            this.A04.invoke(mediaResource);
        }
    }
}
