package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptPaginationInfo;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.loader.NotePromptResponsesLoader;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.ui.consumption.prompts.NotePromptConsumptionFragment$loadResponses$$inlined$CoroutineExceptionHandler$1;
import com.facebook.user.model.User;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFU extends 38y {
    public static final String __redex_internal_original_name = "NotePromptConsumptionFragment";
    public FbUserSession A00;
    public NotePrompt A01;
    public NotePromptPaginationInfo A02;
    public NotePromptResponsesLoader A03;
    public 5KX A04;
    public LithoView A05;
    public MigColorScheme A06;
    public NotePromptsLoader A07;
    public GDF A08;
    public NoteViewerDataModel A09;
    public C4672MYu A0A;
    public boolean A0B;
    public final Function0 A0E = C1617L7k.A04(this, 146);
    public final List A0C = 001.A0z();
    public final 0V3 A0D = C1617L7k.A03(this, 145);

    /* JADX WARN: Code duplicated, block: B:56:0x0150  */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:59:0x0159  */
    /* JADX WARN: Code duplicated, block: B:61:0x015d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void A01(Bundle bundle, LFU lfu, String str) {
        NotePrompt notePrompt;
        C4672MYu c4672MYu;
        Parcelable.Creator creator;
        NotePromptResponse notePromptResponse;
        int iHashCode = str.hashCode();
        if (iHashCode != -813549446) {
            if (iHashCode != -583864765) {
                if (iHashCode == 1521957460 && str.equals("PromptResponseCreationFragment")) {
                    Object objA0z = AbstractC1601L6u.A0z(NotePromptResponse.class);
                    if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                        throw AbstractC1603L6w.A0i(NotePromptResponse.class);
                    }
                    Parcelable parcelableA0G = Fv9.A0G(bundle, creator, NotePromptResponse.class, "mutation_result_response");
                    if (!(parcelableA0G instanceof NotePromptResponse) || (notePromptResponse = (NotePromptResponse) parcelableA0G) == null) {
                        notePrompt = lfu.A01;
                        if (notePrompt == null) {
                            csz.A0x("notePrompt");
                        } else {
                            if (notePrompt.A00 != 0) {
                                return;
                            }
                            c4672MYu = lfu.A0A;
                            if (c4672MYu != null) {
                                c4672MYu.A08.Ect();
                                return;
                            }
                            csz.A0x("consumptionController");
                        }
                    } else {
                        NotePrompt notePrompt2 = lfu.A01;
                        if (notePrompt2 == null) {
                            csz.A0x("notePrompt");
                        } else if (notePrompt2.A05 == null) {
                            int i = notePrompt2.A00 + 1;
                            long j = notePrompt2.A03;
                            User user = notePrompt2.A06;
                            String str2 = notePrompt2.A08;
                            long j2 = notePrompt2.A01;
                            long j3 = notePrompt2.A02;
                            NotePromptResponse notePromptResponse2 = notePrompt2.A04;
                            List list = notePrompt2.A09;
                            boolean z = notePrompt2.A0A;
                            Double d = notePrompt2.A07;
                            csz.A0q(user, 1);
                            csz.A0f(str2);
                            lfu.A01 = new NotePrompt(notePromptResponse2, notePromptResponse, user, d, str2, list, i, j, j2, j3, z);
                            lfu.A0C.add(0, notePromptResponse);
                            lfu.A0B = true;
                            A02(lfu);
                            notePrompt = lfu.A01;
                            if (notePrompt == null) {
                                csz.A0x("notePrompt");
                            } else {
                                if (notePrompt.A00 != 0) {
                                    return;
                                }
                                c4672MYu = lfu.A0A;
                                if (c4672MYu != null) {
                                    c4672MYu.A08.Ect();
                                    return;
                                }
                                csz.A0x("consumptionController");
                            }
                        } else {
                            notePrompt = lfu.A01;
                            if (notePrompt == null) {
                                csz.A0x("notePrompt");
                            } else {
                                if (notePrompt.A00 != 0) {
                                    return;
                                }
                                c4672MYu = lfu.A0A;
                                if (c4672MYu != null) {
                                    c4672MYu.A08.Ect();
                                    return;
                                }
                                csz.A0x("consumptionController");
                            }
                        }
                    }
                } else {
                    notePrompt = lfu.A01;
                    if (notePrompt == null) {
                        csz.A0x("notePrompt");
                    } else {
                        if (notePrompt.A00 != 0) {
                            return;
                        }
                        c4672MYu = lfu.A0A;
                        if (c4672MYu != null) {
                            c4672MYu.A08.Ect();
                            return;
                        }
                        csz.A0x("consumptionController");
                    }
                }
            } else if (str.equals("NotePromptActionSheetFragment") && bundle.getBoolean("should_dismiss_hosting_fragment")) {
                C4672MYu c4672MYu2 = lfu.A0A;
                if (c4672MYu2 == null) {
                    csz.A0x("consumptionController");
                } else {
                    c4672MYu2.A08.Ect();
                    notePrompt = lfu.A01;
                    if (notePrompt == null) {
                        csz.A0x("notePrompt");
                    } else {
                        if (notePrompt.A00 != 0) {
                            return;
                        }
                        c4672MYu = lfu.A0A;
                        if (c4672MYu != null) {
                            c4672MYu.A08.Ect();
                            return;
                        }
                        csz.A0x("consumptionController");
                    }
                }
            } else {
                notePrompt = lfu.A01;
                if (notePrompt == null) {
                    csz.A0x("notePrompt");
                } else {
                    if (notePrompt.A00 != 0) {
                        return;
                    }
                    c4672MYu = lfu.A0A;
                    if (c4672MYu != null) {
                        c4672MYu.A08.Ect();
                        return;
                    }
                    csz.A0x("consumptionController");
                }
            }
        } else if (str.equals("PromptResponseSelfConsumptionFragment")) {
            String string = bundle.getString("pending_deletion_response");
            NotePrompt notePrompt3 = lfu.A01;
            if (notePrompt3 == null) {
                csz.A0x("notePrompt");
            } else {
                NotePromptResponse notePromptResponse3 = notePrompt3.A05;
                if (String.valueOf(notePromptResponse3 != null ? Long.valueOf(notePromptResponse3.A01) : null).equals(string)) {
                    NotePrompt notePrompt4 = lfu.A01;
                    if (notePrompt4 == null) {
                        csz.A0x("notePrompt");
                    } else {
                        int i2 = notePrompt4.A00 - 1;
                        long j4 = notePrompt4.A03;
                        User user2 = notePrompt4.A06;
                        String str3 = notePrompt4.A08;
                        long j5 = notePrompt4.A01;
                        long j6 = notePrompt4.A02;
                        NotePromptResponse notePromptResponse4 = notePrompt4.A04;
                        List list2 = notePrompt4.A09;
                        boolean z2 = notePrompt4.A0A;
                        Double d2 = notePrompt4.A07;
                        csz.A0q(user2, 1);
                        csz.A0f(str3);
                        lfu.A01 = new NotePrompt(notePromptResponse4, null, user2, d2, str3, list2, i2, j4, j5, j6, z2);
                        List list3 = lfu.A0C;
                        for (Object obj : list3) {
                            if (String.valueOf(((NotePromptResponse) obj).A01).equals(string)) {
                                if (obj != null) {
                                    list3.remove(obj);
                                    lfu.A0B = true;
                                    A02(lfu);
                                    break;
                                }
                            }
                        }
                        notePrompt = lfu.A01;
                        if (notePrompt == null) {
                            csz.A0x("notePrompt");
                        } else {
                            if (notePrompt.A00 != 0) {
                                return;
                            }
                            c4672MYu = lfu.A0A;
                            if (c4672MYu != null) {
                                c4672MYu.A08.Ect();
                                return;
                            }
                            csz.A0x("consumptionController");
                        }
                    }
                } else {
                    notePrompt = lfu.A01;
                    if (notePrompt == null) {
                        csz.A0x("notePrompt");
                    } else {
                        if (notePrompt.A00 != 0) {
                            return;
                        }
                        c4672MYu = lfu.A0A;
                        if (c4672MYu != null) {
                            c4672MYu.A08.Ect();
                            return;
                        }
                        csz.A0x("consumptionController");
                    }
                }
            }
        } else {
            notePrompt = lfu.A01;
            if (notePrompt == null) {
                csz.A0x("notePrompt");
            } else {
                if (notePrompt.A00 != 0) {
                    return;
                }
                c4672MYu = lfu.A0A;
                if (c4672MYu != null) {
                    c4672MYu.A08.Ect();
                    return;
                }
                csz.A0x("consumptionController");
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A02(LFU lfu) {
        LithoView lithoView = lfu.A05;
        if (lithoView != null) {
            FbUserSession fbUserSession = lfu.A00;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                NotePrompt notePrompt = lfu.A01;
                if (notePrompt == null) {
                    csz.A0x("notePrompt");
                } else {
                    List list = lfu.A0C;
                    GDF gdf = lfu.A08;
                    if (gdf == null) {
                        AbstractC1600L6t.A1H();
                    } else {
                        C4672MYu c4672MYu = lfu.A0A;
                        if (c4672MYu == null) {
                            csz.A0x("consumptionController");
                        } else {
                            InterfaceC6737NTf interfaceC6737NTf = c4672MYu.A08;
                            MigColorScheme migColorScheme = lfu.A06;
                            if (migColorScheme != null) {
                                4ax r2 = (4ax) ANS.A0j(lfu.A0D.getValue());
                                Function0 function0 = lfu.A0E;
                                csz.A0h(interfaceC6737NTf);
                                csz.A0j(r2);
                                csz.A0k(function0);
                                C3082LnK c3082LnK = new C3082LnK();
                                c3082LnK.A00 = fbUserSession;
                                c3082LnK.A02 = notePrompt;
                                c3082LnK.A06 = list;
                                c3082LnK.A04 = gdf;
                                c3082LnK.A05 = interfaceC6737NTf;
                                c3082LnK.A01 = migColorScheme;
                                c3082LnK.A03 = r2;
                                c3082LnK.A07 = function0;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A12(c3082LnK);
                                return;
                            }
                            Fv3.A1B();
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    public static final void A03(LFU lfu, String str) {
        if (str == null) {
            lfu.A0C.clear();
        }
        1G9.A06(new NotePromptConsumptionFragment$loadResponses$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NHX(lfu, str, null, 8), LifecycleOwnerKt.getLifecycleScope(lfu));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1e(Bundle bundle) throws 0S4 {
        Parcelable.Creator creator;
        NotePrompt notePrompt;
        Parcelable.Creator creator2;
        NoteViewerDataModel noteViewerDataModel;
        this.A00 = Fv8.A0E(this);
        this.A06 = 18m.A0H();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        this.A07 = (NotePromptsLoader) 1DJ.A06(fbUserSession, 115865);
        Bundle bundleRequireArguments = requireArguments();
        Object objA0z = AbstractC1601L6u.A0z(NotePrompt.class);
        if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
            throw AbstractC1603L6w.A0i(NotePrompt.class);
        }
        Parcelable parcelableA0G = Fv9.A0G(bundleRequireArguments, creator, NotePrompt.class, "note_prompt_metadata");
        if (!(parcelableA0G instanceof NotePrompt) || (notePrompt = (NotePrompt) parcelableA0G) == null) {
            throw 001.A0Q("NotePrompt required");
        }
        this.A01 = notePrompt;
        Bundle bundleRequireArguments2 = requireArguments();
        Object objA0z2 = AbstractC1601L6u.A0z(NoteViewerDataModel.class);
        if (!(objA0z2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z2) == null) {
            throw AbstractC1603L6w.A0i(NoteViewerDataModel.class);
        }
        Parcelable parcelableA0G2 = Fv9.A0G(bundleRequireArguments2, creator2, NoteViewerDataModel.class, "note_viewer_data_model");
        if (!(parcelableA0G2 instanceof NoteViewerDataModel) || (noteViewerDataModel = (NoteViewerDataModel) parcelableA0G2) == null) {
            throw 001.A0Q("NoteViewerDataModel required");
        }
        this.A09 = noteViewerDataModel;
        Context contextRequireContext = requireContext();
        NoteViewerDataModel noteViewerDataModel2 = this.A09;
        if (noteViewerDataModel2 == null) {
            csz.A0x("noteViewerDataModel");
            throw 0S4.createAndThrow();
        }
        8eU r9 = noteViewerDataModel2.A02;
        UAF uaf = noteViewerDataModel2.A03;
        NotePrompt notePrompt2 = this.A01;
        if (notePrompt2 == null) {
            csz.A0x("notePrompt");
            throw 0S4.createAndThrow();
        }
        User user = notePrompt2.A06;
        1zm r15 = noteViewerDataModel2.A05;
        this.A08 = new GDF(contextRequireContext, noteViewerDataModel2.A01, r9, uaf, (ThreadKey) null, noteViewerDataModel2.A04, (5LN) null, user, r15, (Integer) null, noteViewerDataModel2.A00, false, noteViewerDataModel2.A06, false);
        190.A03(115866);
        FbUserSession fbUserSession2 = this.A00;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        NotePromptResponsesLoader notePromptResponsesLoader = new NotePromptResponsesLoader();
        notePromptResponsesLoader.A00 = fbUserSession2;
        notePromptResponsesLoader.A01 = 4HW.A1B(false);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = notePromptResponsesLoader;
        Iterator it = 7Bs.A11("PromptResponseCreationFragment", "PromptResponseSelfConsumptionFragment").iterator();
        while (it.hasNext()) {
            getParentFragmentManager().A1P(new C5478MqX(this, 1), this, 001.A0n(it));
        }
        Iterator it2 = Collections.singletonList("NotePromptActionSheetFragment").iterator();
        while (it2.hasNext()) {
            getChildFragmentManager().A1P(new C5478MqX(this, 2), this, 001.A0n(it2));
        }
        A03(this, null);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(2137166634);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A05 = lithoViewA0K;
        05s.A08(662800247, iA02);
        return lithoViewA0K;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        int iA02 = 05s.A02(1488520886);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A0C.clear();
        this.A02 = null;
        this.A05 = null;
        if (this.A0B) {
            NotePromptsLoader notePromptsLoader = this.A07;
            if (notePromptsLoader == null) {
                csz.A0x("promptLoader");
                throw 0S4.createAndThrow();
            }
            requireContext();
            NotePromptsLoader.A01(notePromptsLoader.A01, notePromptsLoader);
        }
        05s.A08(2057750896, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A04 = 2C2.A00(view);
        Context contextA02 = HqA.A02(this, 247510);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        5KX r6 = this.A04;
        if (r6 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        NotePrompt notePrompt = this.A01;
        if (notePrompt == null) {
            csz.A0x("notePrompt");
            throw 0S4.createAndThrow();
        }
        NoteViewerDataModel noteViewerDataModel = this.A09;
        if (noteViewerDataModel == null) {
            csz.A0x("noteViewerDataModel");
            throw 0S4.createAndThrow();
        }
        boolean zA1b = Fv5.A1b(fbUserSession, notePrompt.A06.A18);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        0YG childFragmentManager = getChildFragmentManager();
        csz.A0k(childFragmentManager);
        C4672MYu c4672MYu = new C4672MYu();
        c4672MYu.A00 = contextA02;
        c4672MYu.A03 = fbUserSession;
        c4672MYu.A04 = r6;
        c4672MYu.A06 = notePrompt;
        c4672MYu.A07 = noteViewerDataModel;
        c4672MYu.A09 = zA1b;
        c4672MYu.A02 = lifecycleScope;
        c4672MYu.A01 = childFragmentManager;
        c4672MYu.A05 = 1DJ.A01(fbUserSession, 131103);
        c4672MYu.A08 = new C5814Mvy(c4672MYu, 1);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c4672MYu;
        A02(this);
    }
}
