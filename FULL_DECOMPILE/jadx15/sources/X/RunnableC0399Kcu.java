package X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Kcu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0399Kcu implements Runnable {
    public static final String __redex_internal_original_name = "ChannelsDirectJoinToast$show$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ QRv A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ JRs A04;
    public final /* synthetic */ MigColorScheme A05;

    @NeverInline
    public RunnableC0399Kcu(Context context, View view, QRv qRv, ThreadKey threadKey, JRs jRs, MigColorScheme migColorScheme) {
        this.A04 = jRs;
        this.A01 = view;
        this.A05 = migColorScheme;
        this.A00 = context;
        this.A03 = threadKey;
        this.A02 = qRv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JRs jRs = this.A04;
        7lk r4 = HqC.A0o(jRs.A03);
        View view = this.A01;
        MigColorScheme migColorScheme = this.A05;
        Context context = this.A00;
        r4.A02(KAx.A01(this.A02, jRs, this.A03, 30), view, migColorScheme, (X1x) null, context.getString(2132035702), context.getString(2132035701), 0);
    }
}
