package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lcr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2483Lcr extends DataClassSuper {
    public float A00;
    public EnumC4146MDp A01;
    public 2JS A02;
    public 2ZX A03;
    public Float A04;
    public Float A05;
    public Integer A06;

    public C2483Lcr() {
        Integer num = 0Rv.A00;
        EnumC4146MDp enumC4146MDp = EnumC4146MDp.A02;
        2ZX r2 = 2ZX.A02;
        2JS r1 = 2JS.A04;
        this.A05 = null;
        this.A04 = null;
        this.A06 = num;
        this.A00 = 0.0f;
        this.A01 = enumC4146MDp;
        this.A03 = r2;
        this.A02 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2483Lcr) {
                C2483Lcr c2483Lcr = (C2483Lcr) obj;
                if (!csz.areEqual(this.A05, c2483Lcr.A05) || !csz.areEqual(this.A04, c2483Lcr.A04) || this.A06 != c2483Lcr.A06 || Float.compare(this.A00, c2483Lcr.A00) != 0 || this.A01 != c2483Lcr.A01 || this.A03 != c2483Lcr.A03 || this.A02 != c2483Lcr.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = ((002.A04(this.A05) * 31) + 18l.A04(this.A04)) * 31;
        int iIntValue = this.A06.intValue();
        return 18k.A08(this.A02, 002.A05(this.A03, 002.A05(this.A01, 18o.A01(Dhl.A0I(1 != iIntValue ? "TOP" : "BOTTOM", iIntValue, iA04), this.A00))));
    }
}
