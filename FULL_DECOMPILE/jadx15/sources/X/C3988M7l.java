package X;

/* JADX INFO: renamed from: X.M7l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3988M7l extends MJ9 {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3988M7l) && this.A00 == ((C3988M7l) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return 4HX.A06(num, AbstractC4964MeY.A01(num));
    }

    public String toString() {
        Integer num = this.A00;
        return 18k.A0x("WriteFeedbackSurface(writeWithAISurface=", num != null ? AbstractC4964MeY.A01(num) : "null");
    }
}
