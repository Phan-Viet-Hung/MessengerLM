package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQG {
    public int A00;
    public MNG A01;
    public MPM A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Yod A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQG) {
                MQG mqg = (MQG) obj;
                if (!csz.areEqual(this.A07, mqg.A07) || !csz.areEqual(this.A06, mqg.A06) || !csz.areEqual(this.A0B, mqg.A0B) || this.A0H != mqg.A0H || this.A00 != mqg.A00 || this.A0K != mqg.A0K || !csz.areEqual(this.A02, mqg.A02) || !csz.areEqual(this.A09, mqg.A09) || !csz.areEqual(this.A0A, mqg.A0A) || !csz.areEqual(this.A05, mqg.A05) || !csz.areEqual(this.A03, mqg.A03) || !csz.areEqual(this.A04, mqg.A04) || !csz.areEqual(this.A0C, mqg.A0C) || this.A0I != mqg.A0I || this.A0G != mqg.A0G || !csz.areEqual(this.A01, mqg.A01) || !csz.areEqual(this.A0E, mqg.A0E) || !csz.areEqual(this.A08, mqg.A08) || !csz.areEqual(this.A0F, mqg.A0F) || !csz.areEqual(this.A0D, mqg.A0D) || !csz.A11() || this.A0J != mqg.A0J) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0J, AbstractC1600L6t.A06((((((((2n6.A03(this.A0G, 2n6.A03(this.A0I, (((((((((002.A06(this.A09, 002.A05(this.A02, 2n6.A03(this.A0K, (2n6.A03(this.A0H, 002.A06(this.A0B, 002.A06(this.A06, 18k.A0A(this.A07)))) + this.A00) * 31))) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A0C)) * 31)) + 002.A04(this.A01)) * 31) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A08)) * 31) + 002.A04(this.A0F)) * 31, 18o.A03(this.A0D)));
    }

    public String toString() {
        String str = this.A07;
        String str2 = this.A06;
        String str3 = this.A0B;
        boolean z = this.A0H;
        int i = this.A00;
        boolean z2 = this.A0K;
        MPM mpm = this.A02;
        String str4 = this.A09;
        String str5 = this.A0A;
        String str6 = this.A05;
        String str7 = this.A03;
        String str8 = this.A04;
        String str9 = this.A0C;
        boolean z3 = this.A0I;
        boolean z4 = this.A0G;
        MNG mng = this.A01;
        String str10 = this.A0E;
        String str11 = this.A08;
        Yod yod = this.A0F;
        String str12 = this.A0D;
        boolean z5 = this.A0J;
        StringBuilder sbA0w = 001.A0w("AiPersona(id=", str);
        sbA0w.append(", conversationBotId=");
        sbA0w.append(str2);
        sbA0w.append(", publishedVersionId=");
        sbA0w.append(str3);
        sbA0w.append(", isMetaCreated=");
        sbA0w.append(z);
        sbA0w.append(", socialMessagesCount=");
        sbA0w.append(i);
        sbA0w.append(", isVerified=");
        sbA0w.append(z2);
        sbA0w.append(", personaCreator=");
        sbA0w.append(mpm);
        sbA0w.append(", name=");
        sbA0w.append(str4);
        sbA0w.append(", profileImageUrl=");
        sbA0w.append(str5);
        sbA0w.append(", backgroundImageUrl=");
        sbA0w.append(str6);
        sbA0w.append(", animatedBackgroundImageUrl=");
        sbA0w.append(str7);
        sbA0w.append(", animatedForegroundImageUrl=");
        sbA0w.append(str8);
        sbA0w.append(", tagline=");
        sbA0w.append(str9);
        sbA0w.append(", isParody=");
        sbA0w.append(z3);
        sbA0w.append(", isEmbodimentEnabled=");
        sbA0w.append(z4);
        sbA0w.append(", msgrMessagingData=");
        sbA0w.append(mng);
        sbA0w.append(", yourAiStatus=");
        sbA0w.append(str10);
        sbA0w.append(", lastMessage=");
        sbA0w.append(str11);
        sbA0w.append(", textColorGradientList=");
        sbA0w.append(yod);
        sbA0w.append(", videoIntroSourceImageUri=");
        sbA0w.append(str12);
        sbA0w.append(", embodimentSourceImageUri=");
        sbA0w.append((String) null);
        return 7Bt.A0w(", isPosingAsProfessional=", sbA0w, z5);
    }
}
