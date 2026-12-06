package X;

import android.graphics.Paint;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKR extends ct3 implements fum {
    public static final NKR A00 = new NKR();

    public NKR() {
        super(2, LAA.class, 7Bq.A00(1629), 7Bq.A00(1630), 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        LAA laa = (LAA) obj;
        int iA0C = Dhh.A0C(obj2, laa);
        Paint paint = laa.A03;
        if (paint.getColor() != iA0C) {
            paint.setColor(iA0C);
            laa.A02 = true;
            laa.invalidateSelf();
        }
        return Unit.INSTANCE;
    }
}
