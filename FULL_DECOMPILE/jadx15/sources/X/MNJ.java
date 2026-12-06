package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNJ {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNJ) {
                MNJ mnj = (MNJ) obj;
                if (this.A01 != mnj.A01 || !csz.areEqual(this.A00, mnj.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A0A(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return 0SF.A1L("MetaAIMemoryUIState(isMemoryUpdated=", ", memoryDisclosureText=", this.A00, ")", this.A01);
    }
}
