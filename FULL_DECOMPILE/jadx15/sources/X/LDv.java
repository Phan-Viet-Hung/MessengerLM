package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDv extends 3Et {
    public List A00;
    public List A01;

    public boolean A02(int i, int i2) {
        return csz.areEqual(this.A01.get(i), this.A00.get(i2));
    }

    public boolean A03(int i, int i2) {
        return csz.areEqual(((Asl) this.A01.get(i)).A0P, ((Asl) this.A00.get(i2)).A0P);
    }

    public int A04() {
        return this.A00.size();
    }

    public int A05() {
        return this.A01.size();
    }
}
