package X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsFragment$fetchSelectedAudienceCount$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1790LFh extends 38y implements 5o5 {
    public static final String __redex_internal_original_name = "NotesSettingsFragment";
    public Context A02;
    public Vw9 A03;
    public 2lG A04;
    public 8eU A05;
    public FbUserSession A06;
    public 4aA A07;
    public NotesAudienceControlType A08;
    public NotesAudienceControlType A09;
    public NotesCreationScreenInfoManager A0A;
    public 8iT A0B;
    public ImmutableList A0C;
    public Long A0D;
    public boolean A0E;
    public boolean A0F;
    public int A0G;
    public 5KX A0H;
    public C5481Mqa A0I;
    public LithoView A0J;
    public volatile Integer A0N;
    public volatile Integer A0O;
    public volatile boolean A0P;
    public volatile boolean A0Q;
    public int A01 = 24;
    public int A00 = 24;
    public boolean A0K = true;
    public final Function0 A0M = C1617L7k.A04(this, 116);
    public final MZU A0L = new MZU(this);

    public static final void A01(C1790LFh c1790LFh) {
        5KX r0 = c1790LFh.A0H;
        if (r0 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        if (r0.E4M() && c1790LFh.isAdded()) {
            c1790LFh.getParentFragmentManager().A1T("NotesPreferenceFragment", 001.A06());
            5KX r1 = c1790LFh.A0H;
            if (r1 == null) {
                csz.A0x("contentViewManager");
                throw 0S4.createAndThrow();
            }
            r1.FUk("NotesPreferenceFragment");
        }
    }

    public static final void A02(C1790LFh c1790LFh) {
        c1790LFh.A0P = false;
        c1790LFh.A0O = null;
        C5481Mqa c5481Mqa = c1790LFh.A0I;
        if (c5481Mqa == null) {
            c5481Mqa = (C5481Mqa) 190.A03(131126);
            c1790LFh.getViewLifecycleOwner().getLifecycle().addObserver(c5481Mqa);
            c1790LFh.A0I = c5481Mqa;
        }
        ((3ET) c5481Mqa.A02.getValue()).A0C("CloseFriendsListSizeFetcher");
        C5481Mqa c5481Mqa2 = c1790LFh.A0I;
        if (c5481Mqa2 != null) {
            C4624MWy c4624MWy = new C4624MWy(c1790LFh);
            FbUserSession fbUserSession = c1790LFh.A06;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            02k.A05("fetchAndSubscribeCloseFriends", -1263361191);
            try {
                L8T l8t = new L8T(c4624MWy, 1);
                352 r19 = (352) c5481Mqa2.A02.getValue();
                1ck r23 = 7Br.A0O(7Br.A0Q(), new 1cj(LUH.class, "CloseFriendsListSize", (String) null, "fbandroid", NJQ.A00, -590218968, 0, 2173401450L, 2173401450L, false));
                r23.A0B();
                r19.A07(fbUserSession, new S07(l8t, 8), new C5648MtI(l8t, 1), r23, "CloseFriendsListSizeFetcher", (ExecutorService) 19I.A0F(c5481Mqa2.A01));
                int i = 319057802;
            } finally {
                02k.A00(1021598372);
            }
        }
    }

    public static final void A03(C1790LFh c1790LFh, int i) {
        c1790LFh.A0G = i;
        LithoView lithoView = c1790LFh.A0J;
        if (lithoView != null) {
            FbUserSession fbUserSession = c1790LFh.A06;
            Function0 function0 = null;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            MZU mzu = c1790LFh.A0L;
            boolean zA04 = c1790LFh.A04();
            NotesAudienceControlType notesAudienceControlType = c1790LFh.A09;
            if (notesAudienceControlType == null) {
                csz.A0x("selectedAudienceOptionTag");
                throw 0S4.createAndThrow();
            }
            int i2 = c1790LFh.A01;
            5KX r9 = c1790LFh.A0H;
            if (r9 == null) {
                csz.A0x("contentViewManager");
                throw 0S4.createAndThrow();
            }
            4aA r8 = c1790LFh.A07;
            if (r8 == null) {
                csz.A0x("notesCreationLogger");
                throw 0S4.createAndThrow();
            }
            8eU r7 = c1790LFh.A05;
            2lG r6 = c1790LFh.A04;
            Long l = c1790LFh.A0D;
            boolean z = c1790LFh.A0F;
            Integer num = c1790LFh.A0N;
            if (c1790LFh.A0F && c1790LFh.A0P) {
                function0 = c1790LFh.A0M;
            }
            boolean z2 = c1790LFh.A0K;
            csz.A0o(migColorSchemeA0H);
            csz.A0f(mzu);
            Iyw iyw = new Iyw();
            iyw.A04 = fbUserSession;
            iyw.A06 = migColorSchemeA0H;
            iyw.A09 = mzu;
            iyw.A0D = zA04;
            iyw.A08 = notesAudienceControlType;
            iyw.A00 = i2;
            iyw.A05 = r9;
            iyw.A01 = i;
            iyw.A07 = r8;
            iyw.A03 = r7;
            iyw.A02 = r6;
            iyw.A0B = l;
            iyw.A0F = z;
            iyw.A0A = num;
            iyw.A0C = function0;
            iyw.A0E = z2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A12(iyw);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    private final boolean A04() throws 0S4 {
        boolean z;
        boolean z2;
        8iT r2 = this.A0B;
        if (r2 == null) {
            csz.A0x("notesSharedPreferences");
            throw 0S4.createAndThrow();
        }
        NotesAudienceControlType notesAudienceControlType = this.A09;
        if (notesAudienceControlType == null) {
            csz.A0x("selectedAudienceOptionTag");
            throw 0S4.createAndThrow();
        }
        NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.CUSTOM;
        int iA02 = r2.A02(notesAudienceControlType == notesAudienceControlType2 ? NotesAudienceListType.ALLOWLIST : NotesAudienceListType.BLOCKLIST);
        NotesAudienceControlType notesAudienceControlType3 = this.A09;
        if (notesAudienceControlType3 == null) {
            csz.A0x("selectedAudienceOptionTag");
            throw 0S4.createAndThrow();
        }
        NotesAudienceControlType notesAudienceControlType4 = this.A08;
        if (notesAudienceControlType4 == null) {
            csz.A0x("oldSelectedAudienceType");
            throw 0S4.createAndThrow();
        }
        if (notesAudienceControlType3 == notesAudienceControlType4) {
            z = this.A0E ? false : true;
        }
        boolean zA0q = 002.A0q(this.A00, this.A01);
        if (notesAudienceControlType3 == notesAudienceControlType2) {
            z2 = iA02 == 0;
        }
        return ((z || z2) && zA0q) ? false : true;
    }

    public void A1e(Bundle bundle) {
        Bundle bundle2 = ((Fragment) this).mArguments;
        this.A05 = (8eU) (bundle2 != null ? bundle2.getSerializable("original_entrypoint_key") : null);
        Bundle bundle3 = ((Fragment) this).mArguments;
        this.A04 = (2lG) (bundle3 != null ? bundle3.getSerializable("action_context_button_entrypoint_key") : null);
        Bundle bundle4 = ((Fragment) this).mArguments;
        this.A0D = (Long) (bundle4 != null ? bundle4.getSerializable("previous_note_id_key") : null);
        Bundle bundle5 = ((Fragment) this).mArguments;
        boolean z = false;
        if (bundle5 != null && bundle5.getBoolean("is_status", false)) {
            z = true;
        }
        this.A0F = z;
        Bundle bundle6 = ((Fragment) this).mArguments;
        if (bundle6 == null || !bundle6.containsKey("close_friends_list_size")) {
            return;
        }
        Bundle bundle7 = ((Fragment) this).mArguments;
        this.A0N = bundle7 != null ? Integer.valueOf(bundle7.getInt("close_friends_list_size")) : null;
    }

    public final void A1j() {
        A03(this, this.A0G);
        1G9.A06(new NotesSettingsFragment$fetchSelectedAudienceCount$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this), new NIC(this, null, 25), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public boolean EPP() throws 0S4 {
        4aA r1 = this.A07;
        if (r1 == null) {
            csz.A0x("notesCreationLogger");
        } else {
            r1.A07(6);
            4aA r4 = this.A07;
            if (r4 == null) {
                csz.A0x("notesCreationLogger");
            } else {
                if (this.A06 != null) {
                    r4.A08((MHY) null, 2lG.A0P, this.A04, (JH0) null, this.A05, this.A0D);
                    if (A04()) {
                        NotesAudienceControlType notesAudienceControlType = this.A08;
                        if (notesAudienceControlType == null) {
                            csz.A0x("oldSelectedAudienceType");
                        } else {
                            NotesAudienceControlType notesAudienceControlType2 = this.A09;
                            if (notesAudienceControlType2 == null) {
                                csz.A0x("selectedAudienceOptionTag");
                            } else if (notesAudienceControlType != notesAudienceControlType2 || this.A00 != this.A01) {
                                190.A03(82008);
                                Context context = this.A02;
                                if (context != null) {
                                    HvU hvUA03 = 7lj.A03(context, 18m.A0H());
                                    hvUA03.A0L(2132040045);
                                    hvUA03.A03(this.A0F ? 2132038363 : 2132033279);
                                    hvUA03.A0F(new DialogInterfaceOnClickListenerC5390Mna(this, 6), 2132033277);
                                    DialogInterfaceOnClickListenerC5390Mna.A00(hvUA03, this, 7, 2132033278);
                                    Vw9 vw9A0K = hvUA03.A0K();
                                    this.A03 = vw9A0K;
                                    vw9A0K.show();
                                    return true;
                                }
                                AbstractC1600L6t.A1A();
                            }
                        }
                    }
                    A01(this);
                    return true;
                }
                18k.A1I();
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        8iT r2;
        NotesAudienceControlType notesAudienceControlTypeA03;
        boolean z;
        8iT r0;
        FbUserSession fbUserSession;
        Context context;
        int iA02 = 05s.A02(-2048670842);
        this.A02 = requireContext();
        FbUserSession fbUserSessionA0E = Fv8.A0E(this);
        this.A06 = fbUserSessionA0E;
        if (fbUserSessionA0E == null) {
            csz.A0x("fbUserSession");
        } else {
            this.A0B = (8iT) 1DJ.A06(fbUserSessionA0E, 131125);
            190.A03(213721);
            FbUserSession fbUserSession2 = this.A06;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
            } else {
                this.A0A = new NotesCreationScreenInfoManager(fbUserSession2);
                if (this.A0F) {
                    190.A03(98874);
                    if (this.A06 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        boolean z2 = 18k.A1Y(1B2.A06(), 2378185531402890769L);
                        this.A0K = z2;
                        r2 = this.A0B;
                        if (r2 == null) {
                            csz.A0x("notesSharedPreferences");
                        } else {
                            1Dn r1 = 8iT.A02;
                            notesAudienceControlTypeA03 = r2.A03(false, true);
                            z = this.A0F;
                            boolean z3 = this.A0K;
                            if (z && !z3 && notesAudienceControlTypeA03 == NotesAudienceControlType.CONTACTS) {
                                notesAudienceControlTypeA03 = NotesAudienceControlType.FRIENDS;
                            }
                            this.A08 = notesAudienceControlTypeA03;
                            this.A09 = notesAudienceControlTypeA03;
                            r0 = this.A0B;
                            if (r0 == null) {
                                csz.A0x("notesSharedPreferences");
                            } else {
                                int iA01 = r0.A01();
                                this.A00 = iA01;
                                this.A01 = iA01;
                                fbUserSession = this.A06;
                                if (fbUserSession == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    this.A07 = (4aA) 1DJ.A06(fbUserSession, 131104);
                                    context = this.A02;
                                    if (context == null) {
                                        LithoView lithoView = new LithoView(context, (AttributeSet) null);
                                        this.A0J = lithoView;
                                        05s.A08(493019932, iA02);
                                        return lithoView;
                                    }
                                    AbstractC1600L6t.A1A();
                                }
                            }
                        }
                    }
                } else {
                    this.A0K = z2;
                    r2 = this.A0B;
                    if (r2 == null) {
                        csz.A0x("notesSharedPreferences");
                    } else {
                        1Dn r3 = 8iT.A02;
                        notesAudienceControlTypeA03 = r2.A03(false, true);
                        z = this.A0F;
                        boolean z4 = this.A0K;
                        if (z) {
                            notesAudienceControlTypeA03 = NotesAudienceControlType.FRIENDS;
                        }
                        this.A08 = notesAudienceControlTypeA03;
                        this.A09 = notesAudienceControlTypeA03;
                        r0 = this.A0B;
                        if (r0 == null) {
                            csz.A0x("notesSharedPreferences");
                        } else {
                            int iA03 = r0.A01();
                            this.A00 = iA03;
                            this.A01 = iA03;
                            fbUserSession = this.A06;
                            if (fbUserSession == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                this.A07 = (4aA) 1DJ.A06(fbUserSession, 131104);
                                context = this.A02;
                                if (context == null) {
                                    LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
                                    this.A0J = lithoView2;
                                    05s.A08(493019932, iA02);
                                    return lithoView2;
                                }
                                AbstractC1600L6t.A1A();
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1280867142);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        Vw9 vw9 = this.A03;
        if (vw9 != null) {
            vw9.dismiss();
        }
        this.A03 = null;
        this.A0J = null;
        this.A0P = false;
        C5481Mqa c5481Mqa = this.A0I;
        if (c5481Mqa != null) {
            ((3ET) c5481Mqa.A02.getValue()).A0C("CloseFriendsListSizeFetcher");
        }
        this.A0I = null;
        05s.A08(667094718, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A0H = 2C2.A00(view);
        getChildFragmentManager().A1P(new C5478MqX(this, 0), getViewLifecycleOwner(), QJC.A00(17));
        A02(this);
        A1j();
    }
}
