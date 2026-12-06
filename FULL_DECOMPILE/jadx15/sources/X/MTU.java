package X;

import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTU {
    public static String A00(ImagineVideoParams imagineVideoParams) {
        ImagineSource imagineSource = imagineVideoParams.A02;
        String str = imagineVideoParams.A08;
        int iOrdinal = imagineSource.ordinal();
        return ((iOrdinal == 83 || iOrdinal == 88) && str != null) ? str : imagineSource.name();
    }
}
