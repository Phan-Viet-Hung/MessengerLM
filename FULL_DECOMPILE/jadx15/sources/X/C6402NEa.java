package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: renamed from: X.NEa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6402NEa implements InterfaceC6732NTa {
    public int A00;
    public int A01;
    public long A02;
    public C4433MPi A03;
    public C4387MNo A04;
    public MOR A05;
    public Boolean A06;
    public Boolean A07;
    public Integer A08;
    public Integer A09;
    public Long A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public List A0J;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "STARTING";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "WORKING";
            case 3:
                return "WAITING";
            case 4:
                return "NEEDS_USER";
            case 5:
                return "PAUSED";
            case 6:
                return "STOPPED";
            case 7:
                return "COMPLETED";
            case 8:
                return "FAILED";
            default:
                return "QUEUED";
        }
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "browser_task";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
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
            if (obj instanceof C6402NEa) {
                C6402NEa c6402NEa = (C6402NEa) obj;
                if (!csz.areEqual(this.A0C, c6402NEa.A0C) || !csz.areEqual(this.A0E, c6402NEa.A0E) || this.A01 != c6402NEa.A01 || this.A02 != c6402NEa.A02 || !csz.areEqual(this.A0I, c6402NEa.A0I) || !csz.areEqual(this.A0B, c6402NEa.A0B) || this.A09 != c6402NEa.A09 || !csz.areEqual(this.A0F, c6402NEa.A0F) || !csz.areEqual(this.A05, c6402NEa.A05) || this.A00 != c6402NEa.A00 || !csz.areEqual(this.A03, c6402NEa.A03) || !csz.areEqual(this.A07, c6402NEa.A07) || !csz.areEqual(this.A08, c6402NEa.A08) || !csz.areEqual(this.A06, c6402NEa.A06) || !csz.areEqual(this.A0D, c6402NEa.A0D) || !csz.areEqual(this.A0A, c6402NEa.A0A) || !csz.areEqual(this.A0H, c6402NEa.A0H) || !csz.areEqual(this.A0G, c6402NEa.A0G) || !csz.areEqual(this.A04, c6402NEa.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (002.A06(this.A0I, Dhl.A03(this.A02, (002.A06(this.A0E, 18k.A0A(this.A0C)) + this.A01) * 31)) + 18o.A03(this.A0B)) * 31;
        Integer num = this.A09;
        return ((((((((((((((((((((((AbstractC1603L6w.A05(num, A00(num), iA06) + 18o.A03(this.A0F)) * 31) + 002.A04(this.A05)) * 31) + this.A00) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A08)) * 31) + 002.A04(this.A06)) * 31) + 18o.A03(this.A0D)) * 31) + 002.A04(this.A0A)) * 31) + 18o.A03(this.A0H)) * 31) + 18o.A03(this.A0G)) * 31) + 18l.A04(this.A04);
    }

    public String toString() {
        String str = this.A0C;
        String str2 = this.A0E;
        int i = this.A01;
        long j = this.A02;
        String str3 = this.A0I;
        String str4 = this.A0B;
        Integer num = this.A09;
        String str5 = this.A0F;
        MOR mor = this.A05;
        int i2 = this.A00;
        C4433MPi c4433MPi = this.A03;
        Boolean bool = this.A07;
        Integer num2 = this.A08;
        Boolean bool2 = this.A06;
        String str6 = this.A0D;
        Long l = this.A0A;
        String str7 = this.A0H;
        String str8 = this.A0G;
        C4387MNo c4387MNo = this.A04;
        StringBuilder sbA0w = 001.A0w("BrowserTaskSectionContent(browserTaskId=", str);
        sbA0w.append(", sessionId=");
        sbA0w.append(str2);
        sbA0w.append(", version=");
        sbA0w.append(i);
        sbA0w.append(", updatedAtMs=");
        sbA0w.append(j);
        sbA0w.append(", title=");
        sbA0w.append(str3);
        sbA0w.append(", activityTitle=");
        sbA0w.append(str4);
        sbA0w.append(", state=");
        sbA0w.append(num != null ? A00(num) : "null");
        sbA0w.append(", statusLabel=");
        sbA0w.append(str5);
        sbA0w.append(", currentSite=");
        sbA0w.append(mor);
        sbA0w.append(", stepCount=");
        sbA0w.append(i2);
        sbA0w.append(", screenshot=");
        sbA0w.append(c4433MPi);
        sbA0w.append(", previewAvailable=");
        sbA0w.append(bool);
        sbA0w.append(", queuePosition=");
        sbA0w.append(num2);
        sbA0w.append(", capacityBlocked=");
        sbA0w.append(bool2);
        sbA0w.append(", controlOwner=");
        sbA0w.append(str6);
        sbA0w.append(", parkedExpiresAtMs=");
        sbA0w.append(l);
        sbA0w.append(", terminalReason=");
        sbA0w.append(str7);
        sbA0w.append(", successorCardId=");
        sbA0w.append(str8);
        return 18n.A0U(c4387MNo, ", openLink=", sbA0w);
    }
}
