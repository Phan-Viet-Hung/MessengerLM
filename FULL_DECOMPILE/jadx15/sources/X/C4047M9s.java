package X;

/* JADX INFO: renamed from: X.M9s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4047M9s extends MA0 {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4047M9s) && this.A00 == ((C4047M9s) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("VoiceCardDismissed(isBackgroundingEnabled=", this.A00);
    }
}
