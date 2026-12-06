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
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C1617L7k;
import X.C3044Lmi;
import X.Fv9;
import X.Gsf;
import X.InterfaceC6737NTf;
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
import com.facebook.presence.api.model.NotePromptResponse;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotePromptResponseConsumptionActionSheetFragment extends MigBottomSheetDialogFragment {
    public InterfaceC6737NTf A00;
    public final 0V3 A01 = C1617L7k.A02(0Rv.A0C, this, 148);

    public Gsf A1p() {
        return new QNo(60);
    }

    public void A1v() {
        InterfaceC6737NTf interfaceC6737NTf = this.A00;
        if (interfaceC6737NTf != null) {
            interfaceC6737NTf.ELz();
        }
    }

    public 1Jx A23(1PS r9) throws IllegalAccessException {
        Parcelable.Creator creator;
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        0YG parentFragmentManager = getParentFragmentManager();
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle != null) {
            Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(ThreadKey.class.getDeclaredField("CREATOR"));
            if (creatorA0P == null) {
                throw AbstractC1603L6w.A0i(ThreadKey.class);
            }
            ThreadKey threadKeyA0G = Fv9.A0G(bundle, creatorA0P, ThreadKey.class, "thread_key");
            if (threadKeyA0G != null) {
                Bundle bundle2 = ((Fragment) this).mArguments;
                if (bundle2 != null) {
                    Object objA0z = AbstractC1601L6u.A0z(NotePromptResponse.class);
                    if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                        throw AbstractC1603L6w.A0i(NotePromptResponse.class);
                    }
                    NotePromptResponse notePromptResponse = (NotePromptResponse) Fv9.A0G(bundle2, creator, NotePromptResponse.class, "note_prompt_response");
                    if (notePromptResponse != null) {
                        4ax r2 = (4ax) ANS.A0j(this.A01.getValue());
                        C1617L7k c1617L7kA04 = C1617L7k.A04(this, 147);
                        csz.A0n(fbUserSession);
                        csz.A0g(migColorSchemeA0H);
                        csz.A0i(r2);
                        C3044Lmi c3044Lmi = new C3044Lmi();
                        c3044Lmi.A01 = fbUserSession;
                        c3044Lmi.A00 = parentFragmentManager;
                        c3044Lmi.A02 = threadKeyA0G;
                        c3044Lmi.A03 = migColorSchemeA0H;
                        c3044Lmi.A04 = notePromptResponse;
                        c3044Lmi.A05 = r2;
                        c3044Lmi.A06 = c1617L7kA04;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c3044Lmi;
                    }
                }
                throw 001.A0Q("Note prompt response required");
            }
        }
        throw 001.A0Q("Thread key required");
    }
}
