package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFX extends 38y {
    public static final String __redex_internal_original_name = "NotesFullScreenSelfConsumptionFragment";
    public FbUserSession A00;
    public 5KX A01;
    public Nhb A02;
    public Note A03;
    public 4ae A04;
    public 4ax A05;
    public GDF A06;
    public User A07;
    public String A08;
    public String A09;
    public LithoView A0D;
    public 7aW A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0C = true;
    public boolean A0B = true;
    public final 0V3 A0L = C1617L7k.A02(0Rv.A0C, this, 155);
    public final 19I A0J = 19h.A00(98853);
    public final 19I A0I = 19h.A00(131448);
    public List A0A = QJa.A00;
    public final C5815Mvz A0K = new C5815Mvz(this, 1);
    public final 26J A0H = new 26J(500);
    public final Ni6 A0M = new Ni6(this, 2);

    public static final LFX A01(UAF uaf, NoteWithUserInfo noteWithUserInfo, String str, boolean z) {
        csz.A0n(noteWithUserInfo);
        LFX lfx = new LFX();
        AbstractC1603L6w.A1A(lfx, noteWithUserInfo, uaf, str, z);
        return lfx;
    }

    public static final void A02(LFX lfx) {
        5KX r0 = lfx.A01;
        if (r0 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        if (r0.E4M()) {
            5KX r1 = lfx.A01;
            if (r1 == null) {
                csz.A0x("contentViewManager");
                throw 0S4.createAndThrow();
            }
            r1.FUk(__redex_internal_original_name);
        }
    }

    public static final void A03(LFX lfx) {
        2QA c3135LoB;
        LithoView lithoView = lfx.A0D;
        if (lithoView != null) {
            User user = lfx.A07;
            if (user != null) {
                Note note = lfx.A03;
                if (note == null) {
                    AbstractC1600L6t.A19();
                } else {
                    MigColorScheme migColorSchemeA0H = 18m.A0H();
                    FbUserSession fbUserSessionA0E = Fv8.A0E(lfx);
                    WeakReference weakReferenceA10 = 18k.A10(lfx);
                    List list = lfx.A0A;
                    String str = lfx.A09;
                    boolean z = lfx.A0C;
                    C5815Mvz c5815Mvz = lfx.A0K;
                    GDF gdf = lfx.A06;
                    if (gdf == null) {
                        AbstractC1600L6t.A1H();
                    } else {
                        String str2 = lfx.A08;
                        L8W l8wA03 = L8W.A03(weakReferenceA10, 146);
                        7Bs.A1O(fbUserSessionA0E, migColorSchemeA0H, list);
                        csz.A0k(c5815Mvz);
                        c3135LoB = new C3135LoB();
                        c3135LoB.A00 = fbUserSessionA0E;
                        c3135LoB.A01 = migColorSchemeA0H;
                        c3135LoB.A05 = user;
                        c3135LoB.A02 = note;
                        c3135LoB.A08 = list;
                        c3135LoB.A07 = str;
                        c3135LoB.A0A = z;
                        c3135LoB.A04 = c5815Mvz;
                        c3135LoB.A03 = gdf;
                        c3135LoB.A06 = str2;
                        c3135LoB.A09 = l8wA03;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                throw 0S4.createAndThrow();
            }
            c3135LoB = AbstractC1600L6t.A0P();
            lithoView.A12(c3135LoB);
        }
    }

    public static final void A04(LFX lfx, User user) {
        Uis uis = (Uis) 190.A03(180827);
        Context contextRequireContext = lfx.requireContext();
        FbUserSession fbUserSession = lfx.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        uis.A00(contextRequireContext, fbUserSession, (ThreadKey) null, user, "note_full_screen_self_consumption_fragment", (Function0) null, (Function0) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:19:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:31:0x0105  */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:37:0x011e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0148  */
    /* JADX WARN: Code duplicated, block: B:41:0x014d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
    /* JADX WARN: Code duplicated, block: B:45:0x015f  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public void A1e(Bundle bundle) throws IllegalAccessException, 0S4 {
        Parcelable.Creator creator;
        FbUserSession fbUserSession;
        FbUserSession fbUserSession2;
        4a3 r5;
        FbUserSession fbUserSession3;
        Context contextRequireContext;
        8eU r9;
        User user;
        1zm r15;
        NavigationTrigger navigationTriggerA05;
        boolean z;
        Note note;
        Note note2;
        Parcelable parcelable = (Parcelable) 081.A01(requireArguments(), Parcelable.class, "user");
        Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(User.class.getDeclaredField("CREATOR"));
        if (creatorA0P == null) {
            throw AbstractC1603L6w.A0i(User.class);
        }
        this.A07 = (Parcelable) 0Da.A01(creatorA0P, parcelable, User.class);
        Parcelable parcelable2 = (Parcelable) 081.A01(requireArguments(), Parcelable.class, "note");
        Object objA0z = AbstractC1601L6u.A0z(Note.class);
        if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
            throw AbstractC1603L6w.A0i(Note.class);
        }
        Note note3 = (Parcelable) 0Da.A01(creator, parcelable2, Note.class);
        if (note3 == null) {
            throw 001.A0Q("Note required");
        }
        this.A03 = note3;
        this.A09 = requireArguments().getString("audience_text");
        this.A0F = requireArguments().getBoolean("has_active_story");
        UAF uafA00 = 081.A00(requireArguments(), UAF.class, "notification_type");
        this.A00 = Fv8.A0E(this);
        if (uafA00 != null) {
            19I.A0H(this.A0J);
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
            } else {
                boolean z2 = 18k.A1Y(1B2.A06(), 72339876475572650L) ? false : true;
                this.A0C = z2;
                this.A02 = new Nhb(requireContext(), this.A0M, false, true);
                fbUserSession = this.A00;
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                } else {
                    this.A05 = (4ax) 1DJ.A06(fbUserSession, 131103);
                    this.A04 = (4ae) 195.A02(131105);
                    fbUserSession2 = this.A00;
                    if (fbUserSession2 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        r5 = (4a3) 1DJ.A06(fbUserSession2, 114723);
                        fbUserSession3 = this.A00;
                        if (fbUserSession3 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            this.A0E = (7aW) 1DJ.A06(fbUserSession3, 100052);
                            contextRequireContext = requireContext();
                            if (uafA00 != null) {
                                r9 = 8eU.A0g;
                            } else {
                                r9 = 8eU.A0G;
                            }
                            user = this.A07;
                            if (user != null) {
                                throw 001.A0Q("User required");
                            }
                            r15 = 1zm.A0V;
                            navigationTriggerA05 = NavigationTrigger.A05(__redex_internal_original_name);
                            z = this.A0F;
                            note = this.A03;
                            if (note == null) {
                                csz.A0x("note");
                            } else {
                                this.A06 = new GDF(contextRequireContext, (6WD) null, r9, uafA00, (ThreadKey) null, navigationTriggerA05, r5.A00(note), user, r15, 0Rv.A01, 0, false, z, false);
                                getParentFragmentManager().A1P(new C5478MqX(this, 4), this, "SelfConsumptionActionSheetFragment");
                                note2 = this.A03;
                                if (note2 == null) {
                                    if (!note2.A0X) {
                                        NHX.A00(this, AbstractC1600L6t.A10(note2), LifecycleOwnerKt.getLifecycleScope(this), 10);
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("note");
                            }
                        }
                    }
                }
            }
        } else {
            this.A0C = z2;
            this.A02 = new Nhb(requireContext(), this.A0M, false, true);
            fbUserSession = this.A00;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
            } else {
                this.A05 = (4ax) 1DJ.A06(fbUserSession, 131103);
                this.A04 = (4ae) 195.A02(131105);
                fbUserSession2 = this.A00;
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    r5 = (4a3) 1DJ.A06(fbUserSession2, 114723);
                    fbUserSession3 = this.A00;
                    if (fbUserSession3 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        this.A0E = (7aW) 1DJ.A06(fbUserSession3, 100052);
                        contextRequireContext = requireContext();
                        if (uafA00 != null) {
                            r9 = 8eU.A0g;
                        } else {
                            r9 = 8eU.A0G;
                        }
                        user = this.A07;
                        if (user != null) {
                            throw 001.A0Q("User required");
                        }
                        r15 = 1zm.A0V;
                        navigationTriggerA05 = NavigationTrigger.A05(__redex_internal_original_name);
                        z = this.A0F;
                        note = this.A03;
                        if (note == null) {
                            csz.A0x("note");
                        } else {
                            this.A06 = new GDF(contextRequireContext, (6WD) null, r9, uafA00, (ThreadKey) null, navigationTriggerA05, r5.A00(note), user, r15, 0Rv.A01, 0, false, z, false);
                            getParentFragmentManager().A1P(new C5478MqX(this, 4), this, "SelfConsumptionActionSheetFragment");
                            note2 = this.A03;
                            if (note2 == null) {
                                if (!note2.A0X) {
                                    NHX.A00(this, AbstractC1600L6t.A10(note2), LifecycleOwnerKt.getLifecycleScope(this), 10);
                                    return;
                                }
                                return;
                            }
                            csz.A0x("note");
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-221730459);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A0D = lithoViewA0K;
        05s.A08(2075865232, iA02);
        return lithoViewA0K;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        int iA02 = 05s.A02(481032714);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        LithoView lithoView = this.A0D;
        if (lithoView != null) {
            lithoView.A0z();
        }
        this.A0D = null;
        if (this.A0B) {
            4ax r0 = this.A05;
            if (r0 == null) {
                AbstractC1600L6t.A1C();
                throw 0S4.createAndThrow();
            }
            r0.A0E();
        } else {
            this.A0B = true;
        }
        05s.A08(1756889638, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    public void onPause() throws 0S4 {
        boolean z;
        int iA02 = 05s.A02(-637005410);
        super/*androidx.fragment.app.Fragment*/.onPause();
        Note note = this.A03;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        String strValueOf = String.valueOf(note.A09);
        PlayerOrigin playerOrigin = PlayerOrigin.A0O;
        Aju ajuA03 = ((AaG) 195.A02(65942)).A0B(playerOrigin, strValueOf).A03();
        if (ajuA03 != null) {
            z = ajuA03.isPlaying();
        }
        this.A0G = z;
        NotesMusicGrootComponent.Companion.A00(playerOrigin, strValueOf);
        05s.A08(713966134, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onResume() throws 0S4 {
        int iA02 = 05s.A02(-1464309171);
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (this.A0G) {
            this.A0G = false;
            Note note = this.A03;
            if (note == null) {
                csz.A0x("note");
                throw 0S4.createAndThrow();
            }
            String strValueOf = String.valueOf(note.A09);
            Tk1.A07.A07(PlayerOrigin.A0O, Integer.valueOf((int) note.A08), strValueOf);
        }
        05s.A08(2094326993, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A01 = 2C2.A00(view);
        7aW r0 = this.A0E;
        if (r0 == null) {
            csz.A0x("notesTrayReactionManager");
            throw 0S4.createAndThrow();
        }
        r0.A00();
        A03(this);
    }
}
