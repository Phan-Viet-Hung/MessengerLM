package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MlS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5287MlS {
    public final Integer A00;
    public final String A01;
    public final Function0 A02;
    public final Function0 A03;

    public C5287MlS(Integer num, String str, Function0 function0, Function0 function1) {
        csz.A0f(function0);
        csz.A0g(function1);
        this.A00 = num;
        this.A01 = str;
        this.A03 = function0;
        this.A02 = function1;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "DELETE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "EDIT";
            case 3:
                return "CREATE_PAST_FUTURE";
            case 4:
                return "EDIT_PAST_FUTURE";
            case 5:
                return "EDIT_PAST_TASK";
            case 6:
                return "CREATE_FDD";
            case 7:
                return "EDIT_OR_DELETE_FDD";
            default:
                return "CREATE";
        }
    }

    public static boolean A01(Integer num, Object obj, Function0 function0, Function0 function1, Yoq yoq) {
        return yoq.AYl(obj, new N7G(new C5287MlS(num, null, function0, function1)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5287MlS) {
                C5287MlS c5287MlS = (C5287MlS) obj;
                if (this.A00 != c5287MlS.A00 || !csz.areEqual(this.A01, c5287MlS.A01) || !this.A03.equals(c5287MlS.A03) || !this.A02.equals(c5287MlS.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return 18k.A08(this.A02, 002.A05(this.A03, (((num == null ? 0 : 4HX.A06(num, A00(num))) * 31) + 4HW.A07(this.A01)) * 31));
    }

    public String toString() {
        Integer num = this.A00;
        String str = this.A01;
        Function0 function0 = this.A03;
        Function0 function1 = this.A02;
        StringBuilder sbA0v = 001.A0v("ErrorInfo(errorType=");
        sbA0v.append(num != null ? A00(num) : "null");
        sbA0v.append(", message=");
        sbA0v.append(str);
        sbA0v.append(", onSuccess=");
        sbA0v.append(function0);
        return 18n.A0U(function1, ", onFailure=", sbA0v);
    }

    public C5287MlS() {
        this(null, null, C1655L8w.A01(54), C1655L8w.A01(55));
    }
}
