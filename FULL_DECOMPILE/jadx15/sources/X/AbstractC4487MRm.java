package X;

/* JADX INFO: renamed from: X.MRm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4487MRm {
    public static String A00(Vln vln, int[] iArr) {
        String string;
        int i = iArr[3];
        if (i != Integer.MAX_VALUE && (string = vln.getString(i)) != null) {
            if ("LINK".equals(string)) {
                return "android.widget.Button";
            }
            int iCharAt = 0;
            try {
                iCharAt = (string.charAt(0) * 31) + string.charAt(string.length() - 1);
                if (iCharAt == 2124) {
                    return "android.widget.Button";
                }
            } catch (Exception unused) {
            }
            if (iCharAt == 2332 || iCharAt == 2341) {
                return "android.widget.ImageView";
            }
            if (iCharAt == 2682) {
                return "android.widget.ToggleButton";
            }
            if (iCharAt == 2686) {
                return "android.widget.TabWidget";
            }
        }
        return null;
    }
}
