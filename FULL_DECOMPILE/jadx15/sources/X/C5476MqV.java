package X;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: X.MqV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5476MqV implements 0Vk {
    public static final C5476MqV A00 = new C5476MqV();

    public final 0OP EO7(View view, 0OP r7) {
        boolean zA1U = 18m.A1U(view, r7);
        0WY r2 = r7.A00;
        0DO r3 = r2.A0E(519);
        csz.A0a(r3);
        0DO r1 = r2.A0E(8);
        csz.A0a(r1);
        int i = (!r2.A0V(8) || r1.A00 <= r3.A00) ? r3.A00 : 0;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof C1647L8o) {
                int i2 = ((C1647L8o) parent).A04 ? 0 : r3.A03;
                view.setPadding(zA1U ? 1 : 0, i2, zA1U ? 1 : 0, i);
                return r7;
            }
        }
        view.setPadding(zA1U ? 1 : 0, i2, zA1U ? 1 : 0, i);
        return r7;
    }
}
