package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public enum MHL implements 07b {
    NO_FACE_DETECTED("no_face_detected"),
    TOO_MANY_FACES_DETECTED("too_many_faces_detected"),
    TRACKING_LOST("tracking_lost");

    public final String mValue;

    MHL(String str) {
        this.mValue = str;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
