package X;

/* JADX INFO: renamed from: X.MzR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6017MzR implements NTV {
    public final MGR A00;
    public final C4663MYl A01;
    public final NTV A02;

    public C6017MzR(MGR mgr, NTV ntv) {
        csz.A0n(ntv);
        this.A02 = ntv;
        this.A00 = mgr;
        C4663MYl c4663MYlG1J = ntv.G1J(mgr);
        Object obj = c4663MYlG1J.A05;
        float f = c4663MYlG1J.A00;
        int iArL = ntv.ArL(MGR.A05);
        this.A01 = new C4663MYl(c4663MYlG1J.A03, c4663MYlG1J.A04, obj, f, c4663MYlG1J.A01, iArL);
    }

    @Override // X.NTV
    public int AYR(MGS mgs, boolean z) {
        return this.A02.AYR(mgs, z);
    }

    @Override // X.NTV
    public float Aam(MAP map) {
        return this.A02.Aam(map);
    }

    @Override // X.NTV
    public int ArL(MGR mgr) {
        return G1J(mgr).A02;
    }

    @Override // X.NTV
    public float FuT(6W6 r2) {
        return this.A02.FuT(r2);
    }

    @Override // X.NTV
    public C4663MYl G1J(MGR mgr) {
        return mgr == this.A00 ? this.A01 : this.A02.G1J(mgr);
    }
}
