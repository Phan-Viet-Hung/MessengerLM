package X;

import android.content.Context;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: renamed from: X.MvO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5778MvO implements Q6b {
    public final /* synthetic */ C1789LFg A00;

    public C5778MvO(C1789LFg c1789LFg) {
        this.A00 = c1789LFg;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void F34(Q9w q9w) throws 0S4 {
        C1789LFg c1789LFg = this.A00;
        int i = C1789LFg.A0K;
        Context context = c1789LFg.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
        } else {
            1EC r4 = new 1EC(context, 65633);
            Nvb nvb = (Nvb) q9w;
            UserKey userKeyA00 = PH1.A00(q9w);
            if (userKeyA00 == null) {
                return;
            }
            boolean z = !nvb.A01;
            Nsm nsm = c1789LFg.A04;
            if (nsm != null) {
                nsm.A1k(8DA.A00((8DA) r4.get(), userKeyA00), z);
            }
            LDJ ldj = c1789LFg.A08;
            if (ldj == null) {
                AbstractC1600L6t.A1B();
            } else {
                Nsm nsm2 = c1789LFg.A04;
                ImmutableSet immutableSetA1j = nsm2 != null ? nsm2.A1j() : null;
                NotesAudienceControlType notesAudienceControlType = c1789LFg.A09;
                if (notesAudienceControlType != null) {
                    ldj.A00(notesAudienceControlType, immutableSetA1j);
                    return;
                }
                csz.A0x("selectedOptionTag");
            }
        }
        throw 0S4.createAndThrow();
    }
}
