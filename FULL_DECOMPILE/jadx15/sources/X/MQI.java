package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQI {
    public long A00;
    public 7HZ A01;
    public 6VF A02;
    public MPF A03;
    public Boolean A04;
    public Boolean A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public Fuk A0I;
    public Fuk A0J;
    public Fuk A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQI) {
                MQI mqi = (MQI) obj;
                if (this.A00 != mqi.A00 || !csz.areEqual(this.A0G, mqi.A0G) || !csz.areEqual(this.A0E, mqi.A0E) || !csz.areEqual(this.A0H, mqi.A0H) || !csz.areEqual(this.A0D, mqi.A0D) || !csz.areEqual(this.A0A, mqi.A0A) || !csz.areEqual(this.A07, mqi.A07) || !csz.areEqual(this.A03, mqi.A03) || !csz.areEqual(this.A0K, mqi.A0K) || this.A02 != mqi.A02 || this.A0L != mqi.A0L || !csz.areEqual(this.A0F, mqi.A0F) || this.A0P != mqi.A0P || this.A0N != mqi.A0N || this.A0O != mqi.A0O || !csz.areEqual(this.A0B, mqi.A0B) || this.A0M != mqi.A0M || this.A0Q != mqi.A0Q || this.A01 != mqi.A01 || !csz.areEqual(this.A06, mqi.A06) || !csz.areEqual(this.A04, mqi.A04) || !csz.areEqual(this.A0C, mqi.A0C) || this.A0S != mqi.A0S || !csz.areEqual(this.A08, mqi.A08) || !csz.areEqual(this.A09, mqi.A09) || !csz.areEqual(this.A05, mqi.A05) || !csz.A11() || !csz.areEqual(this.A0I, mqi.A0I) || !csz.areEqual(this.A0J, mqi.A0J) || this.A0R != mqi.A0R) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0R, ((((AbstractC1600L6t.A06((((2n6.A03(this.A0S, AbstractC1600L6t.A06((((((002.A05(this.A01, 2n6.A03(this.A0Q, 2n6.A03(this.A0M, (2n6.A03(this.A0O, 2n6.A03(this.A0N, 2n6.A03(this.A0P, (2n6.A03(this.A0L, 002.A05(this.A02, 002.A05(this.A0K, 002.A05(this.A03, 002.A06(this.A07, 002.A06(this.A0A, 002.A06(this.A0D, 002.A06(this.A0H, 002.A06(this.A0E, (7Bt.A04(this.A00) + 18o.A03(this.A0G)) * 31))))))))) + 18o.A03(this.A0F)) * 31))) + 18o.A03(this.A0B)) * 31))) + 2n6.A00()) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A04)) * 31, 18o.A03(this.A0C))) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A09)) * 31, 002.A04(this.A05)) * 31 * 31) + 002.A04(this.A0I)) * 31) + 18l.A04(this.A0J)) * 31);
    }

    public String toString() {
        long j = this.A00;
        String str = this.A0G;
        String str2 = this.A0E;
        String str3 = this.A0H;
        String str4 = this.A0D;
        String str5 = this.A0A;
        String str6 = this.A07;
        MPF mpf = this.A03;
        Fuk fuk = this.A0K;
        6VF r0 = this.A02;
        boolean z = this.A0L;
        String str7 = this.A0F;
        boolean z2 = this.A0P;
        boolean z3 = this.A0N;
        boolean z4 = this.A0O;
        String str8 = this.A0B;
        boolean z5 = this.A0M;
        boolean z6 = this.A0Q;
        7HZ r1 = this.A01;
        String str9 = this.A06;
        Boolean bool = this.A04;
        String str10 = this.A0C;
        boolean z7 = this.A0S;
        String str11 = this.A08;
        String str12 = this.A09;
        Boolean bool2 = this.A05;
        Fuk fuk2 = this.A0I;
        Fuk fuk3 = this.A0J;
        boolean z8 = this.A0R;
        StringBuilder sbA0t = 18l.A0t("VoiceCardParams(metaAiId=", j);
        AbstractC1604L6x.A1P(sbA0t, str);
        sbA0t.append(", referrerSurfaceEntryPoint=");
        sbA0t.append(str2);
        sbA0t.append(", threadSessionId=");
        sbA0t.append(str3);
        sbA0t.append(7Bq.A00(654));
        sbA0t.append(str4);
        AbstractC1604L6x.A1A(", creationSessionId=", str5, str6, sbA0t);
        sbA0t.append(", uiConfig=");
        sbA0t.append(mpf);
        sbA0t.append(", slideOffsetStateFlow=");
        sbA0t.append(fuk);
        sbA0t.append(", initialVoiceState=");
        sbA0t.append(r0);
        sbA0t.append(", delegateConnectionOnInvisible=");
        sbA0t.append(z);
        sbA0t.append(", referrerSurfaceEntryPointMetaData=");
        sbA0t.append(str7);
        sbA0t.append(", enableForegroundService=");
        sbA0t.append(z2);
        sbA0t.append(", enableContextualAwareness=");
        sbA0t.append(z3);
        sbA0t.append(", enableFeedContextualAwareness=");
        sbA0t.append(z4);
        sbA0t.append(", proactiveVoicePrompt=");
        sbA0t.append(str8);
        sbA0t.append(", disconnectOnPause=");
        sbA0t.append(z5);
        sbA0t.append(", endSessionOnMicAccessLoss=");
        sbA0t.append(z6);
        sbA0t.append(", aIAgentEntryPoint=");
        sbA0t.append(r1);
        sbA0t.append(", startWithVideo=");
        sbA0t.append(false);
        sbA0t.append(", bizAgentAdId=");
        sbA0t.append(str9);
        sbA0t.append(", isAutoStart=");
        sbA0t.append(bool);
        sbA0t.append(", profilePictureUrl=");
        sbA0t.append(str10);
        sbA0t.append(", lsThreadType=");
        sbA0t.append((Object) null);
        sbA0t.append(7Bq.A00(665));
        sbA0t.append(z7);
        sbA0t.append(", convoStarterPrompt=");
        sbA0t.append(str11);
        sbA0t.append(", convoStarterPromptId=");
        sbA0t.append(str12);
        sbA0t.append(", shouldCreateUserThread=");
        sbA0t.append(bool2);
        sbA0t.append(", voiceSessionTimerFlow=");
        sbA0t.append((Object) null);
        sbA0t.append(", gpsLatitude=");
        sbA0t.append((String) null);
        sbA0t.append(", gpsLongitude=");
        sbA0t.append((String) null);
        sbA0t.append(", attachmentUploadsFlow=");
        sbA0t.append(fuk2);
        sbA0t.append(", captionDeckAppearanceFlow=");
        sbA0t.append(fuk3);
        return 7Bt.A0w(", isVoiceSessionReattach=", sbA0t, z8);
    }
}
