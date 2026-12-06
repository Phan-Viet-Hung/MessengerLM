package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQC {
    public int A00;
    public int A01;
    public MCF A02;
    public MGL A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQC) {
                MQC mqc = (MQC) obj;
                if (!this.A05.equals(mqc.A05) || !this.A07.equals(mqc.A07) || !this.A06.equals(mqc.A06) || this.A01 != mqc.A01 || this.A00 != mqc.A00 || !this.A04.equals(mqc.A04) || this.A02 != mqc.A02 || !this.A08.equals(mqc.A08) || !csz.areEqual(this.A09, mqc.A09) || !csz.areEqual(this.A0A, mqc.A0A) || !csz.areEqual(this.A0B, mqc.A0B) || this.A0C != mqc.A0C || this.A03 != mqc.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 2n6.A03(this.A0C, (((((002.A06(this.A08, 002.A05(this.A02, 002.A06(this.A04, (((002.A06(this.A06, 002.A06(this.A07, 18k.A0A(this.A05))) + this.A01) * 31) + this.A00) * 31))) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A0A)) * 31) + 4HW.A07(this.A0B)) * 31));
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A07;
        String str3 = this.A06;
        int i = this.A01;
        int i2 = this.A00;
        String str4 = this.A04;
        MCF mcf = this.A02;
        String str5 = this.A08;
        String str6 = this.A09;
        String str7 = this.A0A;
        String str8 = this.A0B;
        boolean z = this.A0C;
        MGL mgl = this.A03;
        StringBuilder sbA0w = 001.A0w("ImagineEditCanvasImage(imageId=", str);
        AbstractC1604L6x.A1O(sbA0w, str2);
        sbA0w.append(", imageRemoteUrl=");
        sbA0w.append(str3);
        sbA0w.append(", mediaWidth=");
        sbA0w.append(i);
        sbA0w.append(", mediaHeight=");
        sbA0w.append(i2);
        sbA0w.append(", bottomSheetSessionId=");
        sbA0w.append(str4);
        sbA0w.append(", mediaType=");
        sbA0w.append(mcf);
        AbstractC1604L6x.A17(", prompt=", str5, str6, sbA0w);
        AbstractC1604L6x.A1S(sbA0w, str7);
        sbA0w.append(", userInteractionInfoId=");
        sbA0w.append(str8);
        sbA0w.append(", hasBeenEdited=");
        sbA0w.append(z);
        return 18n.A0U(mgl, ", imagineType=", sbA0w);
    }
}
