package X;

import com.facebook.user.model.User;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd1 implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        User user = (User) obj;
        User user2 = (User) obj2;
        csz.A0n(user);
        csz.A0o(user2);
        2TV r0 = user.A01();
        2TV r3 = 2TV.A04;
        boolean zA1O = 18m.A1O(r0, r3);
        if (zA1O == (user2.A01() != r3)) {
            return 0;
        }
        return zA1O ? -1 : 1;
    }
}
