package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mat, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4741Mat {
    public Boolean A00 = null;

    public C4741Mat() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4741Mat) && csz.areEqual(this.A00, ((C4741Mat) obj).A00));
    }

    public int hashCode() {
        Boolean bool = this.A00;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return 18n.A0V("UnifiedResponseVideoTextToSpeechInfo(hasVoiceover=", this.A00);
    }
}
