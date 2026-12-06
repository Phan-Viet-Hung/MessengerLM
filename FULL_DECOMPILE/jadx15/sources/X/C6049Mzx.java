package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mzx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6049Mzx implements NT1 {
    public int A00;
    public int A01;
    public 1Rt A02;
    public 7HS A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public Function0 A07;
    public boolean A08;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NT1
    public Integer DXL() throws 0Up {
        switch (this.A05.intValue()) {
            case 0:
                return 0Rv.A00;
            case TonePalette.NEUTRAL /* 1 */:
                return 0Rv.A01;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 0Rv.A0N;
            case 3:
                return 0Rv.A0j;
            case 4:
                return 0Rv.A0C;
            case 5:
                return 0Rv.A0Y;
            case 6:
                return 0Rv.A0u;
            default:
                throw 18k.A1A();
        }
    }

    @Override // X.NT1
    public /* bridge */ /* synthetic */ Object DYe(NT0 nt0) {
        csz.A0f(nt0);
        7HS r2 = this.A03;
        String str = this.A06;
        int i = this.A01;
        return new Gad(this.A02, r2, this.A04, Integer.valueOf(i), str, C6609NOg.A01(this, 47), this.A00, 1, this.A08);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6049Mzx) {
                C6049Mzx c6049Mzx = (C6049Mzx) obj;
                if (this.A03 != c6049Mzx.A03 || this.A00 != c6049Mzx.A00 || !csz.areEqual(this.A07, c6049Mzx.A07) || !csz.areEqual(this.A06, c6049Mzx.A06) || !csz.areEqual(this.A04, c6049Mzx.A04) || this.A01 != c6049Mzx.A01 || this.A05 != c6049Mzx.A05 || !csz.areEqual(this.A02, c6049Mzx.A02) || this.A08 != c6049Mzx.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (((002.A06(this.A06, 002.A05(this.A07, (18k.A07(this.A03) + this.A00) * 31)) + 002.A04(this.A04)) * 31) + this.A01) * 31;
        Integer num = this.A05;
        return 2n6.A02(this.A08, 002.A05(this.A02, AbstractC1603L6w.A05(num, MUW.A00(num), iA06)));
    }

    public String toString() {
        7HS r1 = this.A03;
        int i = this.A00;
        Function0 function0 = this.A07;
        String str = this.A06;
        Integer num = this.A04;
        int i2 = this.A01;
        Integer num2 = this.A05;
        1Rt r3 = this.A02;
        boolean z = this.A08;
        StringBuilder sbA0t = 001.A0t(r1, "MetaAiFilledIconButtonTextInputAddOn(iconName=");
        sbA0t.append(", cornerRadiusDp=");
        sbA0t.append(i);
        AbstractC1604L6x.A1J(sbA0t, function0);
        AbstractC1604L6x.A1U(sbA0t, str);
        sbA0t.append(", buttonBackgroundColor=");
        sbA0t.append(num);
        sbA0t.append(", iconTintColor=");
        sbA0t.append(i2);
        sbA0t.append(", visibilityRule=");
        sbA0t.append(num2 != null ? MUW.A00(num2) : "null");
        sbA0t.append(", style=");
        sbA0t.append(r3);
        return 7Bt.A0w(", isEnabled=", sbA0t, z);
    }
}
