package com.facebook.presence.note.ui.consumption.prompts;

import X.001;
import X.0Rv;
import X.0V3;
import X.0YG;
import X.18m;
import X.1Jx;
import X.1PS;
import X.4ax;
import X.ANS;
import X.AbstractC1603L6w;
import X.C1617L7k;
import X.C3119Lnv;
import X.C4496MRw;
import X.Fv9;
import X.Gsf;
import X.L8W;
import X.QNo;
import X.csz;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotePromptActionSheetFragment extends MigBottomSheetDialogFragment {
    public static final C4496MRw A01 = new C4496MRw();
    public final 0V3 A00 = C1617L7k.A02(0Rv.A0C, this, 144);

    public Gsf A1p() {
        return new QNo(60);
    }

    public 1Jx A23(1PS r13) throws IllegalAccessException {
        Parcelable.Creator creator;
        boolean z = requireArguments().getBoolean("is_prompt_owner");
        long j = requireArguments().getLong("prompt_id");
        long j2 = requireArguments().getLong("owner_id", 0L);
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle != null) {
            Object obj = ThreadKey.class.getDeclaredField("CREATOR").get(null);
            if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                throw AbstractC1603L6w.A0i(ThreadKey.class);
            }
            ThreadKey threadKeyA0G = Fv9.A0G(bundle, creator, ThreadKey.class, "thread_key");
            if (threadKeyA0G != null) {
                MigColorScheme migColorSchemeA0H = 18m.A0H();
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
                0YG parentFragmentManager = getParentFragmentManager();
                4ax r6 = (4ax) ANS.A0j(this.A00.getValue());
                L8W l8wA03 = L8W.A03(this, 140);
                csz.A0n(fbUserSession);
                csz.A0o(migColorSchemeA0H);
                csz.A0l(r6);
                C3119Lnv c3119Lnv = new C3119Lnv();
                c3119Lnv.A04 = fbUserSession;
                c3119Lnv.A06 = migColorSchemeA0H;
                c3119Lnv.A09 = z;
                c3119Lnv.A01 = j;
                c3119Lnv.A00 = j2;
                c3119Lnv.A02 = this;
                c3119Lnv.A03 = parentFragmentManager;
                c3119Lnv.A05 = threadKeyA0G;
                c3119Lnv.A07 = r6;
                c3119Lnv.A08 = l8wA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3119Lnv;
            }
        }
        throw 001.A0Q("ThreadKey required");
    }
}
