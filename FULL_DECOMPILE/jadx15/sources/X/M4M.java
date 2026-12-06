package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4M extends MYH {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4M) {
                M4M m4m = (M4M) obj;
                if (!csz.areEqual(this.A03, m4m.A03) || !csz.areEqual(this.A00, m4m.A00) || !csz.areEqual(this.A02, m4m.A02) || !csz.areEqual(this.A04, m4m.A04) || !csz.areEqual(this.A01, m4m.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A02, (18k.A0A(this.A03) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A04)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A00;
        String str3 = this.A02;
        String str4 = this.A04;
        String str5 = this.A01;
        StringBuilder sbA0w = 001.A0w("AiHomeRecentChatItem(personaId=", str);
        sbA0w.append(", botId=");
        AbstractC1604L6x.A1C(str2, str3, sbA0w);
        sbA0w.append(", profileImageUrl=");
        sbA0w.append(str4);
        return 4HX.A0l(", lastMessageText=", str5, sbA0w);
    }
}
