package X;

import android.graphics.ImageDecoder;

/* JADX INFO: renamed from: X.Mng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5396Mng implements ImageDecoder.OnHeaderDecodedListener {
    public final /* synthetic */ int A00 = Integer.MAX_VALUE;

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        csz.A0n(imageDecoder);
        csz.A0o(imageInfo);
        imageInfo.getSize().getWidth();
        imageInfo.getSize().getHeight();
        imageDecoder.setTargetSampleSize(1);
    }
}
