package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEY implements InterfaceC6732NTa {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A01;
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A07;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NEY) {
                NEY ney = (NEY) obj;
                if (!csz.areEqual(this.A04, ney.A04) || !csz.areEqual(this.A05, ney.A05) || !csz.areEqual(this.A03, ney.A03) || !csz.areEqual(this.A02, ney.A02) || !csz.areEqual(this.A06, ney.A06) || !csz.areEqual(this.A00, ney.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((18k.A0A(this.A04) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A06)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A05;
        String str3 = this.A03;
        String str4 = this.A02;
        String str5 = this.A06;
        String str6 = this.A00;
        StringBuilder sbA0v = 001.A0v("ChainingSuggestionSectionContent(promptText=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        sbA0v.append(", imageUri=");
        sbA0v.append(str3);
        sbA0v.append(", externalConversationId=");
        sbA0v.append(str4);
        sbA0v.append(", topic=");
        sbA0v.append(str5);
        return 4HX.A0l(", cardId=", str6, sbA0v);
    }
}
