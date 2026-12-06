package X;

import java.util.List;

/* JADX INFO: renamed from: X.MhC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5112MhC {
    public final MJJ A00;
    public final List A01;

    public C5112MhC(MJJ mjj, List list) {
        csz.A0o(list);
        this.A00 = mjj;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5112MhC) {
                C5112MhC c5112MhC = (C5112MhC) obj;
                if (!this.A00.equals(c5112MhC.A00) || !this.A01.equals(c5112MhC.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", content=", 001.A0t(this.A00, "MetaAiConversationStartersResult(state="));
    }

    public C5112MhC() {
        this(C4038M9j.A00, QJa.A00);
    }
}
