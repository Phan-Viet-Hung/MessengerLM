package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4Y extends AbstractC4520MSx {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M4Y) && this.A00 == ((M4Y) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return 4HX.A06(num, AbstractC4519MSw.A00(num));
    }

    public String toString() {
        Integer num = this.A00;
        return 18k.A0x("FAILED(failureReason=", num != null ? AbstractC4519MSw.A00(num) : "null");
    }
}
