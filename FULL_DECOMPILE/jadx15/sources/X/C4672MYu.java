package X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MYu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4672MYu {
    public Context A00;
    public 0YG A01;
    public LifecycleCoroutineScope A02;
    public FbUserSession A03;
    public 5KX A04;
    public 19I A05;
    public NotePrompt A06;
    public NoteViewerDataModel A07;
    public InterfaceC6737NTf A08;
    public boolean A09;

    public static final void A00(C4672MYu c4672MYu, User user) {
        5KX r1 = c4672MYu.A04;
        if (r1.E4M()) {
            r1.FUk("PromptConsumptionFragment");
        }
        ((Uis) 190.A03(180827)).A00(c4672MYu.A00, c4672MYu.A03, (ThreadKey) null, user, C1785LFc.__redex_internal_original_name, (Function0) null, (Function0) null);
    }
}
