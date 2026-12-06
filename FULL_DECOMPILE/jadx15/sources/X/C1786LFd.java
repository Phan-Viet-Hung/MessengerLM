package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1786LFd extends 38y implements 5o5 {
    public static final String __redex_internal_original_name = "NotePromptResponseCreationFragment";
    public FbUserSession A00;
    public LithoView A01;
    public MigColorScheme A02;
    public NotePrompt A03;
    public C5423Mpe A04;
    public C4673MYv A05;
    public QKX A06;
    public boolean A07;
    public Context A08;
    public InputMethodManager A09;
    public 5KX A0A;
    public NoteViewerDataModel A0B;
    public final 1Pz A0C = new 1Pz();
    public final 0V3 A0D;
    public final 0V3 A0E;

    public C1786LFd() {
        Integer num = 0Rv.A0C;
        this.A0E = C6559NMh.A01(num, this, 34);
        this.A0D = C6559NMh.A01(num, this, 33);
    }

    public static final C1786LFd A01(NotePrompt notePrompt, NoteViewerDataModel noteViewerDataModel, boolean z) {
        C1786LFd c1786LFd = new C1786LFd();
        Bundle bundleA06 = 001.A06();
        0Da.A02(bundleA06, notePrompt, "note_prompt");
        0Da.A02(bundleA06, noteViewerDataModel, "note_viewer_data_model");
        bundleA06.putBoolean("is_prompt_owner", z);
        c1786LFd.setArguments(bundleA06);
        return c1786LFd;
    }

    public void A1e(Bundle bundle) throws IllegalAccessException {
        Parcelable.Creator creator;
        this.A08 = requireContext();
        this.A00 = Fv8.A0E(this);
        this.A02 = 18m.A0H();
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(NotePrompt.class.getDeclaredField("CREATOR"));
            if (creatorA0P == null) {
                throw AbstractC1603L6w.A0i(NotePrompt.class);
            }
            NotePrompt notePrompt = (NotePrompt) Fv9.A0G(bundle2, creatorA0P, NotePrompt.class, "note_prompt");
            if (notePrompt != null) {
                this.A03 = notePrompt;
                Bundle bundle3 = ((Fragment) this).mArguments;
                if (bundle3 != null) {
                    Object objA0z = AbstractC1601L6u.A0z(NoteViewerDataModel.class);
                    if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                        throw AbstractC1603L6w.A0i(NoteViewerDataModel.class);
                    }
                    NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) Fv9.A0G(bundle3, creator, NoteViewerDataModel.class, "note_viewer_data_model");
                    if (noteViewerDataModel != null) {
                        this.A0B = noteViewerDataModel;
                        Bundle bundle4 = ((Fragment) this).mArguments;
                        this.A07 = bundle4 != null ? bundle4.getBoolean("is_prompt_owner") : false;
                        return;
                    }
                }
                throw 001.A0Q("Note viewer data model required");
            }
        }
        throw 001.A0Q("Note Prompt required");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public boolean EPP() throws 0S4 {
        C4673MYv c4673MYv = this.A05;
        if (c4673MYv == null) {
            csz.A0x("notePromptResponseCreationController");
            throw 0S4.createAndThrow();
        }
        c4673MYv.A08.EUD();
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1107644986);
        this.A09 = HqF.A05(this);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A01 = lithoViewA0K;
        this.A06 = new QKX(lithoViewA0K);
        05s.A08(835704818, iA02);
        return lithoViewA0K;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-433468769);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A01 = null;
        05s.A08(-1858291798, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        this.A0A = 2C2.A00(view);
        190.A03(247509);
        Context context = this.A08;
        if (context == null) {
            AbstractC1600L6t.A1A();
        } else {
            MigColorScheme migColorScheme = this.A02;
            if (migColorScheme == null) {
                Fv3.A1B();
            } else {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    5KX r3 = this.A0A;
                    if (r3 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        InputMethodManager inputMethodManager = this.A09;
                        if (inputMethodManager == null) {
                            AbstractC1600L6t.A1G();
                        } else {
                            NotePrompt notePrompt = this.A03;
                            if (notePrompt == null) {
                                csz.A0x("notePrompt");
                            } else {
                                C4673MYv c4673MYv = new C4673MYv();
                                c4673MYv.A00 = context;
                                c4673MYv.A06 = migColorScheme;
                                c4673MYv.A03 = fbUserSession;
                                c4673MYv.A02 = this;
                                c4673MYv.A04 = r3;
                                c4673MYv.A01 = inputMethodManager;
                                c4673MYv.A07 = notePrompt;
                                c4673MYv.A05 = 19h.A00(131416);
                                c4673MYv.A08 = new C5821Mw5(c4673MYv);
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A05 = c4673MYv;
                                if (this.A04 == null) {
                                    this.A04 = new C5423Mpe(LifecycleOwnerKt.getLifecycleScope(this), fbUserSession, false);
                                }
                                LithoView lithoView = this.A01;
                                if (lithoView == null) {
                                    return;
                                }
                                FbUserSession fbUserSession2 = this.A00;
                                if (fbUserSession2 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    MigColorScheme migColorScheme2 = this.A02;
                                    if (migColorScheme2 == null) {
                                        Fv3.A1B();
                                    } else {
                                        NotePrompt notePrompt2 = this.A03;
                                        if (notePrompt2 == null) {
                                            csz.A0x("notePrompt");
                                        } else {
                                            boolean z = this.A07;
                                            C4673MYv c4673MYv2 = this.A05;
                                            if (c4673MYv2 == null) {
                                                csz.A0x("notePromptResponseCreationController");
                                            } else {
                                                C5821Mw5 c5821Mw5 = c4673MYv2.A08;
                                                1Pz r7 = this.A0C;
                                                C5412MpT c5412MpT = (C5412MpT) this.A0E.getValue();
                                                C5423Mpe c5423Mpe = this.A04;
                                                if (c5423Mpe == null) {
                                                    csz.A0x("textWatcher");
                                                } else {
                                                    QKX qkx = this.A06;
                                                    if (qkx != null) {
                                                        4ax r4 = (4ax) ANS.A0j(this.A0D.getValue());
                                                        csz.A0h(c5821Mw5);
                                                        csz.A0j(r7);
                                                        csz.A0k(c5412MpT);
                                                        csz.A0e(r4);
                                                        C3145LoL c3145LoL = new C3145LoL();
                                                        c3145LoL.A04 = fbUserSession2;
                                                        c3145LoL.A06 = migColorScheme2;
                                                        c3145LoL.A07 = notePrompt2;
                                                        c3145LoL.A0B = z;
                                                        c3145LoL.A09 = c5821Mw5;
                                                        c3145LoL.A01 = 60;
                                                        c3145LoL.A05 = r7;
                                                        c3145LoL.A02 = c5412MpT;
                                                        c3145LoL.A03 = c5423Mpe;
                                                        c3145LoL.A00 = 1.0f;
                                                        c3145LoL.A0A = qkx;
                                                        c3145LoL.A08 = r4;
                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView.A12(c3145LoL);
                                                        return;
                                                    }
                                                    csz.A0x("softInputStateHelper");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }
}
