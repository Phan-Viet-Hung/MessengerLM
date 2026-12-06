package X;

/* JADX INFO: renamed from: X.MMr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4365MMr {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4365MMr) && this.A00 == ((C4365MMr) obj).A00);
    }

    public int hashCode() {
        return 4HW.A0A(this.A00) + 2n6.A00();
    }

    public String toString() {
        return 0SF.A1P("LoadingIndicatorState(isVisible=", ", isTailLoad=", ")", this.A00, false);
    }
}
