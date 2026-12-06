package X;

/* JADX INFO: renamed from: X.M7i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3985M7i extends MJ9 {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3985M7i) && this.A00 == ((C3985M7i) obj).A00);
    }

    public int hashCode() {
        return 2375953 + this.A00.intValue();
    }

    public String toString() {
        return 18k.A0x("AiMediaFeedbackSurface(surface=", this.A00 != null ? "MSGR" : "null");
    }
}
