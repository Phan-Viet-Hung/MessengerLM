package X;

import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;

/* JADX INFO: renamed from: X.NAe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6303NAe implements Runnable {
    public static final String __redex_internal_original_name = "FriendStatusViewerDelegate$performAnonymousReactionAnimation$2$1";
    public final /* synthetic */ LCD A00;
    public final /* synthetic */ FriendStatusViewerDelegate A01;

    public RunnableC6303NAe(LCD lcd, FriendStatusViewerDelegate friendStatusViewerDelegate) {
        this.A00 = lcd;
        this.A01 = friendStatusViewerDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LCD lcd = this.A00;
        Dhm.A0x(lcd);
        this.A01.A0T.remove(lcd);
    }
}
