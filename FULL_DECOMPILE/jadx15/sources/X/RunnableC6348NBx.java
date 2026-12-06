package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NBx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6348NBx implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiVoicePostCallFeedbackPrompt$showIfEligible$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ InterfaceC6707NSb A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ Function0 A05;

    public RunnableC6348NBx(Context context, View view, InterfaceC6707NSb interfaceC6707NSb, String str, Function0 function0, Function0 function1) {
        this.A04 = function0;
        this.A01 = view;
        this.A05 = function1;
        this.A00 = context;
        this.A02 = interfaceC6707NSb;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (18m.A1b(this.A04)) {
            View view = this.A01;
            if (view.isAttachedToWindow() && 18m.A1b(this.A05)) {
                new MZE().A00(null, view, new C6575NMx(this.A00, this.A02, this.A03));
            }
        }
    }
}
