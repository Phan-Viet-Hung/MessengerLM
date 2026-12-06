package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ2 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ2) {
                MQ2 mq2 = (MQ2) obj;
                if (!csz.areEqual(this.A07, mq2.A07) || !csz.areEqual(this.A08, mq2.A08) || !csz.areEqual(this.A00, mq2.A00) || !csz.areEqual(this.A05, mq2.A05) || !csz.areEqual(this.A06, mq2.A06) || !csz.areEqual(this.A02, mq2.A02) || !csz.areEqual(this.A04, mq2.A04) || !csz.areEqual(this.A03, mq2.A03) || !csz.areEqual(this.A01, mq2.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((002.A06(this.A05, 002.A06(this.A00, ((18o.A03(this.A07) * 31) + 18o.A03(this.A08)) * 31)) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A07;
        String str2 = this.A08;
        String str3 = this.A00;
        String str4 = this.A05;
        String str5 = this.A06;
        String str6 = this.A02;
        String str7 = this.A04;
        String str8 = this.A03;
        String str9 = this.A01;
        StringBuilder sbA0w = 001.A0w("EditCanvasSuggestionItem(promptId=", str);
        sbA0w.append(", promptSuperscript=");
        sbA0w.append(str2);
        AbstractC1604L6x.A13(", displayPrompt=", str3, str4, sbA0w);
        AbstractC1604L6x.A14(", promptFbt=", str5, str6, sbA0w);
        sbA0w.append(", mediaType=");
        sbA0w.append(str7);
        sbA0w.append(", imagineType=");
        sbA0w.append(str8);
        return 4HX.A0l(", effectType=", str9, sbA0w);
    }
}
