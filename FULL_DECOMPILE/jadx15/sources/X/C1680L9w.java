package X;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: renamed from: X.L9w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1680L9w extends ContentObserver {
    public int A00;
    public final 5zU A01;
    public final /* synthetic */ C4341MLm A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1680L9w(Handler handler, C4341MLm c4341MLm, 5zU r4) {
        super(handler);
        csz.A0f(r4);
        this.A02 = c4341MLm;
        this.A01 = r4;
        this.A00 = -1;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        String path;
        if (uri == null || (path = uri.getPath()) == null) {
            return;
        }
        C4341MLm c4341MLm = this.A02;
        if (QJX.A1F(path, c4341MLm.A03)) {
            NIA.A02(c4341MLm, this, this.A01, 8);
        }
    }
}
