package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Kbl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0364Kbl implements Runnable {
    public static final String __redex_internal_original_name = "DeleteThreadDialogFragment$maybeLaunchDeletionFlow$1$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ DeleteThreadDialogFragment A02;

    @NeverInline
    public RunnableC0364Kbl(View view, View view2, DeleteThreadDialogFragment deleteThreadDialogFragment) {
        this.A02 = deleteThreadDialogFragment;
        this.A01 = view;
        this.A00 = view2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        FbUserSession fbUserSession = this.A02.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        View view = this.A01;
        View view2 = this.A00;
        Context context = view.getContext();
        if (context == null || !18k.A1Y(1B2.A09(), 36318385188910231L)) {
            return;
        }
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        7lk r7 = Fv7.A0q(context);
        0MK r6 = Jcs.A00.A00;
        long jGenerateNewFlowId = 7Bs.A0V(r6).generateNewFlowId(586026349);
        7Bs.A1I(7Bs.A0V(r6), "bulk_thread_deletion_toast", jGenerateNewFlowId, false);
        7Bs.A0V(r6).flowMarkPoint(jGenerateNewFlowId, "deletion_toast_impression");
        r7.A00(new KAw(2, jGenerateNewFlowId, context, fbUserSession), view, view2, migColorSchemeA0H, new JDV(jGenerateNewFlowId), context.getString(2132038018), context.getString(2132038017), 0, 0, false);
    }
}
