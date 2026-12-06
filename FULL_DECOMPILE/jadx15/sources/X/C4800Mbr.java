package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4800Mbr {
    public Float A00;
    public Float A01;
    public Integer A02;
    public Integer A03;
    public String A04;

    public static final C4800Mbr A00(C3984M7h c3984M7h) {
        csz.A0n(c3984M7h);
        C4834McQ c4834McQ = c3984M7h.A00;
        String strA12 = c4834McQ.A08;
        if ((strA12 == null || QJX.A19(strA12)) && ((strA12 = 4HW.A12(c4834McQ.A09)) == null || strA12.length() <= 0)) {
            return null;
        }
        Integer num = c4834McQ.A05;
        Integer num2 = c4834McQ.A04;
        Float f = c4834McQ.A02;
        Float f2 = c4834McQ.A03;
        C4800Mbr c4800Mbr = new C4800Mbr();
        c4800Mbr.A04 = strA12;
        c4800Mbr.A03 = num;
        c4800Mbr.A02 = num2;
        c4800Mbr.A00 = f;
        c4800Mbr.A01 = f2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4800Mbr;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4800Mbr) {
                C4800Mbr c4800Mbr = (C4800Mbr) obj;
                if (!csz.areEqual(this.A04, c4800Mbr.A04) || !csz.areEqual(this.A03, c4800Mbr.A03) || !csz.areEqual(this.A02, c4800Mbr.A02) || !csz.areEqual(this.A00, c4800Mbr.A00) || !csz.areEqual(this.A01, c4800Mbr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((18k.A0A(this.A04) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str = this.A04;
        Integer num = this.A03;
        Integer num2 = this.A02;
        Float f = this.A00;
        Float f2 = this.A01;
        StringBuilder sbA0w = 001.A0w("InlineLatexModelCacheKey(contentIdentity=", str);
        sbA0w.append(", imageWidth=");
        sbA0w.append(num);
        sbA0w.append(", imageHeight=");
        sbA0w.append(num2);
        sbA0w.append(", fontHeight=");
        sbA0w.append(f);
        return 18n.A0U(f2, ", padding=", sbA0w);
    }
}
