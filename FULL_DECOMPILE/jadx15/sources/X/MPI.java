package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPI {
    public int A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPI) {
                MPI mpi = (MPI) obj;
                if (!csz.areEqual(this.A03, mpi.A03) || this.A01 != mpi.A01 || !csz.areEqual(this.A04, mpi.A04) || !csz.areEqual(this.A02, mpi.A02) || this.A00 != mpi.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A02, (Dhl.A03(this.A01, 18k.A0A(this.A03)) + 18o.A03(this.A04)) * 31) + this.A00;
    }

    public String toString() {
        String str = this.A03;
        long j = this.A01;
        String str2 = this.A04;
        String str3 = this.A02;
        int i = this.A00;
        StringBuilder sbA0w = 001.A0w("ChartAvatar(id=", str);
        sbA0w.append(", timestamp=");
        sbA0w.append(j);
        sbA0w.append(", imageUri=");
        sbA0w.append(str2);
        AbstractC1604L6x.A1U(sbA0w, str3);
        return AbstractC1604L6x.A0j(", ringColor=", sbA0w, i);
    }
}
