package X;

/* JADX INFO: renamed from: X.M9r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4046M9r extends MA0 {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4046M9r) && this.A00 == ((C4046M9r) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("VoiceCardAudioButtonClicked(isBotOutputAudioCurrentlyMuted=", this.A00);
    }
}
