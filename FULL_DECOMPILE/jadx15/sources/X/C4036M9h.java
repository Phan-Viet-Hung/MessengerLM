package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M9h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4036M9h extends AbstractC4298MJv {
    public final 7HS A00;
    public final MGY A01;
    public final MGY A02;
    public final MGT A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final Function0 A07;
    public final boolean A08;
    public final MGU A09;
    public final MGW A0A;
    public final MGW A0B;
    public final MGX A0C;
    public final MGX A0D;

    public C4036M9h(7HS r2, MGY mgy, MGY mgy2, MGT mgt, MGU mgu, MGW mgw, MGW mgw2, MGX mgx, MGX mgx2, Integer num, Integer num2, String str, Function0 function0, boolean z) {
        18m.A1B(r2, function0, mgy);
        csz.A0h(mgy2);
        super.A00 = mgu;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = r2;
        this.A07 = function0;
        this.A06 = str;
        this.A01 = mgy;
        this.A02 = mgy2;
        this.A03 = mgt;
        this.A0D = mgx;
        this.A0C = mgx2;
        this.A0B = mgw;
        this.A0A = mgw2;
        this.A09 = mgu;
        this.A05 = num;
        this.A08 = z;
        this.A04 = num2;
    }

    public static final 1Rt A00(InterfaceC7005Nba interfaceC7005Nba, C4036M9h c4036M9h) {
        long jA03 = Fv3.A03(interfaceC7005Nba.FvB(MGX.A2O));
        20X r3 = 1Rt.A02;
        1Rt r2 = 2H1.A0Y(2H1.A0w(Fv6.A0J(r3, interfaceC7005Nba.FuR(c4036M9h.A0A)), 1S9.A06(Fv3.A03(interfaceC7005Nba.FvB(c4036M9h.A0D))), 1S9.A06(jA03), 1S9.A06(Fv3.A03(interfaceC7005Nba.FvB(c4036M9h.A0C))), 1S9.A06(jA03)), Fv7.A0w(interfaceC7005Nba.FvB(MGX.A2M)), Fv7.A0w(interfaceC7005Nba.FvB(MGX.A2L)));
        MGW mgw = c4036M9h.A0B;
        return mgw != null ? r2.A00(Fv5.A0P(r3, interfaceC7005Nba.FuR(mgw))) : r2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4036M9h) {
                C4036M9h c4036M9h = (C4036M9h) obj;
                if (this.A00 != c4036M9h.A00 || !csz.areEqual(this.A07, c4036M9h.A07) || !csz.areEqual(this.A06, c4036M9h.A06) || this.A01 != c4036M9h.A01 || this.A02 != c4036M9h.A02 || this.A03 != c4036M9h.A03 || this.A0D != c4036M9h.A0D || this.A0C != c4036M9h.A0C || this.A0B != c4036M9h.A0B || this.A0A != c4036M9h.A0A || this.A09 != c4036M9h.A09 || this.A05 != c4036M9h.A05 || this.A08 != c4036M9h.A08 || this.A04 != c4036M9h.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = 002.A05(this.A09, 002.A05(this.A0A, (002.A05(this.A0C, 002.A05(this.A0D, 002.A05(this.A03, 002.A05(this.A02, 002.A05(this.A01, 002.A06(this.A06, 002.A05(this.A07, 18k.A07(this.A00)))))))) + 002.A04(this.A0B)) * 31));
        Integer num = this.A05;
        return 2n6.A03(this.A08, AbstractC1603L6w.A05(num, MUW.A00(num), iA05)) + AbstractC4941MeB.A00(this.A04);
    }

    public String toString() {
        7HS r1 = this.A00;
        Function0 function0 = this.A07;
        String str = this.A06;
        MGY mgy = this.A01;
        MGY mgy2 = this.A02;
        MGT mgt = this.A03;
        MGX mgx = this.A0D;
        MGX mgx2 = this.A0C;
        MGW mgw = this.A0B;
        MGW mgw2 = this.A0A;
        MGU mgu = this.A09;
        Integer num = this.A05;
        boolean z = this.A08;
        Integer num2 = this.A04;
        StringBuilder sbA0t = 001.A0t(r1, "MetaAIIconButtonTextInputAddOnModel(iconName=");
        AbstractC1604L6x.A1J(sbA0t, function0);
        AbstractC1604L6x.A1U(sbA0t, str);
        sbA0t.append(", buttonBackgroundColor=");
        sbA0t.append(mgy);
        sbA0t.append(", iconTintColor=");
        sbA0t.append(mgy2);
        sbA0t.append(", cornerRadius=");
        sbA0t.append(mgt);
        sbA0t.append(", paddingStart=");
        sbA0t.append(mgx);
        sbA0t.append(", paddingEnd=");
        sbA0t.append(mgx2);
        sbA0t.append(", width=");
        sbA0t.append(mgw);
        sbA0t.append(", height=");
        sbA0t.append(mgw2);
        sbA0t.append(", isContainedInTextInput=");
        sbA0t.append(mgu);
        sbA0t.append(", visibilityRule=");
        sbA0t.append(num != null ? MUW.A00(num) : "null");
        sbA0t.append(", isEnabled=");
        sbA0t.append(z);
        sbA0t.append(", verticalAlignment=");
        return AbstractC1602L6v.A16(AbstractC4941MeB.A01(num2), sbA0t);
    }
}
