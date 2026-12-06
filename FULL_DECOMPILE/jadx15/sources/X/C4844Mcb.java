package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mcb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4844Mcb {
    public boolean A04 = true;
    public boolean A05 = true;
    public boolean A06 = true;
    public boolean A0B = true;
    public boolean A0E = false;
    public boolean A0C = false;
    public boolean A0I = true;
    public boolean A0K = false;
    public boolean A0F = false;
    public boolean A0H = false;
    public long A00 = 350;
    public boolean A09 = false;
    public boolean A0G = false;
    public boolean A03 = false;
    public boolean A0A = false;
    public String A01 = null;
    public boolean A07 = false;
    public boolean A08 = false;
    public boolean A02 = false;
    public boolean A0D = false;
    public boolean A0J = false;

    public C4844Mcb() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4844Mcb) {
                C4844Mcb c4844Mcb = (C4844Mcb) obj;
                if (this.A04 != c4844Mcb.A04 || this.A05 != c4844Mcb.A05 || this.A06 != c4844Mcb.A06 || this.A0B != c4844Mcb.A0B || this.A0E != c4844Mcb.A0E || this.A0C != c4844Mcb.A0C || this.A0I != c4844Mcb.A0I || this.A0K != c4844Mcb.A0K || this.A0F != c4844Mcb.A0F || this.A0H != c4844Mcb.A0H || this.A00 != c4844Mcb.A00 || this.A09 != c4844Mcb.A09 || this.A0G != c4844Mcb.A0G || this.A03 != c4844Mcb.A03 || this.A0A != c4844Mcb.A0A || !csz.areEqual(this.A01, c4844Mcb.A01) || this.A07 != c4844Mcb.A07 || this.A08 != c4844Mcb.A08 || this.A02 != c4844Mcb.A02 || this.A0D != c4844Mcb.A0D || this.A0J != c4844Mcb.A0J) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0J, 2n6.A03(this.A0D, 2n6.A03(this.A02, 2n6.A03(this.A08, 2n6.A03(this.A07, (2n6.A03(this.A0A, 2n6.A03(this.A03, 2n6.A03(this.A0G, 2n6.A03(this.A09, (2n6.A03(this.A0H, 2n6.A03(this.A0F, 2n6.A03(this.A0K, 2n6.A03(this.A0I, 2n6.A03(this.A0C, 2n6.A03(this.A0E, 2n6.A03(this.A0B, 2n6.A03(this.A06, 2n6.A03(this.A05, 4HW.A0A(this.A04)))))))))) + ((int) this.A00)) * 31)))) + 18o.A03(this.A01)) * 31)))));
    }

    public String toString() {
        boolean z = this.A04;
        boolean z2 = this.A05;
        boolean z3 = this.A06;
        boolean z4 = this.A0B;
        boolean z5 = this.A0E;
        boolean z6 = this.A0C;
        boolean z7 = this.A0I;
        boolean z8 = this.A0K;
        boolean z9 = this.A0F;
        boolean z10 = this.A0H;
        long j = this.A00;
        boolean z11 = this.A09;
        boolean z12 = this.A0G;
        boolean z13 = this.A03;
        boolean z14 = this.A0A;
        String str = this.A01;
        boolean z15 = this.A07;
        boolean z16 = this.A08;
        boolean z17 = this.A02;
        boolean z18 = this.A0D;
        boolean z19 = this.A0J;
        StringBuilder sbA0u = 18l.A0u("VoiceCardFeatureEnabledParams(isBotInstructionEnabled=", z);
        sbA0u.append(", isBotTranscriptionEnabled=");
        sbA0u.append(z2);
        sbA0u.append(", isBottomRowButtonsEnabled=");
        sbA0u.append(z3);
        sbA0u.append(", isListeningIndicatorEnabled=");
        sbA0u.append(z4);
        sbA0u.append(", isMetaAiEmbodimentEnabled=");
        sbA0u.append(z5);
        sbA0u.append(", isLlama4VoiceEnabled=");
        sbA0u.append(z6);
        sbA0u.append(", isUserTranscriptionEnabled=");
        sbA0u.append(z7);
        sbA0u.append(", isVoiceTextHintsEnabled=");
        sbA0u.append(z8);
        sbA0u.append(", isNewTranscriptsDesignEnabled=");
        sbA0u.append(z9);
        sbA0u.append(", isOutputTranscriptionAnimationEnabled=");
        sbA0u.append(z10);
        sbA0u.append(", transcriptionAnimationWordIntervalMs=");
        sbA0u.append(j);
        sbA0u.append(", isConversationStartersEnabled=");
        sbA0u.append(z11);
        sbA0u.append(", isNewVoiceModeDesignEnabled=");
        sbA0u.append(z12);
        sbA0u.append(", isAutoScrollBotTranscriptionEnabled=");
        sbA0u.append(z13);
        sbA0u.append(", isHybridModeEnabled=");
        sbA0u.append(z14);
        sbA0u.append(", profilePictureUrl=");
        sbA0u.append(str);
        sbA0u.append(", isCallControlsEnabled=");
        sbA0u.append(z15);
        sbA0u.append(", isConversationStarterRedesignEnabled=");
        sbA0u.append(z16);
        sbA0u.append(", isAudioBarsEnabled=");
        sbA0u.append(z17);
        sbA0u.append(", isMaiv2Enabled=");
        sbA0u.append(z18);
        return 7Bt.A0w(", isVoiceAttachmentsEnabled=", sbA0u, z19);
    }
}
