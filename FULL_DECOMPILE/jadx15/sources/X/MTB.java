package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTB {
    public static final MHN A00(ImagineEditCanvasParams imagineEditCanvasParams) {
        csz.A0n(imagineEditCanvasParams);
        switch (imagineEditCanvasParams.A02.A03.intValue()) {
            case 0:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MHN.GENERATED;
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
                return MHN.GENERATED_MEMU;
            default:
                return MHN.UPLOADED;
        }
    }
}
