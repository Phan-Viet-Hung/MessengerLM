package X;

/* JADX INFO: renamed from: X.MeM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4952MeM {
    public static int A00(Integer num) {
        int iIntValue = num.intValue();
        return Dhj.A08(1 != iIntValue ? "IGD" : "MSGR", iIntValue);
    }

    public static String A01(Integer num) {
        if (num != null) {
            return 1 - num.intValue() != 0 ? "IGD" : "MSGR";
        }
        return "null";
    }
}
