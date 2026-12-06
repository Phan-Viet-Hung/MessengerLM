package X;

/* JADX INFO: renamed from: X.MMc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4353MMc {
    public int A00;
    public C5077MgZ A01;
    public EnumC4248MHx A02;
    public EnumC4250MHz A03;
    public MCA A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && 002.A0r(obj, this)) {
                C4353MMc c4353MMc = (C4353MMc) obj;
                if (this.A04 != c4353MMc.A04 || this.A00 != c4353MMc.A00 || !this.A01.equals(c4353MMc.A01) || this.A03 != c4353MMc.A03 || this.A02 != c4353MMc.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        ady adyVar = this.A01.A00;
        int iOrdinal = (this.A04.ordinal() * 31) + this.A00;
        if (adyVar != null) {
            iOrdinal = (iOrdinal * 31) + adyVar.ordinal();
        }
        return (((iOrdinal * 31) + this.A03.ordinal()) * 31) + this.A02.ordinal();
    }
}
