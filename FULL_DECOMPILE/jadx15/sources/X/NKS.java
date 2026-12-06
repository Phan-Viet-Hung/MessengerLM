package X;

import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKS extends ct3 implements fum {
    public static final NKS A00 = new NKS();

    public NKS() {
        super(2, LAA.class, "setCornerRadius", 7Bq.A00(1631), 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        LAA laa = (LAA) obj;
        float fA02 = 18k.A02(obj2);
        csz.A0n(laa);
        float f = (int) (fA02 + 0.5f);
        if (laa.A00 != f) {
            laa.A00 = f;
            laa.A02 = true;
            laa.invalidateSelf();
        }
        return Unit.INSTANCE;
    }
}
