package X;

import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mhm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5147Mhm {
    public final int A00;
    public final TextUtils.TruncateAt A01;
    public final 1Rt A02;
    public final 2Qs A03;
    public final MCS A04;
    public final CharSequence A05;
    public final Integer A06;
    public final boolean A07;

    public C5147Mhm(TextUtils.TruncateAt truncateAt, 1Rt r2, 2Qs r3, MCS mcs, CharSequence charSequence, Integer num, int i, boolean z) {
        csz.A0o(num);
        csz.A0f(mcs);
        csz.A0l(r2);
        this.A05 = charSequence;
        this.A06 = num;
        this.A04 = mcs;
        this.A03 = r3;
        this.A00 = i;
        this.A01 = truncateAt;
        this.A07 = z;
        this.A02 = r2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "BODY_1";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "BODY_1_EMPHASIZED";
            case 3:
                return "SECTION_HEADING";
            case 4:
                return 4HV.A00(434);
            case 5:
                return "OUTCOME_LABEL";
            case 6:
                return "BODY_EMPHASIZED";
            case 7:
                return Nc0.A00(47);
            case 8:
                return "METADATA_EMPHASIZED";
            case 9:
                return "CAPTION";
            case 10:
                return "CAPTION_EMPHASIZED";
            case 11:
                return "PERCENTAGE";
            case 12:
                return "SUPPORTING_VALUE";
            case 13:
                return "CHART_LABEL";
            case 14:
                return "TICKET_TITLE";
            default:
                return "TITLE_1";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5147Mhm) {
                C5147Mhm c5147Mhm = (C5147Mhm) obj;
                if (!csz.areEqual(this.A05, c5147Mhm.A05) || this.A06 != c5147Mhm.A06 || this.A04 != c5147Mhm.A04 || this.A03 != c5147Mhm.A03 || this.A00 != c5147Mhm.A00 || this.A01 != c5147Mhm.A01 || this.A07 != c5147Mhm.A07 || !this.A02.equals(c5147Mhm.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 002.A04(this.A05) * 31;
        Integer num = this.A06;
        return 18k.A08(this.A02, 2n6.A03(this.A07, (((((002.A05(this.A04, AbstractC1603L6w.A05(num, A00(num), iA04)) + 002.A04(this.A03)) * 31) + this.A00) * 31) + 18l.A04(this.A01)) * 31) * 31);
    }

    public String toString() {
        CharSequence charSequence = this.A05;
        Integer num = this.A06;
        MCS mcs = this.A04;
        2Qs r7 = this.A03;
        int i = this.A00;
        TextUtils.TruncateAt truncateAt = this.A01;
        boolean z = this.A07;
        1Rt r2 = this.A02;
        StringBuilder sbA0t = 001.A0t(charSequence, "ArenaFoaLabelProps(text=");
        sbA0t.append(", typography=");
        sbA0t.append(A00(num));
        sbA0t.append(", color=");
        sbA0t.append(mcs);
        sbA0t.append(", alignment=");
        sbA0t.append(r7);
        sbA0t.append(", maxLines=");
        sbA0t.append(i);
        sbA0t.append(", ellipsize=");
        sbA0t.append(truncateAt);
        sbA0t.append(", includeFontPadding=");
        sbA0t.append(z);
        sbA0t.append(18j.A00(1112));
        sbA0t.append(0);
        return 18n.A0U(r2, ", style=", sbA0t);
    }
}
