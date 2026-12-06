package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6051Mzz implements InterfaceC7001NbU {
    public static final C6045Mzt A02;
    public static final C6045Mzt A03;
    public static final C6045Mzt A04;
    public static final C6045Mzt A05;
    public int A00;
    public NT1 A01;

    static {
        Integer num = 0Rv.A15;
        A03 = new C6045Mzt(3IL.A0W, num);
        3IL r2 = 3IL.A0i;
        A04 = new C6045Mzt(r2, num);
        A05 = new C6045Mzt(r2, 0Rv.A0j);
        A02 = new C6045Mzt(3IL.A0P, num);
    }

    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) {
        boolean zA1S = 18m.A1S(context, ns1);
        int iA01 = AbstractC5250Mkc.A01(3IL.A0W, ns1);
        int iA02 = AbstractC5250Mkc.A01(3IL.A0m, ns1);
        int iA03 = AbstractC5250Mkc.A01(3IL.A03, ns1);
        int iA04 = AbstractC5250Mkc.A02(ns1, 0Rv.A0A);
        C4773MbQ c4773MbQ = new C4773MbQ(zA1S ? 1 : 0, iA04, AbstractC5250Mkc.A01(3IL.A0A, ns1));
        C4773MbQ c4773MbQ2 = new C4773MbQ(zA1S ? 1 : 0, iA04, AbstractC5250Mkc.A01(3IL.A0B, ns1));
        C6045Mzt c6045Mzt = A03;
        C6045Mzt c6045Mzt2 = A04;
        int i = this.A00;
        C6045Mzt c6045Mzt3 = A05;
        C6045Mzt c6045Mzt4 = A02;
        Integer num = 0Rv.A01;
        NT1 nt1 = this.A01;
        Integer num2 = 0Rv.A00;
        MQK mqk = new MQK();
        mqk.A0M = c6045Mzt;
        mqk.A0K = c6045Mzt2;
        mqk.A0A = i;
        mqk.A0V = null;
        mqk.A01 = iA01;
        mqk.A0U = null;
        mqk.A0N = c6045Mzt3;
        mqk.A0D = 4;
        mqk.A0C = 4;
        mqk.A0E = zA1S ? 1 : 0;
        mqk.A0W = num2;
        mqk.A0Y = null;
        mqk.A0L = c6045Mzt4;
        mqk.A06 = 4;
        mqk.A05 = 4;
        mqk.A07 = zA1S ? 1 : 0;
        mqk.A08 = 10;
        mqk.A0F = 60;
        mqk.A0H = 16;
        mqk.A0I = 10;
        mqk.A04 = 16;
        mqk.A00 = 10;
        mqk.A0B = zA1S ? 1 : 0;
        mqk.A09 = iA02;
        mqk.A0P = c4773MbQ;
        mqk.A0J = iA02;
        mqk.A0Q = c4773MbQ2;
        mqk.A02 = iA03;
        mqk.A0O = c4773MbQ2;
        mqk.A0S = null;
        mqk.A0G = 12;
        mqk.A0X = num;
        mqk.A0R = nt1;
        mqk.A03 = 12;
        mqk.A0T = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mqk;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6051Mzz) {
                C6051Mzz c6051Mzz = (C6051Mzz) obj;
                if (this.A00 != c6051Mzz.A00 || !csz.A11() || !csz.areEqual(this.A01, c6051Mzz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31 * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        int i = this.A00;
        NT1 nt1 = this.A01;
        StringBuilder sbA0s = 001.A0s(i, "CdsTextInputVariant(maxLines=");
        sbA0s.append(", startAddOn=");
        sbA0s.append((Object) null);
        return 18n.A0U(nt1, ", endAddOn=", sbA0s);
    }
}
