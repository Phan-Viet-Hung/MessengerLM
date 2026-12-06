package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: X.Kco, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0393Kco implements Runnable {
    public static final String __redex_internal_original_name = "ChannelNotificationsAlertDialog$enableNotificationSetting$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ ViewGroup A02;
    public final /* synthetic */ Jyh A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ ListenableFuture A05;

    public RunnableC0393Kco(Context context, ViewGroup viewGroup, Jyh jyh, MigColorScheme migColorScheme, ListenableFuture listenableFuture, int i) {
        this.A05 = listenableFuture;
        this.A00 = i;
        this.A03 = jyh;
        this.A02 = viewGroup;
        this.A04 = migColorScheme;
        this.A01 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        MigColorScheme migColorScheme;
        Resources resources;
        int i;
        02y r0 = (02y) 4bz.A00(this.A05);
        if (r0 == null || !001.A1V(r0.first)) {
            return;
        }
        int i2 = this.A00;
        if (i2 == 0) {
            viewGroup = this.A02;
            migColorScheme = this.A04;
            resources = this.A01.getResources();
            i = 2132020491;
        } else {
            if (i2 != 5) {
                return;
            }
            viewGroup = this.A02;
            migColorScheme = this.A04;
            resources = this.A01.getResources();
            i = 2132020492;
        }
        HqE.A0Y(viewGroup).A04(viewGroup, migColorScheme, 18l.A0i(resources, i));
    }
}
