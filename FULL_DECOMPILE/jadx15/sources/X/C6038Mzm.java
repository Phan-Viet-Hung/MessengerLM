package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mzm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6038Mzm implements InterfaceC6996NbP {
    public EnumC4249MHy A00;
    public C4745Max A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) throws 0Up {
        Integer num;
        3IL r5;
        3IL r0;
        EnumC4247MHw enumC4247MHw;
        Integer num2;
        3IL r1;
        Integer num3;
        AbstractC4253MIc abstractC4253MIc;
        int iA01;
        MIZ miz;
        boolean zA1Q = 18m.A1Q(context, ns1);
        Integer num4 = 0Rv.A0j;
        1f1 r10 = AbstractC5250Mkc.A03(ns1);
        csz.A0n(r10);
        if (AbstractC1652L8t.A00(r10).Aqf(num4)) {
            num = 0Rv.A15;
        } else {
            int iIntValue = this.A02.intValue();
            if (iIntValue != 0) {
                if (iIntValue != zA1Q) {
                    throw 18k.A1A();
                }
                num = 0Rv.A15;
            } else {
                num = 0Rv.A1P;
            }
        }
        int iIntValue2 = this.A03.intValue();
        if (iIntValue2 == 0) {
            r5 = 3IL.A0S;
        } else {
            if (iIntValue2 != zA1Q) {
                throw 18k.A1A();
            }
            r5 = 3IL.A0e;
        }
        C4745Max c4745Max = this.A01;
        if (c4745Max == null || (r0 = c4745Max.A00) == null) {
            r0 = r5;
        }
        C6045Mzt c6045Mzt = new C6045Mzt(r0, num);
        int iIntValue3 = this.A02.intValue();
        if (iIntValue3 == 0) {
            enumC4247MHw = EnumC4247MHw.SIZE_16;
        } else {
            if (iIntValue3 != zA1Q) {
                throw 18k.A1A();
            }
            enumC4247MHw = EnumC4247MHw.SIZE_24;
        }
        float fA00 = AbstractC5250Mkc.A00(MGQ.A04, ns1);
        int iIntValue4 = this.A02.intValue();
        if (iIntValue4 == 0) {
            num2 = 0Rv.A0N;
        } else {
            if (iIntValue4 != zA1Q) {
                throw 18k.A1A();
            }
            num2 = 0Rv.A0C;
        }
        float fFuV = AbstractC1652L8t.A00(r10).FuV(num2);
        int iIntValue5 = this.A03.intValue();
        if (iIntValue5 == 0) {
            r1 = 3IL.A0Q;
        } else {
            if (iIntValue5 != zA1Q) {
                throw 18k.A1A();
            }
            r1 = 3IL.A0Y;
        }
        int iA02 = AbstractC5250Mkc.A01(r1, ns1);
        int iIntValue6 = this.A02.intValue();
        if (iIntValue6 == 0) {
            num3 = num4;
        } else {
            if (iIntValue6 != zA1Q) {
                throw 18k.A1A();
            }
            num3 = 0Rv.A0Y;
        }
        int iA03 = AbstractC5250Mkc.A02(ns1, num3);
        int iIntValue7 = this.A03.intValue();
        if (iIntValue7 == 0) {
            num4 = 0Rv.A01;
        } else if (iIntValue7 != zA1Q) {
            throw 18k.A1A();
        }
        C1661L9c c1661L9cASO = AbstractC1652L8t.A00(r10).ASO(num4);
        int iIntValue8 = this.A04.intValue();
        if (iIntValue8 == 0) {
            abstractC4253MIc = M3R.A00;
        } else {
            if (iIntValue8 != zA1Q) {
                throw 18k.A1A();
            }
            abstractC4253MIc = M3Q.A00;
        }
        Integer num5 = this.A02;
        Integer num6 = 0Rv.A01;
        float fA01 = AbstractC5250Mkc.A00(num5 == num6 ? MGQ.A05 : MGQ.A06, ns1);
        float fA02 = AbstractC5250Mkc.A00(this.A02 == num6 ? MGQ.A05 : MGQ.A06, ns1);
        Integer numA0w = AbstractC1600L6t.A0w();
        Integer numValueOf = Integer.valueOf(enumC4247MHw.mSizeDp);
        Integer numValueOf2 = Integer.valueOf((int) fA00);
        Integer num7 = 0Rv.A00;
        int i = (int) fFuV;
        Integer numValueOf3 = Integer.valueOf(iA02);
        int i2 = (int) c1661L9cASO.A00;
        if (c4745Max == null || (miz = c4745Max.A01) == null) {
            iA01 = AbstractC5250Mkc.A01((3IL) c1661L9cASO.A01, ns1);
        } else {
            if (!(miz instanceof M3L)) {
                throw 18k.A1A();
            }
            M3L m3l = (M3L) miz;
            iA01 = ns1.DwR() ? m3l.A00 : m3l.A01;
        }
        Integer numValueOf4 = Integer.valueOf(iA01);
        int i3 = (int) fA01;
        int i4 = (int) fA02;
        Y8J y8j = new Y8J(num6, num7, num6);
        int iIntValue9 = this.A02.intValue();
        if (iIntValue9 != 0) {
            if (iIntValue9 != zA1Q) {
                throw 18k.A1A();
            }
            num7 = 0Rv.A0C;
        }
        return new C4841McY(new C6034Mzi(r5, num7), abstractC4253MIc, null, y8j, c6045Mzt, numA0w, numA0w, numValueOf, numValueOf2, numValueOf3, numValueOf4, 0.7f, i, iA03, i2, i3, i4, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6038Mzm) {
                C6038Mzm c6038Mzm = (C6038Mzm) obj;
                if (this.A02 != c6038Mzm.A02 || this.A03 != c6038Mzm.A03 || this.A04 != c6038Mzm.A04 || this.A00 != c6038Mzm.A00 || !csz.areEqual(this.A01, c6038Mzm.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A02.intValue();
        int iA08 = Dhk.A08(1 != iIntValue ? "MEDIUM" : "LARGE", iIntValue);
        int iIntValue2 = this.A03.intValue();
        int iA0I = Dhl.A0I(1 != iIntValue2 ? "PRIMARY" : "SECONDARY", iIntValue2, iA08);
        int iIntValue3 = this.A04.intValue();
        return 002.A05(this.A00, Dhl.A0I(1 != iIntValue3 ? "FLEXIBLE" : "CONSTRAINED", iIntValue3, iA0I) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        Integer num = this.A02;
        Integer num2 = this.A03;
        Integer num3 = this.A04;
        EnumC4249MHy enumC4249MHy = this.A00;
        C4745Max c4745Max = this.A01;
        StringBuilder sbA0v = 001.A0v("CdsButtonVariant(buttonSize=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "MEDIUM" : "LARGE";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", buttonType=");
        if (num2 != null) {
            str2 = 1 - num2.intValue() != 0 ? "PRIMARY" : "SECONDARY";
        } else {
            str2 = "null";
        }
        sbA0v.append(str2);
        sbA0v.append(", buttonWidthMode=");
        if (num3 != null) {
            str3 = 1 - num3.intValue() != 0 ? "FLEXIBLE" : "CONSTRAINED";
        } else {
            str3 = "null";
        }
        sbA0v.append(str3);
        sbA0v.append(", startIconName=");
        sbA0v.append((Object) null);
        sbA0v.append(", startIconVariant=");
        sbA0v.append(enumC4249MHy);
        return 18n.A0U(c4745Max, ", overrides=", sbA0v);
    }
}
