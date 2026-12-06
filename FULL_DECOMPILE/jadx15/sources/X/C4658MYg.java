package X;

/* JADX INFO: renamed from: X.MYg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4658MYg {
    public C4678MZb A00;
    public C4678MZb A01;
    public java.util.Map A02;
    public 5zU A03;
    public Frn A04;

    public static final MNO A00(MOE moe, C4658MYg c4658MYg) {
        C4678MZb c4678MZb = c4658MYg.A00;
        MNO mno = (MNO) c4678MZb.A00.get(moe);
        if (mno == null) {
            C4678MZb c4678MZb2 = c4658MYg.A01;
            if (c4678MZb2 == null || (mno = (MNO) c4678MZb2.A00.get(moe)) == null) {
                return null;
            }
            c4678MZb.A00(mno, moe);
        }
        return mno;
    }
}
