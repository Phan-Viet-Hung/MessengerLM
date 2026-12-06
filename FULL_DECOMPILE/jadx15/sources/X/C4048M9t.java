package X;

/* JADX INFO: renamed from: X.M9t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4048M9t extends MA0 {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4048M9t) && this.A00 == ((C4048M9t) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("VoiceCardMicrophoneButtonClicked(isUserInputAudioCurrentlyMuted=", this.A00);
    }
}
