package X;

import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MlZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5288MlZ {
    public C4360MMm A00;
    public Integer A01;
    public Integer A02;
    public java.util.Map A03;
    public java.util.Map A04;

    public static final C5288MlZ A00(EnumC4211MGe enumC4211MGe, Integer num, Integer num2) {
        C4360MMm c4360MMm = new C4360MMm();
        c4360MMm.A00 = enumC4211MGe;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5288MlZ c5288MlZ = new C5288MlZ();
        c5288MlZ.A00 = c4360MMm;
        c5288MlZ.A01 = num;
        c5288MlZ.A04 = null;
        c5288MlZ.A03 = null;
        c5288MlZ.A02 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5288MlZ;
    }

    public static final Integer A01(EnumC4211MGe enumC4211MGe) {
        Integer num = 0Rv.A00;
        switch (enumC4211MGe.ordinal()) {
            case 41:
            case 42:
            case 43:
            case 106:
            case 107:
            case 131:
            case 132:
            case 169:
                return 0Rv.A0C;
            case 67:
            case 68:
            case 69:
            case 71:
            case 93:
                return 0Rv.A0N;
            case 94:
            case 95:
            case 133:
            case 135:
            case 170:
            case 171:
                return 0Rv.A0Y;
            default:
                return num;
        }
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "HANDLED_EXTERNALLY";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "ACTIVATION";
            case 3:
                return "SELECTION";
            case 4:
                return "TOGGLE";
            case 5:
                return "LONG_PRESS";
            case 6:
                return "DRAG_TO_DISMISS";
            case 7:
                return "DRAG_TO_NAVIGATE";
            case 8:
                return "PAGINATED_SWIPE";
            case 9:
                return "SUCCESS";
            case 10:
                return "WARNING";
            case 11:
                return "ERROR";
            default:
                return "NONE";
        }
    }

    public static String A03(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "LONG_PRESS";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "SWIPE";
            case 3:
                return "UNKNOWN";
            default:
                return "TAP";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5288MlZ) {
                C5288MlZ c5288MlZ = (C5288MlZ) obj;
                if (!csz.areEqual(this.A00, c5288MlZ.A00) || this.A01 != c5288MlZ.A01 || !csz.areEqual(this.A04, c5288MlZ.A04) || !csz.areEqual(this.A03, c5288MlZ.A03) || this.A02 != c5288MlZ.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A00);
        Integer num = this.A01;
        int iA05 = (((AbstractC1603L6w.A05(num, A03(num), iA07) + 002.A04(this.A04)) * 31) + 18l.A04(this.A03)) * 31;
        Integer num2 = this.A02;
        return iA05 + 4HX.A06(num2, A02(num2));
    }

    public String toString() {
        C4360MMm c4360MMm = this.A00;
        Integer num = this.A01;
        java.util.Map map = this.A04;
        java.util.Map map2 = this.A03;
        Integer num2 = this.A02;
        StringBuilder sbA0t = 001.A0t(c4360MMm, "ArenaTap(id=");
        sbA0t.append(", gesture=");
        sbA0t.append(num != null ? A03(num) : "null");
        sbA0t.append(", interactionData=");
        sbA0t.append(map);
        sbA0t.append(18j.A00(233));
        sbA0t.append(map2);
        sbA0t.append(", haptic=");
        return AbstractC1602L6v.A16(num2 != null ? A02(num2) : "null", sbA0t);
    }
}
