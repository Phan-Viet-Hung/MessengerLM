package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFS extends 38y {
    public static final String __redex_internal_original_name = "NotePromptResponseSelfConsumptionFragment";
    public C4703MaF A00;
    public FbUserSession A01;
    public 5KX A02;
    public LithoView A03;
    public MigColorScheme A04;
    public NotePromptResponse A05;
    public GDF A06;
    public NoteViewerDataModel A07;
    public boolean A08;
    public boolean A09;
    public final 19I A0A = 19h.A00(98853);

    public static final void A01(5KX r3, NotePromptResponse notePromptResponse, NoteViewerDataModel noteViewerDataModel, boolean z) {
        csz.A0n(r3);
        csz.A0f(noteViewerDataModel);
        LFS lfs = new LFS();
        Bundle bundleA06 = 001.A06();
        0Da.A02(bundleA06, notePromptResponse, "note_prompt_response_metadata");
        0Da.A02(bundleA06, noteViewerDataModel, "note_viewer_data_model");
        bundleA06.putBoolean("is_note_prompt_owner", z);
        lfs.setArguments(bundleA06);
        r3.FtW(lfs, 0Rv.A0j, "PromptResponseSelfConsumptionFragment");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(LFS lfs) throws 0S4 {
        LithoView lithoView = lfs.A03;
        if (lithoView != null) {
            FbUserSession fbUserSession = lfs.A01;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                NotePromptResponse notePromptResponse = lfs.A05;
                if (notePromptResponse == null) {
                    csz.A0x("notePromptResponse");
                } else {
                    boolean z = lfs.A09;
                    MigColorScheme migColorScheme = lfs.A04;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                    } else {
                        C4703MaF c4703MaF = lfs.A00;
                        if (c4703MaF == null) {
                            csz.A0x("notePromptResponseSelfConsumptionController");
                        } else {
                            Ho8 ho8 = c4703MaF.A0B;
                            GDF gdf = lfs.A06;
                            if (gdf != null) {
                                List list = c4703MaF.A0D;
                                boolean z2 = c4703MaF.A0I;
                                csz.A0h(ho8);
                                csz.A0j(list);
                                C3083LnL c3083LnL = new C3083LnL();
                                c3083LnL.A00 = fbUserSession;
                                c3083LnL.A02 = notePromptResponse;
                                c3083LnL.A06 = z;
                                c3083LnL.A01 = migColorScheme;
                                c3083LnL.A04 = ho8;
                                c3083LnL.A03 = gdf;
                                c3083LnL.A05 = list;
                                c3083LnL.A07 = z2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A12(c3083LnL);
                                return;
                            }
                            AbstractC1600L6t.A1H();
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1e(Bundle bundle) throws IllegalAccessException, 0S4 {
        Parcelable.Creator creator;
        this.A01 = Fv8.A0E(this);
        this.A04 = 18m.A0H();
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(NotePromptResponse.class.getDeclaredField("CREATOR"));
            if (creatorA0P == null) {
                throw AbstractC1603L6w.A0i(NotePromptResponse.class);
            }
            NotePromptResponse notePromptResponse = (NotePromptResponse) Fv9.A0G(bundle2, creatorA0P, NotePromptResponse.class, "note_prompt_response_metadata");
            if (notePromptResponse != null) {
                this.A05 = notePromptResponse;
                Bundle bundle3 = ((Fragment) this).mArguments;
                if (bundle3 != null) {
                    Object objA0z = AbstractC1601L6u.A0z(NoteViewerDataModel.class);
                    if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                        throw AbstractC1603L6w.A0i(NoteViewerDataModel.class);
                    }
                    NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) Fv9.A0G(bundle3, creator, NoteViewerDataModel.class, "note_viewer_data_model");
                    if (noteViewerDataModel != null) {
                        this.A07 = noteViewerDataModel;
                        Bundle bundle4 = ((Fragment) this).mArguments;
                        this.A09 = bundle4 != null ? bundle4.getBoolean("is_note_prompt_owner") : false;
                        NoteViewerDataModel noteViewerDataModel2 = this.A07;
                        if (noteViewerDataModel2 == null) {
                            csz.A0x("noteViewerDataModel");
                            throw 0S4.createAndThrow();
                        }
                        this.A08 = noteViewerDataModel2.A03 != null;
                        Context contextRequireContext = requireContext();
                        NoteViewerDataModel noteViewerDataModel3 = this.A07;
                        if (noteViewerDataModel3 == null) {
                            csz.A0x("noteViewerDataModel");
                            throw 0S4.createAndThrow();
                        }
                        8eU r6 = noteViewerDataModel3.A02;
                        UAF uaf = noteViewerDataModel3.A03;
                        NotePromptResponse notePromptResponse2 = this.A05;
                        if (notePromptResponse2 == null) {
                            csz.A0x("notePromptResponse");
                            throw 0S4.createAndThrow();
                        }
                        this.A06 = new GDF(contextRequireContext, noteViewerDataModel3.A01, r6, uaf, (ThreadKey) null, noteViewerDataModel3.A04, (5LN) null, notePromptResponse2.A03, noteViewerDataModel3.A05, (Integer) null, noteViewerDataModel3.A00, false, noteViewerDataModel3.A06, false);
                        return;
                    }
                }
                throw 001.A0Q("Note viewer data model required");
            }
        }
        throw 001.A0Q("Prompt response metadata required");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1213199169);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A03 = lithoViewA0K;
        05s.A08(104485328, iA02);
        return lithoViewA0K;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1863280927);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A03 = null;
        05s.A08(-938527950, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:32:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:36:0x0104  */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        C4703MaF c4703MaF;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = 2C2.A00(view);
        Context contextA02 = HqA.A02(this, 247512);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
        } else {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            5KX r9 = this.A02;
            if (r9 == null) {
                csz.A0x("contentViewManager");
            } else {
                MigColorScheme migColorScheme = this.A04;
                if (migColorScheme == null) {
                    Fv3.A1B();
                } else {
                    NotePromptResponse notePromptResponse = this.A05;
                    if (notePromptResponse == null) {
                        csz.A0x("notePromptResponse");
                    } else {
                        NoteViewerDataModel noteViewerDataModel = this.A07;
                        if (noteViewerDataModel == null) {
                            csz.A0x("noteViewerDataModel");
                        } else {
                            boolean z = this.A09;
                            NIU niuA14 = AbstractC1600L6t.A14(this, 50);
                            C4703MaF c4703MaF2 = new C4703MaF();
                            c4703MaF2.A00 = contextA02;
                            c4703MaF2.A03 = fbUserSession;
                            c4703MaF2.A01 = this;
                            c4703MaF2.A02 = lifecycleScope;
                            c4703MaF2.A05 = r9;
                            c4703MaF2.A08 = migColorScheme;
                            c4703MaF2.A09 = notePromptResponse;
                            c4703MaF2.A0A = noteViewerDataModel;
                            c4703MaF2.A0H = z;
                            c4703MaF2.A0G = niuA14;
                            c4703MaF2.A06 = 19h.A00(131416);
                            Integer num = 0Rv.A0C;
                            c4703MaF2.A0F = C1617L7k.A02(num, c4703MaF2, 151);
                            c4703MaF2.A0I = true;
                            c4703MaF2.A0D = QJa.A00;
                            c4703MaF2.A0E = C1617L7k.A02(num, c4703MaF2, 150);
                            c4703MaF2.A04 = new 26J(500L);
                            c4703MaF2.A0C = new Ni6(c4703MaF2, 1);
                            c4703MaF2.A0B = new C5815Mvz(c4703MaF2, 0);
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A00 = c4703MaF2;
                            NotePromptResponse notePromptResponse2 = this.A05;
                            if (notePromptResponse2 == null) {
                                csz.A0x("notePromptResponse");
                            } else {
                                1G9.A07(new NI3(c4703MaF2, String.valueOf(notePromptResponse2.A01), (5Bx) null), c4703MaF2.A02);
                                C4703MaF c4703MaF3 = this.A00;
                                if (c4703MaF3 == null) {
                                    csz.A0x("notePromptResponseSelfConsumptionController");
                                } else if (this.A08) {
                                    19I.A0H(this.A0A);
                                    if (this.A01 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        boolean z2 = 18k.A1Y(1B2.A06(), 72339876475572650L) ? false : true;
                                        c4703MaF3.A0I = z2;
                                        c4703MaF = this.A00;
                                        if (c4703MaF == null) {
                                            c4703MaF.A07 = new Nhb(c4703MaF.A00, c4703MaF.A0C, false, true);
                                            getParentFragmentManager().A1P(new C5478MqX(this, 3), this, "SelfConsumptionActionSheetFragment");
                                            A02(this);
                                            return;
                                        }
                                        csz.A0x("notePromptResponseSelfConsumptionController");
                                    }
                                } else {
                                    c4703MaF3.A0I = z2;
                                    c4703MaF = this.A00;
                                    if (c4703MaF == null) {
                                        c4703MaF.A07 = new Nhb(c4703MaF.A00, c4703MaF.A0C, false, true);
                                        getParentFragmentManager().A1P(new C5478MqX(this, 3), this, "SelfConsumptionActionSheetFragment");
                                        A02(this);
                                        return;
                                    }
                                    csz.A0x("notePromptResponseSelfConsumptionController");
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
