package X;

import java.util.Calendar;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MQY {
    public static final boolean A00(Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, num.intValue() - 1);
        calendar.set(1, num2.intValue());
        return !calendar.before(Calendar.getInstance());
    }
}
