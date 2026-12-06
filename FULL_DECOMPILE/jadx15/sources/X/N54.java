package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.facebook.ui.media.attachments.model.MediaUploadResult;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N54 implements NT7 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public N54(ImagineSource imagineSource, Function1 function1, int i) {
        this.$t = i;
        if (i != 0) {
            this.A00 = imagineSource;
            this.A01 = function1;
        } else {
            this.A01 = imagineSource;
            this.A00 = function1;
        }
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        List list;
        boolean z;
        MediaResource mediaResource;
        Object obj2;
        List list2;
        boolean z2;
        switch (this.$t) {
            case 0:
                NRM nrm = (NRM) obj;
                csz.A0n(nrm);
                if (nrm instanceof N33) {
                    list2 = ((N33) nrm).A00;
                } else if (!(nrm instanceof N32)) {
                    return;
                } else {
                    list2 = ((N32) nrm).A00;
                }
                ImagineCanvasImage imagineCanvasImage = (ImagineCanvasImage) QJb.A0x(list2);
                MCF mcf = imagineCanvasImage.A02;
                if (mcf != MCF.VIDEO) {
                    z2 = mcf == MCF.FLASH_RECAP_VIDEO;
                }
                b4J b4j = new b4J();
                String str = imagineCanvasImage.A04;
                b4j.A05 = str;
                MediaUploadResult mediaUploadResult = new MediaUploadResult(b4j);
                String string = (imagineCanvasImage.A03 == MGL.MEMU ? AQb.A0A : AQb.A07).toString();
                Uri uriA04 = 09E.A04(imagineCanvasImage.A05);
                String strA0B = ((57i) 195.A02(32864)).A0B(uriA04);
                Comparator comparator = MediaResource.A1K;
                AOU aou = new AOU();
                aou.A0H = uriA04;
                aou.A0E = uriA04;
                aou.A0R = z2 ? 8Ie.A0H : 8Ie.A0F;
                aou.A0U = mediaUploadResult;
                AbstractC1604L6x.A0w(aou);
                aou.A0t = string;
                aou.A0h = imagineCanvasImage.A06;
                MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA02 = 5xj.A02((ImagineSource) this.A01);
                aou.A0s = msgrGenAiImagineIntentFeatureA02 != null ? msgrGenAiImagineIntentFeatureA02.value : null;
                aou.A00 = imagineCanvasImage.A00;
                aou.A04 = imagineCanvasImage.A01;
                aou.A0w = strA0B;
                aou.A1D = true;
                aou.A0i = str;
                mediaResource = new MediaResource(aou);
                obj2 = this.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                NRM nrm2 = (NRM) obj;
                csz.A0n(nrm2);
                if (nrm2 instanceof N33) {
                    list = ((N33) nrm2).A00;
                } else if (!(nrm2 instanceof N32)) {
                    return;
                } else {
                    list = ((N32) nrm2).A00;
                }
                ImagineCanvasImage imagineCanvasImage2 = (ImagineCanvasImage) QJb.A0x(list);
                MCF mcf2 = imagineCanvasImage2.A02;
                if (mcf2 != MCF.VIDEO) {
                    z = mcf2 == MCF.FLASH_RECAP_VIDEO;
                }
                b4J b4j2 = new b4J();
                String str2 = imagineCanvasImage2.A04;
                b4j2.A05 = str2;
                MediaUploadResult mediaUploadResult2 = new MediaUploadResult(b4j2);
                String string2 = (imagineCanvasImage2.A03 == MGL.MEMU ? AQb.A0A : AQb.A07).toString();
                Uri uriA05 = 09E.A04(imagineCanvasImage2.A05);
                String strA0B2 = ((57i) 195.A02(32864)).A0B(uriA05);
                Comparator comparator2 = MediaResource.A1K;
                AOU aou2 = new AOU();
                aou2.A0H = uriA05;
                aou2.A0E = uriA05;
                aou2.A0R = z ? 8Ie.A0H : 8Ie.A0F;
                aou2.A0U = mediaUploadResult2;
                AbstractC1604L6x.A0w(aou2);
                aou2.A0t = string2;
                aou2.A0h = imagineCanvasImage2.A06;
                MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeatureA03 = 5xj.A02((ImagineSource) this.A00);
                aou2.A0s = msgrGenAiImagineIntentFeatureA03 != null ? msgrGenAiImagineIntentFeatureA03.value : null;
                aou2.A00 = imagineCanvasImage2.A00;
                aou2.A04 = imagineCanvasImage2.A01;
                aou2.A0w = strA0B2;
                aou2.A1D = true;
                aou2.A0i = str2;
                mediaResource = new MediaResource(aou2);
                obj2 = this.A01;
                break;
            default:
                return;
        }
        ANR.A1M(obj2, mediaResource);
    }
}
