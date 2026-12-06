package X;

import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKV extends ct3 implements fum {
    public static final NKV A00 = new NKV();

    public NKV() {
        super(2, dsy.class, "updateWithVolume", "updateWithVolume(F)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        dsy dsyVar = (dsy) obj;
        float fA02 = 18k.A02(obj2);
        csz.A0n(dsyVar);
        if (dsyVar.A09) {
            dsyVar.A00 = fA02;
        } else {
            dsyVar.A02 = fA02;
        }
        dsyVar.A0K();
        return Unit.INSTANCE;
    }
}
