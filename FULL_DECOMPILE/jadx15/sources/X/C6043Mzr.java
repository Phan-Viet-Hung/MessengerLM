package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mzr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6043Mzr implements InterfaceC6998NbR {
    public 3IL A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;

    @Override // X.NSW
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C4848Mcf FZM(Context context, NS1 ns1) {
        boolean zA1S = 18m.A1S(context, ns1);
        Integer num = this.A03;
        if (num == null) {
            num = 0Rv.A00;
        }
        int iA00 = (int) AbstractC5250Mkc.A00(MGQ.A09, ns1);
        3IL r1 = this.A00;
        if (r1 == null) {
            r1 = 3IL.A0W;
        }
        C6045Mzt c6045Mzt = new C6045Mzt(r1, 0Rv.A15);
        Integer num2 = this.A02;
        3IL r4 = 3IL.A0i;
        Integer num3 = 0Rv.A00;
        C6045Mzt c6045Mzt2 = new C6045Mzt(r4, num3);
        Integer num4 = this.A01;
        C6045Mzt c6045Mzt3 = new C6045Mzt(r4, 0Rv.A0j);
        Integer num5 = 0Rv.A01;
        return new C4848Mcf(new Y8J(num3, num5, num5), c6045Mzt, c6045Mzt2, c6045Mzt3, num2, 5, 5, num4, 5, 5, null, 5, 5, num5, num3, num, num5, zA1S ? 1 : 0, zA1S ? 1 : 0, zA1S ? 1 : 0, 52, 12, 12, 12, iA00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6043Mzr) {
                C6043Mzr c6043Mzr = (C6043Mzr) obj;
                if (!csz.areEqual(this.A02, c6043Mzr.A02) || this.A00 != c6043Mzr.A00 || !csz.areEqual(this.A01, c6043Mzr.A01) || !csz.A11() || this.A03 != c6043Mzr.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = AbstractC1600L6t.A06(((002.A04(this.A02) * 31) + 002.A04(this.A00)) * 31, 002.A04(this.A01)) * 31 * 31;
        Integer num = this.A03;
        return iA06 + (num != null ? AbstractC4940MeA.A00(num) : 0);
    }

    public String toString() {
        Integer num = this.A02;
        3IL r5 = this.A00;
        Integer num2 = this.A01;
        Integer num3 = this.A03;
        StringBuilder sbA0t = 001.A0t(num, "CdsListCellVariant(headlineMaxLinesOverride=");
        sbA0t.append(", headlineTextColorOverride=");
        sbA0t.append(r5);
        sbA0t.append(", bodyMaxLinesOverride=");
        sbA0t.append(num2);
        sbA0t.append(", bodyTextColorOverride=");
        sbA0t.append((Object) null);
        sbA0t.append(", metaMaxLinesOverride=");
        sbA0t.append((Object) null);
        sbA0t.append(", metaTextColorOverride=");
        sbA0t.append((Object) null);
        sbA0t.append(", startAddOnVerticalAlignmentOverride=");
        return AbstractC1602L6v.A16(AbstractC4940MeA.A01(num3), sbA0t);
    }
}
