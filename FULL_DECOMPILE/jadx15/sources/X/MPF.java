package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPF {
    public MJD A00;
    public MGY A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPF) {
                MPF mpf = (MPF) obj;
                if (this.A03 != mpf.A03 || !this.A00.equals(mpf.A00) || !csz.A11() || this.A01 != mpf.A01 || this.A02 != mpf.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = 2n6.A00();
        return 2n6.A02(this.A02, (002.A05(this.A01, AbstractC1600L6t.A06(002.A05(this.A00, (2n6.A03(this.A03, (1221152 + iA00) * 31) + iA00) * 31) * 31, 1231)) + iA00) * 31);
    }

    public String toString() {
        boolean z = this.A03;
        MJD mjd = this.A00;
        MGY mgy = this.A01;
        boolean z2 = this.A02;
        StringBuilder sbA0u = 18l.A0u("VoiceCardUIConfig(isSettingsHeaderButtonEnabled=", true);
        sbA0u.append(", isInfoHeaderButtonEnabled=");
        sbA0u.append(true);
        sbA0u.append(", isStudioHeaderButtonEnabled=");
        sbA0u.append(false);
        sbA0u.append(", isFullScreenEnabled=");
        sbA0u.append(z);
        sbA0u.append(", shouldShowHeader=");
        sbA0u.append(false);
        sbA0u.append(", headerAlignment=");
        sbA0u.append(mjd);
        sbA0u.append(", bottomSheetInitialHeightPercent=");
        sbA0u.append((Object) null);
        sbA0u.append(", shouldShowMetaAiDonut=");
        sbA0u.append(true);
        sbA0u.append(", navigationIconName=");
        sbA0u.append((Object) null);
        sbA0u.append(", headerIconTintColor=");
        sbA0u.append(mgy);
        sbA0u.append(", isV3VoiceCard=");
        sbA0u.append(false);
        return 7Bt.A0w(", dockWaveformInHostHeader=", sbA0u, z2);
    }
}
