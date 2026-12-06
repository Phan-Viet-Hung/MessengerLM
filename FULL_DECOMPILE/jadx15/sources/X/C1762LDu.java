package X;

import java.util.List;

/* JADX INFO: renamed from: X.LDu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1762LDu extends 3Et {
    public List A00;
    public List A01;

    public boolean A02(int i, int i2) {
        return csz.areEqual(((C2485Lct) this.A01.get(i)).A07, ((C2485Lct) this.A00.get(i2)).A07);
    }

    public boolean A03(int i, int i2) {
        return csz.areEqual(this.A01.get(i), this.A00.get(i2));
    }

    public int A04() {
        return this.A00.size();
    }

    public int A05() {
        return this.A01.size();
    }
}
