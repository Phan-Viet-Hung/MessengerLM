package X;

import java.util.List;

/* JADX INFO: renamed from: X.MbA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4758MbA {
    public final String A00;
    public final List A01;

    public C4758MbA(String str, List list) {
        csz.A0o(list);
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4758MbA) {
                C4758MbA c4758MbA = (C4758MbA) obj;
                if (!csz.areEqual(this.A00, c4758MbA.A00) || !this.A01.equals(c4758MbA.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18o.A03(this.A00) * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", sources=", 001.A0w("AiPlannerInstruction(title=", this.A00));
    }
}
