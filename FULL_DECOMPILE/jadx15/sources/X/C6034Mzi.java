package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.animation.Interpolator;
import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6034Mzi implements NSW {
    public final 3IL A00;
    public final Integer A01;

    public C6034Mzi(3IL r1, Integer num) {
        csz.A0n(r1);
        csz.A0o(num);
        this.A00 = r1;
        this.A01 = num;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "X_SMALL";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "SMALL";
            case 3:
                return "MEDIUM";
            case 4:
                return "LARGE";
            case 5:
                return "X_LARGE";
            case 6:
                return "XX_LARGE";
            default:
                return "XX_SMALL";
        }
    }

    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) {
        int i;
        boolean zA1S = 18m.A1S(context, ns1);
        switch (this.A01.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                i = 20;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 24;
                break;
            case 3:
                i = 32;
                break;
            case 4:
                i = 48;
                break;
            case 5:
                i = 60;
                break;
            case 6:
                i = 72;
                break;
            default:
                i = 16;
                break;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(zA1S ? 1 : 0, i, 7Bs.A0D(context));
        Interpolator interpolator = C1660L9b.A09;
        C1660L9b c1660L9b = new C1660L9b(context, AbstractC5250Mkc.A01(this.A00, ns1), iApplyDimension);
        MNB mnb = new MNB();
        mnb.A00 = i;
        mnb.A01 = c1660L9b;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mnb;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6034Mzi) {
                C6034Mzi c6034Mzi = (C6034Mzi) obj;
                if (this.A00 != c6034Mzi.A00 || this.A01 != c6034Mzi.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A00);
        Integer num = this.A01;
        return iA07 + 4HX.A06(num, A00(num));
    }

    public String toString() {
        3IL r1 = this.A00;
        Integer num = this.A01;
        StringBuilder sbA0t = 001.A0t(r1, "CdsSpinnerVariant(color=");
        sbA0t.append(", size=");
        return AbstractC1602L6v.A16(A00(num), sbA0t);
    }
}
