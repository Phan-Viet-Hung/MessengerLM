package X;

import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.L8f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1638L8f implements AF4 {
    public final NTN A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final String A03;

    public C1638L8f(NTN ntn, ImmutableList immutableList, ImmutableList immutableList2, String str) {
        this.A01 = immutableList2;
        this.A00 = ntn;
        this.A02 = immutableList == null ? ImmutableList.of() : immutableList;
        this.A03 = str == null ? "" : str;
    }

    public boolean E4N(AF4 af4) {
        if (!(af4 instanceof C1638L8f)) {
            return false;
        }
        C1638L8f c1638L8f = (C1638L8f) af4;
        return this.A02.equals(c1638L8f.A02) && csz.areEqual(this.A01, c1638L8f.A01) && this.A03.equals(c1638L8f.A03);
    }

    public long getId() {
        return C1638L8f.class.hashCode() + 31;
    }
}
