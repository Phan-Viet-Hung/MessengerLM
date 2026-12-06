package X;

import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;

/* JADX INFO: renamed from: X.MOt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4418MOt {
    public 5Ch A00;
    public MetaAiVoiceState A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4418MOt) {
                C4418MOt c4418MOt = (C4418MOt) obj;
                if (!csz.areEqual(this.A00, c4418MOt.A00) || !csz.areEqual(this.A01, c4418MOt.A01) || this.A03 != c4418MOt.A03 || this.A02 != c4418MOt.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 2n6.A03(this.A03, (18k.A07(this.A00) + 002.A04(this.A01)) * 31));
    }

    public String toString() {
        5Ch r1 = this.A00;
        MetaAiVoiceState metaAiVoiceState = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        StringBuilder sbA0t = 001.A0t(r1, "StatusUpdate(connectionState=");
        sbA0t.append(", metaAiVoiceState=");
        sbA0t.append(metaAiVoiceState);
        sbA0t.append(", micState=");
        sbA0t.append(z);
        return 7Bt.A0w(", botAudioState=", sbA0t, z2);
    }
}
