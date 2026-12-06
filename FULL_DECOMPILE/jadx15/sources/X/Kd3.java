package X;

import com.facebook.user.model.User;
import java.text.Collator;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd3 implements Comparator {
    public final Collator A00;

    public Kd3() {
        Collator collator = Collator.getInstance();
        this.A00 = collator;
        collator.setStrength(0);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return this.A00.compare(HqD.A0r((User) obj), HqD.A0r((User) obj2));
    }
}
