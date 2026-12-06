package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6032Mzg implements InterfaceC7002NbV {
    public Integer A00 = 0Rv.A01;
    public Function0 A02 = null;
    public String A01 = null;

    public C6032Mzg() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NT1
    public Integer DXL() throws 0Up {
        int iIntValue = this.A00.intValue();
        if (iIntValue == 0) {
            return 0Rv.A00;
        }
        if (iIntValue == 1) {
            return 0Rv.A01;
        }
        if (iIntValue == 2) {
            return 0Rv.A0N;
        }
        throw 18k.A1A();
    }

    @Override // X.NT1
    public /* bridge */ /* synthetic */ Object DYe(NT0 nt0) {
        csz.A0f(nt0);
        adx adxVar = adx.A0a;
        EnumC4249MHy enumC4249MHy = EnumC4249MHy.OUTLINE;
        EnumC4247MHw enumC4247MHw = EnumC4247MHw.SIZE_24;
        3IL r8 = 3IL.A0h;
        String str = this.A01;
        1Rt r1 = new 1Rt((1Rt) null, (1Rx) null);
        20X r3 = 1Rt.A02;
        return new C3375Ls3(adxVar, null, enumC4247MHw, enumC4249MHy, r8, r1.A00(2Jv.A07(r3, str)).A00(20Y.A0X(r3, C6615NOm.A04(nt0, this, 28), true)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6032Mzg) {
                C6032Mzg c6032Mzg = (C6032Mzg) obj;
                if (this.A00 != c6032Mzg.A00 || !csz.areEqual(this.A02, c6032Mzg.A02) || !csz.areEqual(this.A01, c6032Mzg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "FOCUSED_AND_FILLED";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "FOCUSED_OR_FILLED";
                break;
            default:
                str = "VISIBLE";
                break;
        }
        return ((Dhk.A08(str, iIntValue) + 002.A04(this.A02)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        Function0 function0 = this.A02;
        String str2 = this.A01;
        StringBuilder sbA0v = 001.A0v("CdsClearTextTextInputAddOn(visibilityRule=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "FOCUSED_AND_FILLED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "FOCUSED_OR_FILLED";
                    break;
                default:
                    str = "VISIBLE";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0v.append(str);
        AbstractC1604L6x.A1J(sbA0v, function0);
        return 4HX.A0l(", accessibilityLabel=", str2, sbA0v);
    }
}
