package X;

/* JADX INFO: renamed from: X.MQp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4464MQp {
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static final void A00(LH3 lh3, Vln vln) {
        String str;
        boolean z;
        ?? r7;
        String str2;
        boolean z2;
        int[] iArrA01 = UvC.A01(vln.DAb());
        if (iArrA01 != null) {
            String string = vln.getString(iArrA01[16]);
            if (string != null) {
                lh3.A0S(string);
            }
            Vln vlnCIu = vln.CIu(-1);
            if (vlnCIu == null) {
                int[] iArrA02 = UvC.A01(vln.DAb());
                if (iArrA02 == null) {
                    lh3.A0P(null);
                    return;
                }
                String string2 = vln.getString(iArrA02[2]);
                String str3 = string2 != null ? string2 : null;
                String strA00 = AbstractC4487MRm.A00(vln, iArrA02);
                boolean z3 = vln.getBoolean(iArrA02[4], false);
                if (z3) {
                    lh3.A0U(true);
                }
                if (strA00 != null) {
                    lh3.A0R(strA00);
                }
                if (str3 != null) {
                    lh3.A0P(str3);
                }
                String string3 = vln.getString(iArrA02[3]);
                if (string3 != null) {
                    z2 = string3.equals("HEADER");
                }
                lh3.A0T(z2);
                r7 = z3;
            } else {
                boolean zA0q = 002.A0q(vlnCIu.getBoolean(45, false) ? 1 : 0, 1);
                String string4 = vlnCIu.getString(44);
                if (string4 != null) {
                    str = "android.widget.ImageView";
                    switch (string4.hashCode()) {
                        case -914144643:
                            str = !string4.equals(fv3.A00(74)) ? null : "android.widget.ToggleButton";
                            break;
                        case -834359255:
                            str = !string4.equals(18j.A00(619)) ? null : "android.widget.TabWidget";
                            break;
                        case 69775675:
                            str2 = "IMAGE";
                            if (!string4.equals(str2)) {
                                str = null;
                            }
                            break;
                        case 917020342:
                            str2 = "IMAGE_BUTTON";
                            if (!string4.equals(str2)) {
                                str = null;
                            }
                            break;
                        case 1970608946:
                            str = !string4.equals("BUTTON") ? null : "android.widget.Button";
                            break;
                        default:
                            str = null;
                            break;
                    }
                } else {
                    str = null;
                }
                String strD9y = vlnCIu.D9y(43, (String) null);
                if (strD9y == null) {
                    strD9y = null;
                }
                if (zA0q) {
                    lh3.A0U(true);
                }
                if (str != null) {
                    lh3.A0R(str);
                }
                if (strD9y != null) {
                    lh3.A0P(strD9y);
                }
                String string5 = vlnCIu.getString(44);
                if (string5 != null) {
                    z = string5.equals("HEADER");
                }
                lh3.A0T(z);
                r7 = 0;
                if (vlnCIu.getBoolean(45, false)) {
                    r7 = 1;
                }
            }
            AbstractC5347Mmr.A0T(lh3, r7);
        }
    }
}
