package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPP {
    public MQC A00;
    public String A01;
    public String A02;
    public List A03;
    public java.util.Map A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPP) {
                MPP mpp = (MPP) obj;
                if (!csz.areEqual(this.A00, mpp.A00) || !csz.areEqual(this.A04, mpp.A04) || !csz.areEqual(this.A01, mpp.A01) || !csz.areEqual(this.A02, mpp.A02) || !csz.areEqual(this.A03, mpp.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, (((002.A05(this.A04, 18k.A07(this.A00)) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        MQC mqc = this.A00;
        java.util.Map map = this.A04;
        String str = this.A01;
        String str2 = this.A02;
        List list = this.A03;
        StringBuilder sbA0t = 001.A0t(mqc, "ImagineEditCanvasResponse(image=");
        sbA0t.append(", selectedSuggestions=");
        sbA0t.append(map);
        AbstractC1604L6x.A1N(sbA0t, str);
        sbA0t.append(", referenceImageId=");
        sbA0t.append(str2);
        return 18n.A0U(list, ", likenessParticipantIds=", sbA0t);
    }
}
