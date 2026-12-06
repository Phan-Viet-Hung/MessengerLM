package X;

import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.MediaEditParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTR {
    public static final MHN A00(ImagineEditParams imagineEditParams) {
        Integer num;
        csz.A0q(imagineEditParams, 0);
        MediaEditParams mediaEditParams = imagineEditParams.A05;
        if (mediaEditParams != null && (num = mediaEditParams.A02) != 0Rv.A00) {
            if (num == 0Rv.A01) {
                return MHN.GENERATED_MEMU;
            }
            Boolean bool = mediaEditParams.A01;
            if (!18n.A1U(bool) && 18m.A1V(bool, false)) {
                return MHN.UPLOADED;
            }
        }
        return MHN.GENERATED;
    }
}
