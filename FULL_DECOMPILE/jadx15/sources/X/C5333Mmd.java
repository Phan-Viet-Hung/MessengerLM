package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mmd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5333Mmd {
    public final int A00;
    public final int A01;
    public final InterfaceC6677NQx A02;
    public final InterfaceC6678NQy A03;
    public final InterfaceC6678NQy A04;
    public final MCT A05;
    public final C4770MbN A06;
    public final Integer A07;
    public final Integer A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;

    public C5333Mmd(InterfaceC6677NQx interfaceC6677NQx, InterfaceC6678NQy interfaceC6678NQy, InterfaceC6678NQy interfaceC6678NQy2, MCT mct, C4770MbN c4770MbN, Integer num, Integer num2, String str, String str2, String str3, String str4, int i, int i2) {
        this.A02 = interfaceC6677NQx;
        this.A07 = num;
        this.A0B = str;
        this.A05 = mct;
        this.A01 = i;
        this.A08 = num2;
        this.A03 = interfaceC6678NQy;
        this.A04 = interfaceC6678NQy2;
        this.A0C = str2;
        this.A09 = str3;
        this.A00 = i2;
        this.A0A = str4;
        this.A06 = c4770MbN;
    }

    public static /* synthetic */ C5333Mmd A01(C5333Mmd c5333Mmd, InterfaceC6677NQx interfaceC6677NQx, InterfaceC6678NQy interfaceC6678NQy, InterfaceC6678NQy interfaceC6678NQy2, MCT mct, Integer num, Integer num2, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        InterfaceC6677NQx interfaceC6677NQx2 = interfaceC6677NQx;
        InterfaceC6678NQy interfaceC6678NQy3 = interfaceC6678NQy;
        InterfaceC6678NQy interfaceC6678NQy4 = interfaceC6678NQy2;
        MCT mct2 = mct;
        Integer num3 = num;
        Integer num4 = num2;
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        int i4 = i;
        int i5 = i2;
        if ((i3 & 1) != 0) {
            interfaceC6677NQx2 = c5333Mmd.A02;
        }
        if ((i3 & 2) != 0) {
            num3 = c5333Mmd.A07;
        }
        if ((i3 & 4) != 0) {
            str5 = c5333Mmd.A0B;
        }
        if ((i3 & 8) != 0) {
            mct2 = c5333Mmd.A05;
        }
        if ((i3 & 16) != 0) {
            i4 = c5333Mmd.A01;
        }
        if ((i3 & 32) != 0) {
            num4 = c5333Mmd.A08;
        }
        if ((i3 & 64) != 0) {
            interfaceC6678NQy3 = c5333Mmd.A03;
        }
        if ((i3 & 128) != 0) {
            interfaceC6678NQy4 = c5333Mmd.A04;
        }
        if ((i3 & 256) != 0) {
            str6 = c5333Mmd.A0C;
        }
        if ((i3 & 512) != 0) {
            str7 = c5333Mmd.A09;
        }
        if ((i3 & 1024) != 0) {
            i5 = c5333Mmd.A00;
        }
        if ((i3 & 2048) != 0) {
            str8 = c5333Mmd.A0A;
        }
        C4770MbN c4770MbN = c5333Mmd.A06;
        csz.A0n(interfaceC6677NQx2);
        csz.A0o(num3);
        ANS.A1H(interfaceC6678NQy3, interfaceC6678NQy4, str6);
        return new C5333Mmd(interfaceC6677NQx2, interfaceC6678NQy3, interfaceC6678NQy4, mct2, c4770MbN, num3, num4, str5, str6, str7, str8, i4, i5);
    }

    public static String A05(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "PREDICT";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "LOCKING";
            case 3:
                return "TAKE";
            case 4:
                return "CONFIDENCE";
            default:
                return "OVERVIEW";
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final int A06() {
        int iIntValue;
        C4770MbN c4770MbN = this.A06;
        Integer num = this.A08;
        if (num == null) {
            iIntValue = 100000;
        } else {
            iIntValue = num.intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            } else if (iIntValue > 100000) {
                iIntValue = 100000;
            }
        }
        int i = c4770MbN.A00;
        return (iIntValue / i) * i;
    }

    public final C4845Mcc A07() {
        InterfaceC6677NQx interfaceC6677NQx = this.A02;
        if (interfaceC6677NQx instanceof C6006MzG) {
            return ((C6006MzG) interfaceC6677NQx).A00;
        }
        return null;
    }

    public final boolean A08() {
        C4770MbN c4770MbN = this.A06;
        int i = this.A01;
        int iA06 = A06();
        int i2 = c4770MbN.A00;
        if (i2 > i || i > iA06 || i % i2 != 0) {
            return false;
        }
        String str = this.A0A;
        if (str == null) {
            return true;
        }
        Integer numA1Q = Skh.A1Q(str);
        return numA1Q != null && numA1Q.intValue() == i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5333Mmd) {
                C5333Mmd c5333Mmd = (C5333Mmd) obj;
                if (!this.A02.equals(c5333Mmd.A02) || this.A07 != c5333Mmd.A07 || !csz.areEqual(this.A0B, c5333Mmd.A0B) || this.A05 != c5333Mmd.A05 || this.A01 != c5333Mmd.A01 || !csz.areEqual(this.A08, c5333Mmd.A08) || !this.A03.equals(c5333Mmd.A03) || !this.A04.equals(c5333Mmd.A04) || !this.A0C.equals(c5333Mmd.A0C) || !csz.areEqual(this.A09, c5333Mmd.A09) || this.A00 != c5333Mmd.A00 || !csz.areEqual(this.A0A, c5333Mmd.A0A) || !this.A06.equals(c5333Mmd.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A02);
        Integer num = this.A07;
        return 18k.A08(this.A06, (((((002.A06(this.A0C, 002.A05(this.A04, 002.A05(this.A03, (((((((AbstractC1603L6w.A05(num, A05(num), iA07) + 18o.A03(this.A0B)) * 31) + 002.A04(this.A05)) * 31) + this.A01) * 31) + 002.A04(this.A08)) * 31))) + 18o.A03(this.A09)) * 31) + this.A00) * 31) + 4HW.A07(this.A0A)) * 31);
    }

    public String toString() {
        InterfaceC6677NQx interfaceC6677NQx = this.A02;
        Integer num = this.A07;
        String str = this.A0B;
        MCT mct = this.A05;
        int i = this.A01;
        Integer num2 = this.A08;
        InterfaceC6678NQy interfaceC6678NQy = this.A03;
        InterfaceC6678NQy interfaceC6678NQy2 = this.A04;
        String str2 = this.A0C;
        String str3 = this.A09;
        int i2 = this.A00;
        String str4 = this.A0A;
        C4770MbN c4770MbN = this.A06;
        StringBuilder sbA0t = 001.A0t(interfaceC6677NQx, "ArenaMarketSheetState(loadState=");
        sbA0t.append(", screen=");
        sbA0t.append(A05(num));
        sbA0t.append(", selectedOutcomeId=");
        sbA0t.append(str);
        sbA0t.append(", confidence=");
        sbA0t.append(mct);
        sbA0t.append(", points=");
        sbA0t.append(i);
        sbA0t.append(", walletBalance=");
        sbA0t.append(num2);
        sbA0t.append(", submitState=");
        sbA0t.append(interfaceC6678NQy);
        sbA0t.append(", takeSubmitState=");
        sbA0t.append(interfaceC6678NQy2);
        sbA0t.append(", takeText=");
        sbA0t.append(str2);
        sbA0t.append(", confirmedTradeId=");
        sbA0t.append(str3);
        sbA0t.append(", countdownSeconds=");
        sbA0t.append(i2);
        sbA0t.append(", customAmount=");
        sbA0t.append(str4);
        return 18n.A0U(c4770MbN, ", stakeRules=", sbA0t);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5333Mmd() {
        C6008MzI c6008MzI = C6008MzI.A00;
        Integer num = 0Rv.A00;
        C6010MzK c6010MzK = C6010MzK.A00;
        this(c6008MzI, c6010MzK, c6010MzK, null, C4770MbN.A02, num, null, null, "", null, null, 10, 0);
    }
}
