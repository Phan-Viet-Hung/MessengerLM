package X;

/* JADX INFO: renamed from: X.Mjg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5204Mjg {
    public static final C5204Mjg A00 = new C5204Mjg();
    public static final 0V3 A01 = 0Uz.A01(C6564NMm.A05(94));

    public static final String A00(int i) {
        StringBuilder sbA0w;
        int i2 = i / 60;
        String str = i2 >= 0 ? "+" : "-";
        int iAbs = Math.abs(i2);
        int i3 = iAbs / 60;
        int i4 = iAbs % 60;
        if (i4 == 0) {
            sbA0w = 001.A0w("GMT", str);
            sbA0w.append(i3);
        } else {
            String str2 = String.format("%02d", Dhh.A1b(Integer.valueOf(i4), 1));
            sbA0w = 001.A0w("GMT", str);
            sbA0w.append(i3);
            sbA0w.append(":");
            sbA0w.append(str2);
        }
        return sbA0w.toString();
    }
}
