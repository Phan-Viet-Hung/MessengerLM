package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6035Mzj implements NSW {
    public Integer A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return 28;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 32;
            case 3:
                return 40;
            case 4:
                return 48;
            case 5:
                return 60;
            case 6:
                return 100;
            case 7:
                return 160;
            case 8:
                return 180;
            case 9:
                return 260;
            default:
                return 24;
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "DP28";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "DP32";
            case 3:
                return "DP40";
            case 4:
                return "DP48";
            case 5:
                return "DP60";
            case 6:
                return "DP100";
            case 7:
                return "DP160";
            case 8:
                return "DP180";
            case 9:
                return "DP260";
            default:
                return "DP24";
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) throws 0Up {
        float f;
        float fA02;
        AbstractC4255MIe abstractC4255MIe;
        AbstractC4254MId abstractC4254MId;
        AbstractC4256MIf abstractC4256MIf;
        boolean zA1Q = 18m.A1Q(context, ns1);
        Integer num = this.A01;
        Integer num2 = 0Rv.A00;
        boolean zA1W = 001.A1W(num, num2);
        int iA00 = A00(this.A00);
        if (iA00 <= 60) {
            f = 2.0f;
        } else {
            f = 6.0f;
            if (iA00 <= 100) {
                f = 4.0f;
            }
        }
        boolean z = this.A02;
        int iA01 = A00(this.A00);
        if (z) {
            iA01 += (int) f;
        }
        if (zA1W) {
            fA02 = AbstractC1600L6t.A01(iA01);
        } else {
            Integer num3 = 0Rv.A03;
            Integer num4 = 0Rv.A1P;
            1f1 r0 = AbstractC5250Mkc.A03(ns1);
            csz.A0n(r0);
            if (AbstractC1652L8t.A00(r0).Aqf(num4)) {
                switch (this.A00.intValue()) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                        num3 = 0Rv.A0O;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                        num3 = 0Rv.A0M;
                        break;
                    case 4:
                    case 5:
                        num3 = 0Rv.A0L;
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        num3 = 0Rv.A0P;
                        break;
                    default:
                        throw 18k.A1A();
                }
            }
            fA02 = AbstractC5250Mkc.A02(ns1, num3);
        }
        if (num == num2) {
            abstractC4255MIe = M3V.A00;
        } else {
            M3U m3u = new M3U();
            m3u.A00 = fA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC4255MIe = m3u;
        }
        int iA02 = AbstractC5250Mkc.A01(3IL.A0E, ns1);
        if (z) {
            M3S m3s = new M3S();
            m3s.A01 = iA02;
            m3s.A00 = f;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC4254MId = m3s;
        } else {
            abstractC4254MId = M3T.A00;
        }
        if (this.A03) {
            float fA00 = (int) ((fA02 * 18m.A00(context)) + 0.5f);
            int iA03 = AbstractC5250Mkc.A01(3IL.A0G, ns1);
            LAK lak = !zA1W ? new LAK(fA00, 16.0f, 0.0f, 0.0f, iA03, iA02, zA1Q, zA1Q) : new T4l(16.0f, iA03, iA02);
            M3X m3x = new M3X();
            m3x.A01 = lak;
            m3x.A00 = 16;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC4256MIf = m3x;
        } else {
            abstractC4256MIf = M3Y.A00;
        }
        String strConcat = "CdsProfilePhotoVariant - ".concat(num == num2 ? "Actor" : "Non Actor");
        int iA04 = ((int) (((f + 0.5f) * 18m.A00(context)) + 0.5f)) - 1;
        int iA05 = (int) ((18m.A00(context) * 0.5f) + 0.5f);
        if (this.A02) {
            iA05 = iA04;
        }
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            gradientDrawableA09.setShape(zA1Q ? 1 : 0);
        } else {
            if (iIntValue != zA1Q) {
                throw 18k.A1A();
            }
            gradientDrawableA09.setShape(0);
            gradientDrawableA09.setCornerRadius((int) ((fA02 * 18m.A00(context)) + 0.5f));
        }
        gradientDrawableA09.setStroke(iA05, AbstractC5250Mkc.A01(3IL.A0K, ns1));
        Integer num5 = 0Rv.A01;
        Y8J y8j = new Y8J(num5, 0Rv.A0C, num5);
        C4441MPq c4441MPq = new C4441MPq();
        c4441MPq.A04 = abstractC4255MIe;
        c4441MPq.A03 = abstractC4254MId;
        c4441MPq.A05 = abstractC4256MIf;
        c4441MPq.A00 = iA01;
        c4441MPq.A01 = gradientDrawableA09;
        c4441MPq.A06 = strConcat;
        c4441MPq.A02 = y8j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4441MPq;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6035Mzj) {
                C6035Mzj c6035Mzj = (C6035Mzj) obj;
                if (this.A01 != c6035Mzj.A01 || this.A00 != c6035Mzj.A00 || this.A02 != c6035Mzj.A02 || this.A03 != c6035Mzj.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A01.intValue();
        int iA08 = Dhk.A08(1 != iIntValue ? "ACTOR" : "NON_ACTOR", iIntValue) * 31;
        Integer num = this.A00;
        return 2n6.A03(this.A03, 2n6.A03(this.A02, AbstractC1603L6w.A05(num, A01(num), iA08)));
    }

    public String toString() {
        String str;
        Integer num = this.A01;
        Integer num2 = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        StringBuilder sbA0v = 001.A0v("CdsProfilePhotoVariant(photoStyle=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "ACTOR" : "NON_ACTOR";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        AbstractC1604L6x.A1L(sbA0v, null);
        sbA0v.append(ANQ.A00(422));
        sbA0v.append(num2 != null ? A01(num2) : "null");
        sbA0v.append(", hasBorder=");
        sbA0v.append(z);
        sbA0v.append(", hasShadow=");
        sbA0v.append(z2);
        return 18n.A0U((Object) null, ", badgeAddOn=", sbA0v);
    }
}
