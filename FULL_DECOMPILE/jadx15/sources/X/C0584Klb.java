package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0584Klb extends Vuw implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ long $effectiveThreadId;
    public final /* synthetic */ DialogInterface.OnClickListener $errorDialogDismissListener;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isBroadcastChat;
    public final /* synthetic */ Integer $marker;
    public final /* synthetic */ K3E this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0584Klb(Context context, DialogInterface.OnClickListener onClickListener, FbUserSession fbUserSession, K3E k3e, Integer num, long j, boolean z) {
        super(1);
        this.this$0 = k3e;
        this.$marker = num;
        this.$fbUserSession = fbUserSession;
        this.$isBroadcastChat = z;
        this.$effectiveThreadId = j;
        this.$context = context;
        this.$errorDialogDismissListener = onClickListener;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        K3E k3e;
        int i;
        int i2;
        boolean zA1V = 001.A1V(obj);
        ((JtA) 19I.A0F(this.this$0.A05)).A01(this.$fbUserSession, this.$marker, zA1V);
        if (this.$isBroadcastChat) {
            19I.A0H(this.this$0.A02);
            FbUserSession fbUserSession = this.$fbUserSession;
            long j = this.$effectiveThreadId;
            if (zA1V) {
                csz.A0n(fbUserSession);
                Bx2.A0B(fbUserSession, Long.valueOf(j), 149, 3, 19);
            } else {
                B6W.A0E(fbUserSession, j, false);
                k3e = this.this$0;
                Context context = this.$context;
                DialogInterface.OnClickListener onClickListener = this.$errorDialogDismissListener;
                i = 2132028095;
                i2 = 2132028094;
                if (k3e.A09) {
                    i = 2132034837;
                    i2 = 2132034836;
                }
                K3E.A00((Activity) null, context, onClickListener, k3e, i, i2);
            }
        } else if (!zA1V) {
            k3e = this.this$0;
            Context context2 = this.$context;
            DialogInterface.OnClickListener onClickListener2 = this.$errorDialogDismissListener;
            i = 2132028095;
            i2 = 2132028094;
            if (k3e.A09) {
                i = 2132034837;
                i2 = 2132034836;
            }
            K3E.A00((Activity) null, context2, onClickListener2, k3e, i, i2);
        }
        return Unit.INSTANCE;
    }
}
