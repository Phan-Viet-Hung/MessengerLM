package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mzl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6037Mzl implements InterfaceC6996NbP {
    public MGY A00;
    public MGY A01;
    public Integer A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) throws 0Up {
        AbstractC4253MIc abstractC4253MIc;
        boolean zA1Q = 18m.A1Q(context, ns1);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1);
        MGV mgv = MGV.A0Y;
        MGY mgy = this.A01;
        if (mgy == null) {
            mgy = MGY.A2U;
        }
        C6046Mzu c6046Mzu = new C6046Mzu(mgy, mgv, null, null, false, false);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            abstractC4253MIc = M3R.A00;
        } else {
            if (iIntValue != zA1Q) {
                throw 18k.A1A();
            }
            abstractC4253MIc = M3Q.A00;
        }
        int iFvB = (int) interfaceC7005NbaA00.FvB(MGX.A07);
        Integer numA0w = AbstractC1600L6t.A0w();
        int iFuR = (int) interfaceC7005NbaA00.FuR(MGW.A08);
        MGY mgy2 = this.A00;
        if (mgy2 == null) {
            mgy2 = MGY.A3c;
        }
        return new C4841McY(null, abstractC4253MIc, null, new Y8I(0Rv.A0C, 0.8f, 0.97f), c6046Mzu, numA0w, numA0w, null, null, Integer.valueOf(interfaceC7005NbaA00.AYS(mgy2, ns1.DwR())), null, 0.7f, iFuR, (int) interfaceC7005NbaA00.Aal(MGT.A0Y), 0, iFvB, iFvB, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6037Mzl) {
                C6037Mzl c6037Mzl = (C6037Mzl) obj;
                if (this.A02 != c6037Mzl.A02 || this.A01 != c6037Mzl.A01 || this.A00 != c6037Mzl.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A02.intValue();
        return ((Dhk.A08(1 != iIntValue ? "Flexible" : "Constrained", iIntValue) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str;
        Integer num = this.A02;
        MGY mgy = this.A01;
        MGY mgy2 = this.A00;
        StringBuilder sbA0v = 001.A0v("MetaAIActionButtonVariant(buttonWidthMode=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "Flexible" : "Constrained";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", buttonTextColorOverride=");
        sbA0v.append(mgy);
        return 18n.A0U(mgy2, ", buttonBackgroundColor=", sbA0v);
    }
}
