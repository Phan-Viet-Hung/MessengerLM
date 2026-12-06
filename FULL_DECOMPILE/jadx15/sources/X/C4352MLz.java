package X;

/* JADX INFO: renamed from: X.MLz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4352MLz {
    public float A00;
    public C1684LAa A01;

    public final void A00(float f) {
        this.A00 = f;
        C1684LAa c1684LAa = this.A01;
        if (c1684LAa != null) {
            float fA02 = 1Zw.A02(f);
            if (ANR.A00(c1684LAa.A01, fA02) <= 0.005f && !c1684LAa.getBounds().isEmpty()) {
                float fA03 = (AbstractC1601L6u.A02(c1684LAa) - (c1684LAa.A02 * (c1684LAa.A04 - 1))) / c1684LAa.A04;
                if (ANR.A00(fA02 * fA03, fA03 * c1684LAa.A01) <= 1.5f) {
                    return;
                }
            }
            c1684LAa.A01 = f;
            c1684LAa.invalidateSelf();
        }
    }
}
