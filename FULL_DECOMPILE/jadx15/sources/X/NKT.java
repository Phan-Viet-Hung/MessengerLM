package X;

import android.widget.ImageView;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKT extends ct3 implements fum {
    public static final NKT A00 = new NKT();

    public NKT() {
        super(2, ImageView.class, "setScaleType", "setScaleType(Landroid/widget/ImageView$ScaleType;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImageView imageView = (ImageView) obj;
        csz.A0n(imageView);
        imageView.setScaleType((ImageView.ScaleType) obj2);
        return Unit.INSTANCE;
    }
}
