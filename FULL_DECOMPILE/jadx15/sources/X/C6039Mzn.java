package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6039Mzn implements InterfaceC6996NbP {
    public 7HS A00;
    public MGY A01;
    public MGY A02;
    public MGY A03;
    public MGT A04;
    public MGV A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Integer A0A;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) throws 0Up {
        MGW mgw;
        MGW mgw2;
        AbstractC4253MIc abstractC4253MIc;
        MGX mgx;
        MGX mgx2;
        boolean zA1Q = 18m.A1Q(context, ns1);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1);
        MGV mgv = this.A05;
        if (mgv == null) {
            int iIntValue = this.A07.intValue();
            if (iIntValue != 0 && iIntValue != zA1Q && iIntValue != 2 && iIntValue != 3 && iIntValue != 4) {
                throw 18k.A1A();
            }
            mgv = MGV.A06;
        }
        MGY mgy = this.A03;
        if (mgy == null) {
            int iIntValue2 = this.A07.intValue();
            if (iIntValue2 == 0) {
                mgy = MGY.A2X;
            } else if (iIntValue2 == zA1Q || iIntValue2 == 2) {
                mgy = MGY.A2U;
            } else if (iIntValue2 == 3) {
                mgy = MGY.A2a;
            } else {
                if (iIntValue2 != 4) {
                    throw 18k.A1A();
                }
                mgy = MGY.A0f;
            }
        }
        int iIntValue3 = this.A07.intValue();
        if (iIntValue3 == 0) {
            mgw = MGW.A09;
        } else if (iIntValue3 != zA1Q) {
            if (iIntValue3 != 2 && iIntValue3 != 3 && iIntValue3 != 4) {
                throw 18k.A1A();
            }
            mgw = MGW.A09;
        } else {
            mgw = MGW.A0E;
        }
        int iFuR = (int) interfaceC7005NbaA00.FuR(mgw);
        MGY mgy2 = this.A01;
        if (mgy2 == null) {
            int iIntValue4 = this.A07.intValue();
            if (iIntValue4 == 0) {
                mgy2 = null;
            } else if (iIntValue4 != zA1Q) {
                if (iIntValue4 != 2 && iIntValue4 != 3 && iIntValue4 != 4) {
                    throw 18k.A1A();
                }
                mgy2 = null;
            } else {
                mgy2 = MGY.A2U;
            }
        }
        C6040Mzo c6040Mzo = null;
        Integer numValueOf = mgy2 != null ? Integer.valueOf(interfaceC7005NbaA00.AYS(mgy2, ns1.DwR())) : null;
        C6046Mzu c6046Mzu = new C6046Mzu(mgy, mgv, null, null, false, false);
        int iIntValue5 = this.A06.intValue();
        if (iIntValue5 == 0) {
            mgw2 = MGW.A08;
        } else {
            if (iIntValue5 != zA1Q) {
                throw 18k.A1A();
            }
            mgw2 = MGW.A07;
        }
        int iFuR2 = (int) interfaceC7005NbaA00.FuR(mgw2);
        MGY mgy3 = this.A02;
        if (mgy3 == null) {
            int iIntValue6 = this.A07.intValue();
            if (iIntValue6 == 0) {
                mgy3 = MGY.A2U;
            } else if (iIntValue6 == zA1Q || iIntValue6 == 2) {
                mgy3 = MGY.A3c;
            } else if (iIntValue6 == 3) {
                mgy3 = MGY.A2Z;
            } else {
                if (iIntValue6 != 4) {
                    throw 18k.A1A();
                }
                mgy3 = MGY.A0e;
            }
        }
        int iAYS = interfaceC7005NbaA00.AYS(mgy3, ns1.DwR());
        MGT mgt = this.A04;
        if (mgt == null) {
            int iIntValue7 = this.A06.intValue();
            if (iIntValue7 == 0) {
                mgt = MGT.A04;
            } else {
                if (iIntValue7 != zA1Q) {
                    throw 18k.A1A();
                }
                mgt = MGT.A03;
            }
        }
        int iAal = (int) interfaceC7005NbaA00.Aal(mgt);
        int iIntValue8 = this.A08.intValue();
        if (iIntValue8 == 0) {
            abstractC4253MIc = M3R.A00;
        } else {
            if (iIntValue8 != zA1Q) {
                throw 18k.A1A();
            }
            abstractC4253MIc = M3Q.A00;
        }
        7HS r4 = this.A00;
        int iIntValue9 = this.A06.intValue();
        if (r4 != null) {
            if (iIntValue9 == 0) {
                mgx = MGX.A08;
            } else {
                if (iIntValue9 != zA1Q) {
                    throw 18k.A1A();
                }
                mgx = MGX.A06;
            }
        } else if (iIntValue9 == 0) {
            mgx = MGX.A07;
        } else {
            if (iIntValue9 != zA1Q) {
                throw 18k.A1A();
            }
            mgx = MGX.A05;
        }
        int iFvB = (int) interfaceC7005NbaA00.FvB(mgx);
        int iIntValue10 = this.A06.intValue();
        if (iIntValue10 == 0) {
            mgx2 = MGX.A07;
        } else {
            if (iIntValue10 != zA1Q) {
                throw 18k.A1A();
            }
            mgx2 = MGX.A05;
        }
        int iFvB2 = (int) interfaceC7005NbaA00.FvB(mgx2);
        int iFuR3 = (int) interfaceC7005NbaA00.FuR(MGW.A06);
        int iFvB3 = (int) interfaceC7005NbaA00.FvB(MGX.A0A);
        Integer num = this.A0A;
        Integer num2 = this.A09;
        7HS r0 = this.A00;
        if (r0 != null) {
            c6040Mzo = new C6040Mzo();
            c6040Mzo.A01 = r0;
            c6040Mzo.A00 = iFuR3;
            c6040Mzo.A02 = mgy;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return new C4841McY(null, abstractC4253MIc, c6040Mzo, new Y8I(0Rv.A0C, 0.8f, 0.97f), c6046Mzu, num, num2, Integer.valueOf(iFuR3), Integer.valueOf(iFvB3), Integer.valueOf(iAYS), numValueOf, 0.7f, iFuR2, iAal, iFuR, iFvB, iFvB2, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6039Mzn) {
                C6039Mzn c6039Mzn = (C6039Mzn) obj;
                if (this.A06 != c6039Mzn.A06 || this.A07 != c6039Mzn.A07 || this.A08 != c6039Mzn.A08 || this.A02 != c6039Mzn.A02 || this.A03 != c6039Mzn.A03 || this.A05 != c6039Mzn.A05 || this.A01 != c6039Mzn.A01 || this.A04 != c6039Mzn.A04 || this.A00 != c6039Mzn.A00 || !csz.areEqual(this.A0A, c6039Mzn.A0A) || !csz.areEqual(this.A09, c6039Mzn.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A06.intValue();
        int iA08 = Dhk.A08(1 != iIntValue ? "Medium" : "Large", iIntValue);
        Integer num = this.A07;
        int iA05 = AbstractC1603L6w.A05(num, MUU.A00(num), iA08);
        int iIntValue2 = this.A08.intValue();
        return (((AbstractC1600L6t.A06((((((((((Dhl.A0I(1 != iIntValue2 ? "Flexible" : "Constrained", iIntValue2, iA05) + 002.A04(this.A02)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A04)) * 31, 002.A04(this.A00)) * 31 * 31) + 002.A04(this.A0A)) * 31) + 18l.A04(this.A09);
    }

    public String toString() {
        String str;
        String str2;
        Integer num = this.A06;
        Integer num2 = this.A07;
        Integer num3 = this.A08;
        MGY mgy = this.A02;
        MGY mgy2 = this.A03;
        MGV mgv = this.A05;
        MGY mgy3 = this.A01;
        MGT mgt = this.A04;
        7HS r5 = this.A00;
        Integer num4 = this.A0A;
        Integer num5 = this.A09;
        StringBuilder sbA0v = 001.A0v("MetaAIButtonVariant(buttonSize=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "Medium" : "Large";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", buttonType=");
        sbA0v.append(num2 != null ? MUU.A00(num2) : "null");
        sbA0v.append(", buttonWidthMode=");
        if (num3 != null) {
            str2 = 1 - num3.intValue() != 0 ? "Flexible" : "Constrained";
        } else {
            str2 = "null";
        }
        sbA0v.append(str2);
        sbA0v.append(", buttonBackgroundColorOverride=");
        sbA0v.append(mgy);
        sbA0v.append(", buttonTextColorOverride=");
        sbA0v.append(mgy2);
        sbA0v.append(", buttonTextTypeOverride=");
        sbA0v.append(mgv);
        sbA0v.append(", borderColorOverride=");
        sbA0v.append(mgy3);
        sbA0v.append(", buttonCornerRadiusOverride=");
        sbA0v.append(mgt);
        sbA0v.append(", startIcon=");
        sbA0v.append(r5);
        sbA0v.append(", startIconSizeOverride=");
        sbA0v.append((Object) null);
        sbA0v.append(", startIconMarginOverride=");
        sbA0v.append((Object) null);
        sbA0v.append(", startIconColorOverride=");
        sbA0v.append((Object) null);
        sbA0v.append(", textCapSpacingDp=");
        sbA0v.append(num4);
        return 18n.A0U(num5, ", textBaselineSpacingDp=", sbA0v);
    }
}
