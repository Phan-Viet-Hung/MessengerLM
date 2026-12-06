package X;

import com.facebook.user.model.User;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd2 implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        User user = (User) obj;
        User user2 = (User) obj2;
        csz.A0n(user);
        csz.A0o(user2);
        return csz.A01(user2.A0N, user.A0N);
    }
}
