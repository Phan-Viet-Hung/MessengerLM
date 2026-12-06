package X;

import androidx.fragment.app.FragmentActivity;

/* JADX INFO: renamed from: X.N0c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC6054N0c implements NR8 {
    public void A00() {
        0YG r0;
        if (this instanceof M7R) {
            ((M7R) this).A01.invoke();
            return;
        }
        FragmentActivity fragmentActivity = this instanceof M7S ? ((M7S) this).A00 : (FragmentActivity) ((M7Q) this).A00.get();
        if (fragmentActivity == null || (r0 = fragmentActivity.DCY()) == null) {
            return;
        }
        r0.A0v();
    }
}
