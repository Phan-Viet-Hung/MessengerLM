package X;

import android.text.Editable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class M4B extends M4C {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4B(Editable editable, DisplayMetrics displayMetrics, int i, int i2, int i3, int i4) {
        super(displayMetrics, i + 1);
        String strA12 = AbstractC1601L6u.A12(editable, i2, i3);
        int length = strA12.length();
        String strA0O = "";
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = strA12.charAt(i5);
            if (!Character.isDigit(cCharAt)) {
                if (cCharAt != ' ') {
                    break;
                }
            } else {
                strA0O = 0SF.A0O(strA0O, cCharAt);
            }
        }
        int i6 = (strA0O.length() == 0 || strA0O.equals("0")) ? 1 : Integer.parseInt(strA0O);
        ((M4C) this).A02 = 4;
        ((M4C) this).A01 = i6;
        ((AbstractC5425Mpg) this).A01 = i4;
        ((M4C) this).A00 = TypedValue.applyDimension(2, 23.0f, displayMetrics);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
