package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MaF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4703MaF {
    public Context A00;
    public Fragment A01;
    public LifecycleCoroutineScope A02;
    public FbUserSession A03;
    public 26J A04;
    public 5KX A05;
    public 19I A06;
    public Nhb A07;
    public MigColorScheme A08;
    public NotePromptResponse A09;
    public NoteViewerDataModel A0A;
    public Ho8 A0B;
    public Ni6 A0C;
    public List A0D;
    public 0V3 A0E;
    public 0V3 A0F;
    public Function0 A0G;
    public boolean A0H;
    public boolean A0I;

    public static final void A00(C4703MaF c4703MaF, User user) {
        c4703MaF.A01(null);
        ((Uis) 190.A03(180827)).A00(c4703MaF.A00, c4703MaF.A03, (ThreadKey) null, user, "PromptResponseSelfConsumptionFragment", (Function0) null, (Function0) null);
    }

    public final void A01(Bundle bundle) {
        5KX r2 = this.A05;
        if (r2.E4M()) {
            0YG parentFragmentManager = this.A01.getParentFragmentManager();
            if (bundle == null) {
                bundle = 001.A06();
            }
            parentFragmentManager.A1T("PromptResponseSelfConsumptionFragment", bundle);
            r2.FUk("PromptResponseSelfConsumptionFragment");
        }
    }
}
