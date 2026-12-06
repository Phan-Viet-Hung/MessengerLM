package X;

/* JADX INFO: renamed from: X.N6q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6212N6q implements NT9 {
    @Override // X.NT9
    public boolean DxH(AbstractC4347MLs abstractC4347MLs, CharSequence charSequence) {
        return abstractC4347MLs instanceof C3982M7f;
    }

    @Override // X.NT9
    public void ECL(C4713MaP c4713MaP, AbstractC4347MLs abstractC4347MLs) {
        if (abstractC4347MLs instanceof C3982M7f) {
            C3982M7f c3982M7f = (C3982M7f) abstractC4347MLs;
            AoM aoMA05 = AoL.A05(0Rv.A0M, false);
            aoMA05.A09("entity_type", c3982M7f.A04);
            AbstractC1602L6v.A1M(aoMA05, c4713MaP, "entity_id", c3982M7f.A01);
        }
    }
}
