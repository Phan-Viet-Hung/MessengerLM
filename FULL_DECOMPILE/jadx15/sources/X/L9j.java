package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.models.ParcelableNoteWithUserListWrapper;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.ui.consumption.NoteViewerConsumptionFragment$maybeShowNux$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.consumption.NoteViewerConsumptionFragment$setLifecycleSafeNoteInteraction$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.nux.controller.NotesNuxController;
import com.facebook.resources.ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9j extends 38y implements 5o5, NSM {
    public static final String __redex_internal_original_name = "NoteViewerConsumptionFragment";
    public Context A00;
    public InputMethodManager A01;
    public FrameLayout A02;
    public LinearLayout A03;
    public FbUserSession A04;
    public 5KX A05;
    public LithoView A06;
    public LithoView A07;
    public MontageViewerReactionsOverlayView A08;
    public MigColorScheme A09;
    public Note A0A;
    public 4ax A0B;
    public GDF A0C;
    public C5027Mfe A0D;
    public C5045Mfw A0E;
    public C5089Mgo A0F;
    public NotesNuxController A0G;
    public H8a A0H;
    public Function0 A0I;
    public Function0 A0J;
    public Function0 A0K;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public View.OnLayoutChangeListener A0P;
    public 5U7 A0Q;
    public 4a3 A0R;
    public Float A0S;
    public Integer A0T;
    public List A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public final MM2 A0c;
    public final C5846MwV A0d;
    public final 0V3 A0e;
    public final 0V3 A0f;
    public final 0V3 A0g;
    public final Hn7 A0i;
    public final 19I A0Y = 19h.A00(147638);
    public final Set A0j = 4HW.A18();
    public fum A0L = NPT.A01(17);
    public final 1ON A0h = new 1ON(0Rv.A00);
    public final C5075MgX A0b = new C5075MgX(NIW.A00);
    public final 19I A0a = 19h.A00(99532);
    public final 19I A0Z = 19h.A00(131124);

    public L9j() {
        Integer num = 0Rv.A0C;
        this.A0g = C1617L7k.A02(num, this, 120);
        this.A0f = C1617L7k.A02(num, this, 119);
        L7H l7hA02 = L7H.A02(this, 36);
        MM2 mm2 = new MM2();
        mm2.A01 = l7hA02;
        mm2.A00 = new 26J(1000L);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0c = mm2;
        this.A0d = new C5846MwV(this, 0);
        this.A0e = C1617L7k.A02(num, this, 118);
        C5816Mw0 c5816Mw0 = new C5816Mw0();
        c5816Mw0.A00 = 18k.A10(this);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0i = c5816Mw0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final GDF A01(ThreadKey threadKey, NoteViewerDataModel noteViewerDataModel, L9j l9j, User user) throws 0S4 {
        Context context = l9j.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
        } else {
            8eU r9 = noteViewerDataModel.A02;
            UAF uaf = noteViewerDataModel.A03;
            1zm r15 = noteViewerDataModel.A05;
            NavigationTrigger navigationTrigger = noteViewerDataModel.A04;
            boolean z = l9j.A0V;
            boolean z2 = noteViewerDataModel.A06;
            int i = noteViewerDataModel.A00;
            4a3 r1 = l9j.A0R;
            if (r1 == null) {
                csz.A0x("easterEggManager");
            } else {
                Note note = l9j.A0A;
                if (note != null) {
                    return new GDF(context, noteViewerDataModel.A01, r9, uaf, threadKey, navigationTrigger, r1.A00(note), user, r15, l9j.A0V ? 0Rv.A0C : 0Rv.A01, i, z, z2, true);
                }
                AbstractC1600L6t.A19();
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final C2486Lcu A02(L9j l9j) {
        FbUserSession fbUserSession = l9j.A04;
        if (fbUserSession == null) {
            18k.A1I();
        } else {
            GDF gdf = l9j.A0C;
            if (gdf != null) {
                Context context = gdf.A01;
                NavigationTrigger navigationTrigger = gdf.A06;
                User user = gdf.A08;
                boolean z = gdf.A0C;
                ThreadKey threadKey = gdf.A05;
                2qm r9 = gdf.A00();
                boolean z2 = gdf.A0B;
                int i = gdf.A00;
                return new C2486Lcu(context, gdf.A02, gdf.A03, gdf.A04, fbUserSession, threadKey, navigationTrigger, r9, user, gdf.A0A, i, z, z2);
            }
            csz.A0x("consumptionViewDataModel");
        }
        throw 0S4.createAndThrow();
    }

    public static final L9j A03(ThreadKey threadKey, Note note, NoteViewerDataModel noteViewerDataModel, User user, List list, boolean z) {
        ParcelableNoteWithUserListWrapper parcelableNoteWithUserListWrapper;
        csz.A0n(note);
        csz.A0o(user);
        csz.A0f(threadKey);
        L9j l9j = new L9j();
        Bundle bundleA06 = 001.A06();
        bundleA06.putBoolean("opaque_reply_composer", z);
        0Da.A02(bundleA06, note, "note");
        AbstractC1603L6w.A11(bundleA06, user, threadKey, noteViewerDataModel, "user");
        if (list != null) {
            parcelableNoteWithUserListWrapper = new ParcelableNoteWithUserListWrapper();
            parcelableNoteWithUserListWrapper.A00 = list;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            parcelableNoteWithUserListWrapper = null;
        }
        0Da.A02(bundleA06, parcelableNoteWithUserListWrapper, "notesWithUserInfoList");
        l9j.setArguments(bundleA06);
        return l9j;
    }

    public static final void A04(EnumC4144MDn enumC4144MDn, L9j l9j) {
        1G9.A06(new NoteViewerConsumptionFragment$setLifecycleSafeNoteInteraction$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NIB(enumC4144MDn, l9j, (5Bx) null, 57), 1EX.A08());
    }

    public static final void A05(L9j l9j) {
        H8a h8a = l9j.A0H;
        if (h8a == null) {
            csz.A0x("replyComposerController");
        } else {
            h8a.A01();
            View view = ((Fragment) l9j).mView;
            if (view == null) {
                return;
            }
            InputMethodManager inputMethodManager = l9j.A01;
            if (inputMethodManager != null) {
                Fv7.A19(view, inputMethodManager);
                return;
            }
            AbstractC1600L6t.A1G();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A06(L9j l9j) throws 0S4 {
        Function0 function0;
        l9j.A0N = false;
        C5045Mfw c5045Mfw = l9j.A0E;
        if (c5045Mfw != null && (function0 = c5045Mfw.A0A) != null) {
            function0.invoke();
        }
        C5089Mgo c5089Mgo = l9j.A0F;
        if (c5089Mgo == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        c5089Mgo.A02(((Fragment) l9j).mView, 16);
        LinearLayout linearLayout = l9j.A03;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        FrameLayout frameLayout = l9j.A02;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A07(L9j l9j) throws 0S4 {
        String str;
        Note note = l9j.A0A;
        if (note == null) {
            csz.A0x("note");
        } else {
            NotePresentation notePresentation = note.A0C;
            if (notePresentation == null || (str = notePresentation.A05) == null || str.length() == 0) {
                return;
            }
            190.A03(98853);
            if (l9j.A04 == null) {
                csz.A0x("fbUserSession");
            } else {
                if (!String.valueOf(18k.A0J(1B2.A06(), 72623679318132452L)).equals(str)) {
                    return;
                }
                190.A03(98853);
                if (l9j.A04 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    if (!18k.A1Y(1B2.A06(), 72342204341496210L)) {
                        return;
                    }
                    Context context = l9j.A00;
                    if (context == null) {
                        AbstractC1600L6t.A1A();
                    } else {
                        View view = new View(context);
                        LithoView lithoView = l9j.A06;
                        int width = lithoView != null ? lithoView.getWidth() / 2 : 0;
                        LithoView lithoView2 = l9j.A06;
                        int height = lithoView2 != null ? lithoView2.getHeight() / 2 : 0;
                        view.layout(width - 50, height - 50, width + 50, height + 50);
                        if (l9j.A0F == null) {
                            csz.A0x("consumptionViewController");
                        } else {
                            GDF gdf = l9j.A0C;
                            if (gdf == null) {
                                AbstractC1600L6t.A1H();
                            } else {
                                MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = l9j.A08;
                                Note note2 = l9j.A0A;
                                if (note2 != null) {
                                    C5089Mgo.A00(view, montageViewerReactionsOverlayView, gdf, "🎂", 7MZ.A00(note2));
                                    return;
                                }
                                csz.A0x("note");
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A08(L9j l9j) {
        190.A03(131446);
        MsgrNoteEntryPoint msgrNoteEntryPoint = MsgrNoteEntryPoint.A03;
        8eU r3 = 8eU.A0W;
        Note note = l9j.A0A;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        C4928Mdy.A00(l9j, null, r3, msgrNoteEntryPoint, note, L75.A04(159), L75.A04(160));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f A[PHI: r10
      0x008f: PHI (r10v2 boolean) = (r10v0 boolean), (r10v3 boolean) binds: [B:32:0x008d, B:30:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[PHI: r6 r7 r8
      0x00d2: PHI (r6v3 X.L8W) = (r6v0 X.L8W), (r6v4 X.L8W) binds: [B:68:0x0108, B:48:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r7v4 X.L8W) = (r7v1 X.L8W), (r7v5 X.L8W) binds: [B:68:0x0108, B:48:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r8v5 X.L7k) = (r8v2 X.L7k), (r8v6 X.L7k) binds: [B:68:0x0108, B:48:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0103 A[PHI: r8
      0x0103: PHI (r8v1 X.L7k) = (r8v0 X.L7k), (r8v7 X.L7k) binds: [B:62:0x0100, B:44:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0107 A[PHI: r7 r8
      0x0107: PHI (r7v1 X.L8W) = (r7v0 X.L8W), (r7v5 X.L8W) binds: [B:65:0x0104, B:47:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r8v2 X.L7k) = (r8v1 X.L7k), (r8v6 X.L7k) binds: [B:65:0x0104, B:47:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x010b A[PHI: r6 r7 r8
      0x010b: PHI (r6v1 X.L8W) = (r6v0 X.L8W), (r6v3 X.L8W) binds: [B:68:0x0108, B:50:0x00d4] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r7v2 X.L8W) = (r7v1 X.L8W), (r7v4 X.L8W) binds: [B:68:0x0108, B:50:0x00d4] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r8v3 X.L7k) = (r8v2 X.L7k), (r8v5 X.L7k) binds: [B:68:0x0108, B:50:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x010d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:75:0x011c  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x010b, please report this as an issue */
    public static final void A09(L9j l9j) {
        boolean z;
        int size;
        C1617L7k c1617L7kA04;
        L8W l8wA03;
        L8W l8wA04;
        FragmentActivity activity;
        LifecycleCoroutineScope lifecycleScope;
        C2518LdT c2518LdTA00;
        Note note;
        FbUserSession fbUserSession;
        WeakReference weakReferenceA10 = 18k.A10(l9j);
        LithoView lithoView = l9j.A06;
        if (lithoView != null) {
            FbUserSession fbUserSession2 = l9j.A04;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
            } else {
                MigColorScheme migColorScheme = l9j.A09;
                if (migColorScheme == null) {
                    Fv3.A1B();
                } else {
                    Note note2 = l9j.A0A;
                    if (note2 == null) {
                        csz.A0x("note");
                    } else {
                        GDF gdf = l9j.A0C;
                        if (gdf == null) {
                            AbstractC1600L6t.A1H();
                        } else {
                            InterfaceC6737NTf interfaceC6737NTf = (InterfaceC6737NTf) l9j.A0e.getValue();
                            FragmentActivity activity2 = l9j.getActivity();
                            4ax r13 = l9j.A0B;
                            if (r13 == null) {
                                AbstractC1600L6t.A1C();
                            } else {
                                23E r12 = (23E) 190.A03(98853);
                                C5027Mfe c5027Mfe = l9j.A0D;
                                if (c5027Mfe == null) {
                                    csz.A0x("notesMusicPlayerController");
                                } else {
                                    boolean z2 = c5027Mfe.A01;
                                    boolean z3 = c5027Mfe.A00;
                                    boolean z4 = l9j.A0W;
                                    Float f = l9j.A0S;
                                    Integer numValueOf = f != null ? Integer.valueOf((int) f.floatValue()) : null;
                                    Hn7 hn7 = l9j.A0i;
                                    C5045Mfw c5045Mfw = l9j.A0E;
                                    if (c5045Mfw != null) {
                                        z = true;
                                        if (!c5045Mfw.A0D) {
                                            z = false;
                                            size = c5045Mfw != null ? c5045Mfw.A06.size() : 0;
                                        }
                                    } else {
                                        z = false;
                                        if (c5045Mfw != null) {
                                        }
                                    }
                                    190.A03(98853);
                                    if (l9j.A04 != null) {
                                        long jA0J = 18k.A0J(1B2.A09(), 36597785701322570L);
                                        C5045Mfw c5045Mfw2 = l9j.A0E;
                                        if (c5045Mfw2 == null || !c5045Mfw2.A0D) {
                                            c1617L7kA04 = null;
                                            if (c5045Mfw2 == null) {
                                                l8wA03 = null;
                                                if (c5045Mfw2 == null) {
                                                    l8wA04 = !c5045Mfw2.A0D ? L8W.A03(l9j, 134) : null;
                                                    L8W l8wA05 = c5045Mfw2.A0D ? L8W.A03(l9j, 135) : null;
                                                    activity = l9j.getActivity();
                                                    if (activity != null) {
                                                        lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                                    } else {
                                                        lifecycleScope = null;
                                                    }
                                                    C1617L7k c1617L7kA05 = C1617L7k.A04(weakReferenceA10, 131);
                                                    if (A0A(l9j)) {
                                                        note = l9j.A0A;
                                                        if (note == null) {
                                                            csz.A0x("note");
                                                        } else {
                                                            fbUserSession = l9j.A04;
                                                            if (fbUserSession == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                            }
                                                        }
                                                    } else {
                                                        c2518LdTA00 = null;
                                                    }
                                                    L8W l8wA06 = L8W.A03(weakReferenceA10, 136);
                                                    NIY niyA13 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                                    csz.A0h(interfaceC6737NTf);
                                                    csz.A0k(r12);
                                                    C3492Ltw c3492Ltw = new C3492Ltw();
                                                    c3492Ltw.A04 = fbUserSession2;
                                                    c3492Ltw.A05 = migColorScheme;
                                                    c3492Ltw.A06 = note2;
                                                    c3492Ltw.A09 = gdf;
                                                    c3492Ltw.A0A = interfaceC6737NTf;
                                                    c3492Ltw.A02 = activity2;
                                                    c3492Ltw.A08 = r13;
                                                    c3492Ltw.A07 = r12;
                                                    c3492Ltw.A0N = z2;
                                                    c3492Ltw.A0M = z3;
                                                    c3492Ltw.A0O = z4;
                                                    c3492Ltw.A0D = numValueOf;
                                                    c3492Ltw.A0B = hn7;
                                                    c3492Ltw.A0L = z;
                                                    c3492Ltw.A00 = size;
                                                    c3492Ltw.A01 = jA0J;
                                                    c3492Ltw.A0F = c1617L7kA04;
                                                    c3492Ltw.A0I = l8wA03;
                                                    c3492Ltw.A0J = l8wA04;
                                                    c3492Ltw.A0H = l8wA05;
                                                    c3492Ltw.A03 = lifecycleScope;
                                                    c3492Ltw.A0E = c1617L7kA05;
                                                    c3492Ltw.A0C = c2518LdTA00;
                                                    c3492Ltw.A0K = l8wA06;
                                                    c3492Ltw.A0G = niyA13;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    lithoView.A12(c3492Ltw);
                                                    return;
                                                }
                                                activity = l9j.getActivity();
                                                if (activity != null) {
                                                    lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                                } else {
                                                    lifecycleScope = null;
                                                }
                                                C1617L7k c1617L7kA06 = C1617L7k.A04(weakReferenceA10, 131);
                                                if (A0A(l9j)) {
                                                    note = l9j.A0A;
                                                    if (note == null) {
                                                        csz.A0x("note");
                                                    } else {
                                                        fbUserSession = l9j.A04;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                        }
                                                    }
                                                } else {
                                                    c2518LdTA00 = null;
                                                }
                                                L8W l8wA07 = L8W.A03(weakReferenceA10, 136);
                                                NIY niyA14 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                                csz.A0h(interfaceC6737NTf);
                                                csz.A0k(r12);
                                                C3492Ltw c3492Ltw2 = new C3492Ltw();
                                                c3492Ltw2.A04 = fbUserSession2;
                                                c3492Ltw2.A05 = migColorScheme;
                                                c3492Ltw2.A06 = note2;
                                                c3492Ltw2.A09 = gdf;
                                                c3492Ltw2.A0A = interfaceC6737NTf;
                                                c3492Ltw2.A02 = activity2;
                                                c3492Ltw2.A08 = r13;
                                                c3492Ltw2.A07 = r12;
                                                c3492Ltw2.A0N = z2;
                                                c3492Ltw2.A0M = z3;
                                                c3492Ltw2.A0O = z4;
                                                c3492Ltw2.A0D = numValueOf;
                                                c3492Ltw2.A0B = hn7;
                                                c3492Ltw2.A0L = z;
                                                c3492Ltw2.A00 = size;
                                                c3492Ltw2.A01 = jA0J;
                                                c3492Ltw2.A0F = c1617L7kA04;
                                                c3492Ltw2.A0I = l8wA03;
                                                c3492Ltw2.A0J = l8wA04;
                                                c3492Ltw2.A0H = l8wA05;
                                                c3492Ltw2.A03 = lifecycleScope;
                                                c3492Ltw2.A0E = c1617L7kA06;
                                                c3492Ltw2.A0C = c2518LdTA00;
                                                c3492Ltw2.A0K = l8wA07;
                                                c3492Ltw2.A0G = niyA14;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView.A12(c3492Ltw2);
                                                return;
                                            }
                                            l8wA04 = null;
                                            if (c5045Mfw2 != null) {
                                                if (c5045Mfw2.A0D) {
                                                }
                                            }
                                            activity = l9j.getActivity();
                                            if (activity != null) {
                                                lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                            } else {
                                                lifecycleScope = null;
                                            }
                                            C1617L7k c1617L7kA07 = C1617L7k.A04(weakReferenceA10, 131);
                                            if (A0A(l9j)) {
                                                note = l9j.A0A;
                                                if (note == null) {
                                                    csz.A0x("note");
                                                } else {
                                                    fbUserSession = l9j.A04;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                    }
                                                }
                                            } else {
                                                c2518LdTA00 = null;
                                            }
                                            L8W l8wA08 = L8W.A03(weakReferenceA10, 136);
                                            NIY niyA15 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                            csz.A0h(interfaceC6737NTf);
                                            csz.A0k(r12);
                                            C3492Ltw c3492Ltw3 = new C3492Ltw();
                                            c3492Ltw3.A04 = fbUserSession2;
                                            c3492Ltw3.A05 = migColorScheme;
                                            c3492Ltw3.A06 = note2;
                                            c3492Ltw3.A09 = gdf;
                                            c3492Ltw3.A0A = interfaceC6737NTf;
                                            c3492Ltw3.A02 = activity2;
                                            c3492Ltw3.A08 = r13;
                                            c3492Ltw3.A07 = r12;
                                            c3492Ltw3.A0N = z2;
                                            c3492Ltw3.A0M = z3;
                                            c3492Ltw3.A0O = z4;
                                            c3492Ltw3.A0D = numValueOf;
                                            c3492Ltw3.A0B = hn7;
                                            c3492Ltw3.A0L = z;
                                            c3492Ltw3.A00 = size;
                                            c3492Ltw3.A01 = jA0J;
                                            c3492Ltw3.A0F = c1617L7kA04;
                                            c3492Ltw3.A0I = l8wA03;
                                            c3492Ltw3.A0J = l8wA04;
                                            c3492Ltw3.A0H = l8wA05;
                                            c3492Ltw3.A03 = lifecycleScope;
                                            c3492Ltw3.A0E = c1617L7kA07;
                                            c3492Ltw3.A0C = c2518LdTA00;
                                            c3492Ltw3.A0K = l8wA08;
                                            c3492Ltw3.A0G = niyA15;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView.A12(c3492Ltw3);
                                            return;
                                        }
                                        c1617L7kA04 = C1617L7k.A04(l9j, 130);
                                        if (!c5045Mfw2.A0D) {
                                            l8wA03 = null;
                                            if (c5045Mfw2 == null) {
                                                l8wA04 = null;
                                                if (c5045Mfw2 != null) {
                                                    if (c5045Mfw2.A0D) {
                                                    }
                                                }
                                                activity = l9j.getActivity();
                                                if (activity != null) {
                                                    lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                                } else {
                                                    lifecycleScope = null;
                                                }
                                                C1617L7k c1617L7kA08 = C1617L7k.A04(weakReferenceA10, 131);
                                                if (A0A(l9j)) {
                                                    note = l9j.A0A;
                                                    if (note == null) {
                                                        csz.A0x("note");
                                                    } else {
                                                        fbUserSession = l9j.A04;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                        }
                                                    }
                                                } else {
                                                    c2518LdTA00 = null;
                                                }
                                                L8W l8wA09 = L8W.A03(weakReferenceA10, 136);
                                                NIY niyA16 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                                csz.A0h(interfaceC6737NTf);
                                                csz.A0k(r12);
                                                C3492Ltw c3492Ltw4 = new C3492Ltw();
                                                c3492Ltw4.A04 = fbUserSession2;
                                                c3492Ltw4.A05 = migColorScheme;
                                                c3492Ltw4.A06 = note2;
                                                c3492Ltw4.A09 = gdf;
                                                c3492Ltw4.A0A = interfaceC6737NTf;
                                                c3492Ltw4.A02 = activity2;
                                                c3492Ltw4.A08 = r13;
                                                c3492Ltw4.A07 = r12;
                                                c3492Ltw4.A0N = z2;
                                                c3492Ltw4.A0M = z3;
                                                c3492Ltw4.A0O = z4;
                                                c3492Ltw4.A0D = numValueOf;
                                                c3492Ltw4.A0B = hn7;
                                                c3492Ltw4.A0L = z;
                                                c3492Ltw4.A00 = size;
                                                c3492Ltw4.A01 = jA0J;
                                                c3492Ltw4.A0F = c1617L7kA04;
                                                c3492Ltw4.A0I = l8wA03;
                                                c3492Ltw4.A0J = l8wA04;
                                                c3492Ltw4.A0H = l8wA05;
                                                c3492Ltw4.A03 = lifecycleScope;
                                                c3492Ltw4.A0E = c1617L7kA08;
                                                c3492Ltw4.A0C = c2518LdTA00;
                                                c3492Ltw4.A0K = l8wA09;
                                                c3492Ltw4.A0G = niyA16;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView.A12(c3492Ltw4);
                                                return;
                                            }
                                            activity = l9j.getActivity();
                                            if (activity != null) {
                                                lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                            } else {
                                                lifecycleScope = null;
                                            }
                                            C1617L7k c1617L7kA09 = C1617L7k.A04(weakReferenceA10, 131);
                                            if (A0A(l9j)) {
                                                note = l9j.A0A;
                                                if (note == null) {
                                                    csz.A0x("note");
                                                } else {
                                                    fbUserSession = l9j.A04;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                    }
                                                }
                                            } else {
                                                c2518LdTA00 = null;
                                            }
                                            L8W l8wA010 = L8W.A03(weakReferenceA10, 136);
                                            NIY niyA17 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                            csz.A0h(interfaceC6737NTf);
                                            csz.A0k(r12);
                                            C3492Ltw c3492Ltw5 = new C3492Ltw();
                                            c3492Ltw5.A04 = fbUserSession2;
                                            c3492Ltw5.A05 = migColorScheme;
                                            c3492Ltw5.A06 = note2;
                                            c3492Ltw5.A09 = gdf;
                                            c3492Ltw5.A0A = interfaceC6737NTf;
                                            c3492Ltw5.A02 = activity2;
                                            c3492Ltw5.A08 = r13;
                                            c3492Ltw5.A07 = r12;
                                            c3492Ltw5.A0N = z2;
                                            c3492Ltw5.A0M = z3;
                                            c3492Ltw5.A0O = z4;
                                            c3492Ltw5.A0D = numValueOf;
                                            c3492Ltw5.A0B = hn7;
                                            c3492Ltw5.A0L = z;
                                            c3492Ltw5.A00 = size;
                                            c3492Ltw5.A01 = jA0J;
                                            c3492Ltw5.A0F = c1617L7kA04;
                                            c3492Ltw5.A0I = l8wA03;
                                            c3492Ltw5.A0J = l8wA04;
                                            c3492Ltw5.A0H = l8wA05;
                                            c3492Ltw5.A03 = lifecycleScope;
                                            c3492Ltw5.A0E = c1617L7kA09;
                                            c3492Ltw5.A0C = c2518LdTA00;
                                            c3492Ltw5.A0K = l8wA010;
                                            c3492Ltw5.A0G = niyA17;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView.A12(c3492Ltw5);
                                            return;
                                        }
                                        l8wA03 = L8W.A03(l9j, 133);
                                        if (!c5045Mfw2.A0D) {
                                            l8wA04 = null;
                                            if (c5045Mfw2 != null) {
                                            }
                                            activity = l9j.getActivity();
                                            if (activity != null) {
                                                lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                            } else {
                                                lifecycleScope = null;
                                            }
                                            C1617L7k c1617L7kA010 = C1617L7k.A04(weakReferenceA10, 131);
                                            if (A0A(l9j)) {
                                                note = l9j.A0A;
                                                if (note == null) {
                                                    csz.A0x("note");
                                                } else {
                                                    fbUserSession = l9j.A04;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                    }
                                                }
                                            } else {
                                                c2518LdTA00 = null;
                                            }
                                            L8W l8wA011 = L8W.A03(weakReferenceA10, 136);
                                            NIY niyA18 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                            csz.A0h(interfaceC6737NTf);
                                            csz.A0k(r12);
                                            C3492Ltw c3492Ltw6 = new C3492Ltw();
                                            c3492Ltw6.A04 = fbUserSession2;
                                            c3492Ltw6.A05 = migColorScheme;
                                            c3492Ltw6.A06 = note2;
                                            c3492Ltw6.A09 = gdf;
                                            c3492Ltw6.A0A = interfaceC6737NTf;
                                            c3492Ltw6.A02 = activity2;
                                            c3492Ltw6.A08 = r13;
                                            c3492Ltw6.A07 = r12;
                                            c3492Ltw6.A0N = z2;
                                            c3492Ltw6.A0M = z3;
                                            c3492Ltw6.A0O = z4;
                                            c3492Ltw6.A0D = numValueOf;
                                            c3492Ltw6.A0B = hn7;
                                            c3492Ltw6.A0L = z;
                                            c3492Ltw6.A00 = size;
                                            c3492Ltw6.A01 = jA0J;
                                            c3492Ltw6.A0F = c1617L7kA04;
                                            c3492Ltw6.A0I = l8wA03;
                                            c3492Ltw6.A0J = l8wA04;
                                            c3492Ltw6.A0H = l8wA05;
                                            c3492Ltw6.A03 = lifecycleScope;
                                            c3492Ltw6.A0E = c1617L7kA010;
                                            c3492Ltw6.A0C = c2518LdTA00;
                                            c3492Ltw6.A0K = l8wA011;
                                            c3492Ltw6.A0G = niyA18;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView.A12(c3492Ltw6);
                                            return;
                                        }
                                        if (c5045Mfw2.A0D) {
                                        }
                                        activity = l9j.getActivity();
                                        if (activity != null) {
                                            lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity);
                                        } else {
                                            lifecycleScope = null;
                                        }
                                        C1617L7k c1617L7kA011 = C1617L7k.A04(weakReferenceA10, 131);
                                        if (A0A(l9j)) {
                                            note = l9j.A0A;
                                            if (note == null) {
                                                csz.A0x("note");
                                            } else {
                                                fbUserSession = l9j.A04;
                                                if (fbUserSession == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                                }
                                            }
                                        } else {
                                            c2518LdTA00 = null;
                                        }
                                        L8W l8wA012 = L8W.A03(weakReferenceA10, 136);
                                        NIY niyA19 = AbstractC1600L6t.A13(l9j.A0j, 19);
                                        csz.A0h(interfaceC6737NTf);
                                        csz.A0k(r12);
                                        C3492Ltw c3492Ltw7 = new C3492Ltw();
                                        c3492Ltw7.A04 = fbUserSession2;
                                        c3492Ltw7.A05 = migColorScheme;
                                        c3492Ltw7.A06 = note2;
                                        c3492Ltw7.A09 = gdf;
                                        c3492Ltw7.A0A = interfaceC6737NTf;
                                        c3492Ltw7.A02 = activity2;
                                        c3492Ltw7.A08 = r13;
                                        c3492Ltw7.A07 = r12;
                                        c3492Ltw7.A0N = z2;
                                        c3492Ltw7.A0M = z3;
                                        c3492Ltw7.A0O = z4;
                                        c3492Ltw7.A0D = numValueOf;
                                        c3492Ltw7.A0B = hn7;
                                        c3492Ltw7.A0L = z;
                                        c3492Ltw7.A00 = size;
                                        c3492Ltw7.A01 = jA0J;
                                        c3492Ltw7.A0F = c1617L7kA04;
                                        c3492Ltw7.A0I = l8wA03;
                                        c3492Ltw7.A0J = l8wA04;
                                        c3492Ltw7.A0H = l8wA05;
                                        c3492Ltw7.A03 = lifecycleScope;
                                        c3492Ltw7.A0E = c1617L7kA011;
                                        c3492Ltw7.A0C = c2518LdTA00;
                                        c3492Ltw7.A0K = l8wA012;
                                        c3492Ltw7.A0G = niyA19;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView.A12(c3492Ltw7);
                                        return;
                                    }
                                    csz.A0x("fbUserSession");
                                }
                            }
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final boolean A0A(L9j l9j) throws 0S4 {
        Note note = l9j.A0A;
        if (note != null) {
            return note.A0Z || note.A0W;
        }
        csz.A0x("note");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1a(boolean z, boolean z2) throws 0S4 {
        1ON r1;
        Integer num;
        super.A1a(z, z2);
        C5089Mgo c5089Mgo = this.A0F;
        if (c5089Mgo == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        if (z) {
            r1 = c5089Mgo.A03;
            num = 0Rv.A00;
        } else {
            if (!z2) {
                return;
            }
            r1 = c5089Mgo.A03;
            num = 0Rv.A01;
        }
        r1.EJN(num);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:113:0x0217  */
    /* JADX WARN: Code duplicated, block: B:115:0x021e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0255  */
    /* JADX WARN: Code duplicated, block: B:128:0x0262 A[PHI: r4
      0x0262: PHI (r4v2 boolean) = (r4v1 boolean), (r4v4 boolean), (r4v1 boolean) binds: [B:93:0x01cc, B:127:0x0255, B:125:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0268  */
    /* JADX WARN: Code duplicated, block: B:131:0x026d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0273  */
    /* JADX WARN: Code duplicated, block: B:135:0x027d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0282  */
    /* JADX WARN: Code duplicated, block: B:138:0x0291  */
    /* JADX WARN: Code duplicated, block: B:140:0x0295  */
    /* JADX WARN: Code duplicated, block: B:141:0x029a  */
    /* JADX WARN: Code duplicated, block: B:143:0x029e  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162  */
    public void A1e(Bundle bundle) throws 0S4 {
        Parcelable.Creator creator;
        User user;
        ThreadKey threadKey;
        NoteViewerDataModel noteViewerDataModel;
        List list;
        boolean z;
        Note note;
        FbUserSession fbUserSession;
        FbUserSession fbUserSession2;
        Context context;
        5yS r2;
        long j;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        Parcelable.Creator creator4;
        Parcelable.Creator creator5;
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            ((36K) 19I.A0F(this.A0Y)).A00(getContext(), bundle2);
        }
        ((36K) 19I.A0F(this.A0Y)).A00(getContext(), bundle);
        this.A04 = Fv8.A0E(this);
        this.A00 = requireContext();
        AbstractC1602L6v.A0n(((C4620MWu) 190.A03(131443)).A00).markerStart(91365879);
        FbUserSession fbUserSession3 = this.A04;
        if (fbUserSession3 == null) {
            csz.A0x("fbUserSession");
        } else {
            this.A0B = (4ax) 1DJ.A06(fbUserSession3, 131103);
            FbUserSession fbUserSession4 = this.A04;
            if (fbUserSession4 == null) {
                csz.A0x("fbUserSession");
            } else {
                this.A0Q = (5U7) 1DJ.A06(fbUserSession4, 98919);
                FbUserSession fbUserSession5 = this.A04;
                if (fbUserSession5 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    this.A0G = (NotesNuxController) 1DJ.A06(fbUserSession5, 131437);
                    FbUserSession fbUserSession6 = this.A04;
                    if (fbUserSession6 != null) {
                        this.A0R = (4a3) 1DJ.A06(fbUserSession6, 114723);
                        this.A09 = 18m.A0H();
                        Bundle bundle3 = ((Fragment) this).mArguments;
                        if (bundle3 != null) {
                            Object objA0z = AbstractC1601L6u.A0z(Note.class);
                            if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                                throw AbstractC1603L6w.A0i(Note.class);
                            }
                            Note noteA0G = Fv9.A0G(bundle3, creator, Note.class, "note");
                            if (noteA0G != null) {
                                this.A0A = noteA0G;
                                Bundle bundle4 = ((Fragment) this).mArguments;
                                boolean zA1X = false;
                                this.A0O = bundle4 != null ? bundle4.getBoolean("opaque_reply_composer") : false;
                                Bundle bundle5 = ((Fragment) this).mArguments;
                                if (bundle5 != null) {
                                    Object objA0z2 = AbstractC1601L6u.A0z(User.class);
                                    if (!(objA0z2 instanceof Parcelable.Creator) || (creator5 = (Parcelable.Creator) objA0z2) == null) {
                                        throw AbstractC1603L6w.A0i(User.class);
                                    }
                                    user = (User) Fv9.A0G(bundle5, creator5, User.class, "user");
                                } else {
                                    user = null;
                                }
                                Bundle bundle6 = ((Fragment) this).mArguments;
                                if (bundle6 != null) {
                                    Object objA0z3 = AbstractC1601L6u.A0z(ThreadKey.class);
                                    if (!(objA0z3 instanceof Parcelable.Creator) || (creator4 = (Parcelable.Creator) objA0z3) == null) {
                                        throw AbstractC1603L6w.A0i(ThreadKey.class);
                                    }
                                    threadKey = (ThreadKey) Fv9.A0G(bundle6, creator4, ThreadKey.class, "thread_key");
                                } else {
                                    threadKey = null;
                                }
                                Bundle bundle7 = ((Fragment) this).mArguments;
                                if (bundle7 != null) {
                                    Object objA0z4 = AbstractC1601L6u.A0z(NoteViewerDataModel.class);
                                    if (!(objA0z4 instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0z4) == null) {
                                        throw AbstractC1603L6w.A0i(NoteViewerDataModel.class);
                                    }
                                    noteViewerDataModel = (NoteViewerDataModel) Fv9.A0G(bundle7, creator3, NoteViewerDataModel.class, "note_viewer_data_model");
                                } else {
                                    noteViewerDataModel = null;
                                }
                                Bundle bundle8 = ((Fragment) this).mArguments;
                                if (bundle8 != null) {
                                    Object objA0z5 = AbstractC1601L6u.A0z(ParcelableNoteWithUserListWrapper.class);
                                    if (!(objA0z5 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z5) == null) {
                                        throw AbstractC1603L6w.A0i(ParcelableNoteWithUserListWrapper.class);
                                    }
                                    ParcelableNoteWithUserListWrapper parcelableNoteWithUserListWrapper = (ParcelableNoteWithUserListWrapper) Fv9.A0G(bundle8, creator2, ParcelableNoteWithUserListWrapper.class, "notesWithUserInfoList");
                                    if (parcelableNoteWithUserListWrapper != null) {
                                        list = parcelableNoteWithUserListWrapper.A00;
                                    } else {
                                        list = null;
                                    }
                                } else {
                                    list = null;
                                }
                                this.A0U = list;
                                if (list != null) {
                                    z = list.isEmpty();
                                }
                                this.A0V = !z;
                                if (user == null) {
                                    throw 001.A0Q("User required");
                                }
                                if (threadKey == null) {
                                    throw 001.A0Q("threadKey required");
                                }
                                if (noteViewerDataModel == null) {
                                    throw 001.A0Q("NoteViewerDataModel required");
                                }
                                GDF gdfA01 = A01(threadKey, noteViewerDataModel, this, user);
                                this.A0C = gdfA01;
                                5U7 r1 = this.A0Q;
                                if (r1 == null) {
                                    csz.A0x("activeNowConversionLogger");
                                } else {
                                    r1.A08(gdfA01.A05);
                                    if (this.A0G == null) {
                                        csz.A0x("notesNuxController");
                                    } else {
                                        NotesNuxController.A00(this);
                                        190.A03(247522);
                                        Note note2 = this.A0A;
                                        if (note2 == null) {
                                            csz.A0x("note");
                                        } else {
                                            this.A0D = new C5027Mfe(note2);
                                            190.A03(115858);
                                            Context context2 = this.A00;
                                            if (context2 == null) {
                                                csz.A0x("context");
                                            } else {
                                                View view = ((Fragment) this).mView;
                                                FragmentActivity activity = getActivity();
                                                this.A0F = new C5089Mgo(context2, view, activity != null ? activity.getWindow() : null, this.A0h);
                                                Note note3 = this.A0A;
                                                if (note3 == null) {
                                                    csz.A0x("note");
                                                } else if (7MZ.A00(note3)) {
                                                    190.A03(98853);
                                                    if (this.A04 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else if (18k.A1Y(1B2.A06(), 72339876479046085L)) {
                                                        Context context3 = this.A00;
                                                        if (context3 == null) {
                                                            csz.A0x("context");
                                                        } else if (7Bs.A0D(context3).heightPixels > 1920) {
                                                            190.A03(98853);
                                                            if (this.A04 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                zA1X = HqD.A1X(1B2.A06(), 72339876472754588L);
                                                                this.A0W = zA1X;
                                                                note = this.A0A;
                                                                if (note == null) {
                                                                    csz.A0x("note");
                                                                } else {
                                                                    if (7MZ.A00(note)) {
                                                                        return;
                                                                    }
                                                                    190.A03(98853);
                                                                    fbUserSession = this.A04;
                                                                    if (fbUserSession == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                            return;
                                                                        }
                                                                        fbUserSession2 = this.A04;
                                                                        if (fbUserSession2 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            context = this.A00;
                                                                            if (context == null) {
                                                                                C5045Mfw c5045Mfw = new C5045Mfw();
                                                                                c5045Mfw.A03 = fbUserSession2;
                                                                                c5045Mfw.A01 = context;
                                                                                c5045Mfw.A04 = 19H.A00(16429);
                                                                                c5045Mfw.A07 = C1617L7k.A03(c5045Mfw, 136);
                                                                                c5045Mfw.A05 = 1EB.A00(context, 65633);
                                                                                c5045Mfw.A06 = QJa.A00;
                                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                this.A0E = c5045Mfw;
                                                                                C6635NPg c6635NPg = new C6635NPg(this, 1);
                                                                                C1617L7k c1617L7kA04 = C1617L7k.A04(this, 121);
                                                                                L8W l8wA03 = L8W.A03(this, 131);
                                                                                C1617L7k c1617L7kA05 = C1617L7k.A04(this, 122);
                                                                                C1617L7k c1617L7kA06 = C1617L7k.A04(this, 123);
                                                                                c5045Mfw.A0C = c6635NPg;
                                                                                c5045Mfw.A08 = c1617L7kA04;
                                                                                c5045Mfw.A0B = l8wA03;
                                                                                c5045Mfw.A09 = c1617L7kA05;
                                                                                c5045Mfw.A0A = c1617L7kA06;
                                                                                return;
                                                                            }
                                                                            csz.A0x("context");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            Note note4 = this.A0A;
                                                            if (note4 == null) {
                                                                csz.A0x("note");
                                                            } else {
                                                                int iOrdinal = note4.A0B.ordinal();
                                                                if (iOrdinal == 4) {
                                                                    190.A03(98853);
                                                                    if (this.A04 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        r2 = 1B2.A06();
                                                                        j = 72339876478915011L;
                                                                        if (18k.A1Y(r2, j)) {
                                                                            this.A0W = zA1X;
                                                                            note = this.A0A;
                                                                            if (note == null) {
                                                                                csz.A0x("note");
                                                                            } else {
                                                                                if (7MZ.A00(note)) {
                                                                                    return;
                                                                                }
                                                                                190.A03(98853);
                                                                                fbUserSession = this.A04;
                                                                                if (fbUserSession == null) {
                                                                                    csz.A0x("fbUserSession");
                                                                                } else {
                                                                                    if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                                        return;
                                                                                    }
                                                                                    fbUserSession2 = this.A04;
                                                                                    if (fbUserSession2 == null) {
                                                                                        csz.A0x("fbUserSession");
                                                                                    } else {
                                                                                        context = this.A00;
                                                                                        if (context == null) {
                                                                                            C5045Mfw c5045Mfw2 = new C5045Mfw();
                                                                                            c5045Mfw2.A03 = fbUserSession2;
                                                                                            c5045Mfw2.A01 = context;
                                                                                            c5045Mfw2.A04 = 19H.A00(16429);
                                                                                            c5045Mfw2.A07 = C1617L7k.A03(c5045Mfw2, 136);
                                                                                            c5045Mfw2.A05 = 1EB.A00(context, 65633);
                                                                                            c5045Mfw2.A06 = QJa.A00;
                                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            this.A0E = c5045Mfw2;
                                                                                            C6635NPg c6635NPg2 = new C6635NPg(this, 1);
                                                                                            C1617L7k c1617L7kA07 = C1617L7k.A04(this, 121);
                                                                                            L8W l8wA04 = L8W.A03(this, 131);
                                                                                            C1617L7k c1617L7kA08 = C1617L7k.A04(this, 122);
                                                                                            C1617L7k c1617L7kA09 = C1617L7k.A04(this, 123);
                                                                                            c5045Mfw2.A0C = c6635NPg2;
                                                                                            c5045Mfw2.A08 = c1617L7kA07;
                                                                                            c5045Mfw2.A0B = l8wA04;
                                                                                            c5045Mfw2.A09 = c1617L7kA08;
                                                                                            c5045Mfw2.A0A = c1617L7kA09;
                                                                                            return;
                                                                                        }
                                                                                        csz.A0x("context");
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            190.A03(98853);
                                                                            if (this.A04 == null) {
                                                                                csz.A0x("fbUserSession");
                                                                            } else {
                                                                                zA1X = HqD.A1X(1B2.A06(), 72339876472754588L);
                                                                                this.A0W = zA1X;
                                                                                note = this.A0A;
                                                                                if (note == null) {
                                                                                    csz.A0x("note");
                                                                                } else {
                                                                                    if (7MZ.A00(note)) {
                                                                                        return;
                                                                                    }
                                                                                    190.A03(98853);
                                                                                    fbUserSession = this.A04;
                                                                                    if (fbUserSession == null) {
                                                                                        csz.A0x("fbUserSession");
                                                                                    } else {
                                                                                        if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                                            return;
                                                                                        }
                                                                                        fbUserSession2 = this.A04;
                                                                                        if (fbUserSession2 == null) {
                                                                                            csz.A0x("fbUserSession");
                                                                                        } else {
                                                                                            context = this.A00;
                                                                                            if (context == null) {
                                                                                                C5045Mfw c5045Mfw3 = new C5045Mfw();
                                                                                                c5045Mfw3.A03 = fbUserSession2;
                                                                                                c5045Mfw3.A01 = context;
                                                                                                c5045Mfw3.A04 = 19H.A00(16429);
                                                                                                c5045Mfw3.A07 = C1617L7k.A03(c5045Mfw3, 136);
                                                                                                c5045Mfw3.A05 = 1EB.A00(context, 65633);
                                                                                                c5045Mfw3.A06 = QJa.A00;
                                                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                this.A0E = c5045Mfw3;
                                                                                                C6635NPg c6635NPg3 = new C6635NPg(this, 1);
                                                                                                C1617L7k c1617L7kA010 = C1617L7k.A04(this, 121);
                                                                                                L8W l8wA05 = L8W.A03(this, 131);
                                                                                                C1617L7k c1617L7kA011 = C1617L7k.A04(this, 122);
                                                                                                C1617L7k c1617L7kA012 = C1617L7k.A04(this, 123);
                                                                                                c5045Mfw3.A0C = c6635NPg3;
                                                                                                c5045Mfw3.A08 = c1617L7kA010;
                                                                                                c5045Mfw3.A0B = l8wA05;
                                                                                                c5045Mfw3.A09 = c1617L7kA011;
                                                                                                c5045Mfw3.A0A = c1617L7kA012;
                                                                                                return;
                                                                                            }
                                                                                            csz.A0x("context");
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (iOrdinal == 2 || iOrdinal == 1) {
                                                                    190.A03(98853);
                                                                    if (this.A04 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        r2 = 1B2.A06();
                                                                        j = 72339876478980548L;
                                                                        if (18k.A1Y(r2, j)) {
                                                                            190.A03(98853);
                                                                            if (this.A04 == null) {
                                                                                csz.A0x("fbUserSession");
                                                                            } else {
                                                                                zA1X = HqD.A1X(1B2.A06(), 72339876472754588L);
                                                                                this.A0W = zA1X;
                                                                                note = this.A0A;
                                                                                if (note == null) {
                                                                                    csz.A0x("note");
                                                                                } else {
                                                                                    if (7MZ.A00(note)) {
                                                                                        return;
                                                                                    }
                                                                                    190.A03(98853);
                                                                                    fbUserSession = this.A04;
                                                                                    if (fbUserSession == null) {
                                                                                        csz.A0x("fbUserSession");
                                                                                    } else {
                                                                                        if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                                            return;
                                                                                        }
                                                                                        fbUserSession2 = this.A04;
                                                                                        if (fbUserSession2 == null) {
                                                                                            csz.A0x("fbUserSession");
                                                                                        } else {
                                                                                            context = this.A00;
                                                                                            if (context == null) {
                                                                                                C5045Mfw c5045Mfw4 = new C5045Mfw();
                                                                                                c5045Mfw4.A03 = fbUserSession2;
                                                                                                c5045Mfw4.A01 = context;
                                                                                                c5045Mfw4.A04 = 19H.A00(16429);
                                                                                                c5045Mfw4.A07 = C1617L7k.A03(c5045Mfw4, 136);
                                                                                                c5045Mfw4.A05 = 1EB.A00(context, 65633);
                                                                                                c5045Mfw4.A06 = QJa.A00;
                                                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                this.A0E = c5045Mfw4;
                                                                                                C6635NPg c6635NPg4 = new C6635NPg(this, 1);
                                                                                                C1617L7k c1617L7kA013 = C1617L7k.A04(this, 121);
                                                                                                L8W l8wA06 = L8W.A03(this, 131);
                                                                                                C1617L7k c1617L7kA014 = C1617L7k.A04(this, 122);
                                                                                                C1617L7k c1617L7kA015 = C1617L7k.A04(this, 123);
                                                                                                c5045Mfw4.A0C = c6635NPg4;
                                                                                                c5045Mfw4.A08 = c1617L7kA013;
                                                                                                c5045Mfw4.A0B = l8wA06;
                                                                                                c5045Mfw4.A09 = c1617L7kA014;
                                                                                                c5045Mfw4.A0A = c1617L7kA015;
                                                                                                return;
                                                                                            }
                                                                                            csz.A0x("context");
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.A0W = zA1X;
                                                                            note = this.A0A;
                                                                            if (note == null) {
                                                                                csz.A0x("note");
                                                                            } else {
                                                                                if (7MZ.A00(note)) {
                                                                                    return;
                                                                                }
                                                                                190.A03(98853);
                                                                                fbUserSession = this.A04;
                                                                                if (fbUserSession == null) {
                                                                                    csz.A0x("fbUserSession");
                                                                                } else {
                                                                                    if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                                        return;
                                                                                    }
                                                                                    fbUserSession2 = this.A04;
                                                                                    if (fbUserSession2 == null) {
                                                                                        csz.A0x("fbUserSession");
                                                                                    } else {
                                                                                        context = this.A00;
                                                                                        if (context == null) {
                                                                                            C5045Mfw c5045Mfw5 = new C5045Mfw();
                                                                                            c5045Mfw5.A03 = fbUserSession2;
                                                                                            c5045Mfw5.A01 = context;
                                                                                            c5045Mfw5.A04 = 19H.A00(16429);
                                                                                            c5045Mfw5.A07 = C1617L7k.A03(c5045Mfw5, 136);
                                                                                            c5045Mfw5.A05 = 1EB.A00(context, 65633);
                                                                                            c5045Mfw5.A06 = QJa.A00;
                                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            this.A0E = c5045Mfw5;
                                                                                            C6635NPg c6635NPg5 = new C6635NPg(this, 1);
                                                                                            C1617L7k c1617L7kA016 = C1617L7k.A04(this, 121);
                                                                                            L8W l8wA07 = L8W.A03(this, 131);
                                                                                            C1617L7k c1617L7kA017 = C1617L7k.A04(this, 122);
                                                                                            C1617L7k c1617L7kA018 = C1617L7k.A04(this, 123);
                                                                                            c5045Mfw5.A0C = c6635NPg5;
                                                                                            c5045Mfw5.A08 = c1617L7kA016;
                                                                                            c5045Mfw5.A0B = l8wA07;
                                                                                            c5045Mfw5.A09 = c1617L7kA017;
                                                                                            c5045Mfw5.A0A = c1617L7kA018;
                                                                                            return;
                                                                                        }
                                                                                        csz.A0x("context");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    190.A03(98853);
                                                                    if (this.A04 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        zA1X = HqD.A1X(1B2.A06(), 72339876472754588L);
                                                                        this.A0W = zA1X;
                                                                        note = this.A0A;
                                                                        if (note == null) {
                                                                            csz.A0x("note");
                                                                        } else {
                                                                            if (7MZ.A00(note)) {
                                                                                return;
                                                                            }
                                                                            190.A03(98853);
                                                                            fbUserSession = this.A04;
                                                                            if (fbUserSession == null) {
                                                                                csz.A0x("fbUserSession");
                                                                            } else {
                                                                                if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                                    return;
                                                                                }
                                                                                fbUserSession2 = this.A04;
                                                                                if (fbUserSession2 == null) {
                                                                                    csz.A0x("fbUserSession");
                                                                                } else {
                                                                                    context = this.A00;
                                                                                    if (context == null) {
                                                                                        C5045Mfw c5045Mfw6 = new C5045Mfw();
                                                                                        c5045Mfw6.A03 = fbUserSession2;
                                                                                        c5045Mfw6.A01 = context;
                                                                                        c5045Mfw6.A04 = 19H.A00(16429);
                                                                                        c5045Mfw6.A07 = C1617L7k.A03(c5045Mfw6, 136);
                                                                                        c5045Mfw6.A05 = 1EB.A00(context, 65633);
                                                                                        c5045Mfw6.A06 = QJa.A00;
                                                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        this.A0E = c5045Mfw6;
                                                                                        C6635NPg c6635NPg6 = new C6635NPg(this, 1);
                                                                                        C1617L7k c1617L7kA019 = C1617L7k.A04(this, 121);
                                                                                        L8W l8wA08 = L8W.A03(this, 131);
                                                                                        C1617L7k c1617L7kA0110 = C1617L7k.A04(this, 122);
                                                                                        C1617L7k c1617L7kA0111 = C1617L7k.A04(this, 123);
                                                                                        c5045Mfw6.A0C = c6635NPg6;
                                                                                        c5045Mfw6.A08 = c1617L7kA019;
                                                                                        c5045Mfw6.A0B = l8wA08;
                                                                                        c5045Mfw6.A09 = c1617L7kA0110;
                                                                                        c5045Mfw6.A0A = c1617L7kA0111;
                                                                                        return;
                                                                                    }
                                                                                    csz.A0x("context");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        190.A03(98853);
                                                        if (this.A04 == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            zA1X = HqD.A1X(1B2.A06(), 72339876472754588L);
                                                            this.A0W = zA1X;
                                                            note = this.A0A;
                                                            if (note == null) {
                                                                csz.A0x("note");
                                                            } else {
                                                                if (7MZ.A00(note)) {
                                                                    return;
                                                                }
                                                                190.A03(98853);
                                                                fbUserSession = this.A04;
                                                                if (fbUserSession == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                        return;
                                                                    }
                                                                    fbUserSession2 = this.A04;
                                                                    if (fbUserSession2 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        context = this.A00;
                                                                        if (context == null) {
                                                                            C5045Mfw c5045Mfw7 = new C5045Mfw();
                                                                            c5045Mfw7.A03 = fbUserSession2;
                                                                            c5045Mfw7.A01 = context;
                                                                            c5045Mfw7.A04 = 19H.A00(16429);
                                                                            c5045Mfw7.A07 = C1617L7k.A03(c5045Mfw7, 136);
                                                                            c5045Mfw7.A05 = 1EB.A00(context, 65633);
                                                                            c5045Mfw7.A06 = QJa.A00;
                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A0E = c5045Mfw7;
                                                                            C6635NPg c6635NPg7 = new C6635NPg(this, 1);
                                                                            C1617L7k c1617L7kA0112 = C1617L7k.A04(this, 121);
                                                                            L8W l8wA09 = L8W.A03(this, 131);
                                                                            C1617L7k c1617L7kA0113 = C1617L7k.A04(this, 122);
                                                                            C1617L7k c1617L7kA0114 = C1617L7k.A04(this, 123);
                                                                            c5045Mfw7.A0C = c6635NPg7;
                                                                            c5045Mfw7.A08 = c1617L7kA0112;
                                                                            c5045Mfw7.A0B = l8wA09;
                                                                            c5045Mfw7.A09 = c1617L7kA0113;
                                                                            c5045Mfw7.A0A = c1617L7kA0114;
                                                                            return;
                                                                        }
                                                                        csz.A0x("context");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.A0W = zA1X;
                                                    note = this.A0A;
                                                    if (note == null) {
                                                        csz.A0x("note");
                                                    } else {
                                                        if (7MZ.A00(note)) {
                                                            return;
                                                        }
                                                        190.A03(98853);
                                                        fbUserSession = this.A04;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            if (18k.A1Y(18k.A0Z(fbUserSession), 36316310724553093L)) {
                                                                return;
                                                            }
                                                            fbUserSession2 = this.A04;
                                                            if (fbUserSession2 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                context = this.A00;
                                                                if (context == null) {
                                                                    C5045Mfw c5045Mfw8 = new C5045Mfw();
                                                                    c5045Mfw8.A03 = fbUserSession2;
                                                                    c5045Mfw8.A01 = context;
                                                                    c5045Mfw8.A04 = 19H.A00(16429);
                                                                    c5045Mfw8.A07 = C1617L7k.A03(c5045Mfw8, 136);
                                                                    c5045Mfw8.A05 = 1EB.A00(context, 65633);
                                                                    c5045Mfw8.A06 = QJa.A00;
                                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    this.A0E = c5045Mfw8;
                                                                    C6635NPg c6635NPg8 = new C6635NPg(this, 1);
                                                                    C1617L7k c1617L7kA0115 = C1617L7k.A04(this, 121);
                                                                    L8W l8wA010 = L8W.A03(this, 131);
                                                                    C1617L7k c1617L7kA0116 = C1617L7k.A04(this, 122);
                                                                    C1617L7k c1617L7kA0117 = C1617L7k.A04(this, 123);
                                                                    c5045Mfw8.A0C = c6635NPg8;
                                                                    c5045Mfw8.A08 = c1617L7kA0115;
                                                                    c5045Mfw8.A0B = l8wA010;
                                                                    c5045Mfw8.A09 = c1617L7kA0116;
                                                                    c5045Mfw8.A0A = c1617L7kA0117;
                                                                    return;
                                                                }
                                                                csz.A0x("context");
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
                        throw 001.A0Q("Note required");
                    }
                    csz.A0x("fbUserSession");
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public final void A1j() {
        5KX r0 = this.A05;
        if (r0 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        if (r0.E4M()) {
            A05(this);
            5KX r1 = this.A05;
            if (r1 == null) {
                csz.A0x("contentViewManager");
                throw 0S4.createAndThrow();
            }
            r1.FUk(__redex_internal_original_name);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public boolean EPP() throws 0S4 {
        if (!this.A0N) {
            return false;
        }
        A06(this);
        A05(this);
        return true;
    }

    @Override // X.NSM
    public void Esw(EnumC4131MDa enumC4131MDa, EnumC4072MAs enumC4072MAs) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onActivityResult(int i, int i2, Intent intent) throws 0S4 {
        super.onActivityResult(i, i2, intent);
        19I.A0H(this.A0a);
        if (this.A04 == null) {
            18k.A1I();
        } else {
            if (Fzg.A00() == 0Rv.A00) {
                return;
            }
            H8a h8a = this.A0H;
            if (h8a != null) {
                AOF.A03(h8a.A05, ActivityResultEvent.A00(intent, i, i2));
                return;
            }
            csz.A0x("replyComposerController");
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        Window window;
        WindowManager.LayoutParams attributes;
        int iA02 = 05s.A02(-221818799);
        19I.A0H(this.A0a);
        Integer numValueOf = null;
        if (this.A04 == null) {
            csz.A0x("fbUserSession");
        } else {
            boolean zA1O = 18m.A1O(Fzg.A00(), 0Rv.A00);
            C5089Mgo c5089Mgo = this.A0F;
            if (c5089Mgo == null) {
                csz.A0x("consumptionViewController");
            } else {
                LithoView lithoView = new LithoView(c5089Mgo.A02, (AttributeSet) null);
                20b r2 = ComponentTree.A05(lithoView.A0B);
                r2.A07 = c5089Mgo.A03;
                AbstractC1600L6t.A1S(r2, lithoView);
                AbstractC1601L6u.A1J(lithoView, -1, 0);
                this.A06 = lithoView;
                C5089Mgo c5089Mgo2 = this.A0F;
                if (c5089Mgo2 == null) {
                    csz.A0x("consumptionViewController");
                } else {
                    this.A07 = c5089Mgo2.A01();
                    Context context = this.A00;
                    if (context == null) {
                        csz.A0x("context");
                    } else {
                        FrameLayout frameLayout = new FrameLayout(context);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 80;
                        if (zA1O) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) (52.0f * AbstractC1602L6v.A02(frameLayout));
                        }
                        frameLayout.setLayoutParams(layoutParams);
                        this.A02 = frameLayout;
                        Context context2 = this.A00;
                        if (context2 == null) {
                            csz.A0x("context");
                        } else {
                            LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(context2, 1);
                            LithoView lithoView2 = this.A06;
                            if (zA1O) {
                                linearLayoutA0G.addView((View) lithoView2, (ViewGroup.LayoutParams) new LinearLayout.LayoutParams(-1, 0, 1.0f));
                                linearLayoutA0G.addView((View) this.A07, (ViewGroup.LayoutParams) new LinearLayout.LayoutParams(-1, -2));
                            } else {
                                linearLayoutA0G.addView(lithoView2);
                                linearLayoutA0G.addView(this.A07);
                            }
                            this.A03 = linearLayoutA0G;
                            C5089Mgo c5089Mgo3 = this.A0F;
                            if (c5089Mgo3 == null) {
                                csz.A0x("consumptionViewController");
                            } else {
                                MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = new MontageViewerReactionsOverlayView(c5089Mgo3.A00, (AttributeSet) null, 0);
                                18l.A11(montageViewerReactionsOverlayView, -1);
                                this.A08 = montageViewerReactionsOverlayView;
                                FbUserSession fbUserSession = this.A04;
                                if (fbUserSession == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    montageViewerReactionsOverlayView.A01 = fbUserSession;
                                    C5089Mgo c5089Mgo4 = this.A0F;
                                    if (c5089Mgo4 == null) {
                                        csz.A0x("consumptionViewController");
                                    } else {
                                        FbFrameLayout fbFrameLayout = new FbFrameLayout(c5089Mgo4.A00);
                                        18l.A11(fbFrameLayout, -1);
                                        LinearLayout linearLayout = this.A03;
                                        if (zA1O) {
                                            AbstractC1601L6u.A1K(fbFrameLayout, linearLayout, -1);
                                        } else {
                                            fbFrameLayout.addView(linearLayout);
                                        }
                                        fbFrameLayout.addView(this.A08);
                                        fbFrameLayout.addView(this.A02);
                                        if (this.A0T == null) {
                                            FragmentActivity activity = getActivity();
                                            if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                                                numValueOf = Integer.valueOf(attributes.softInputMode);
                                            }
                                            this.A0T = numValueOf;
                                        }
                                        C5089Mgo c5089Mgo5 = this.A0F;
                                        if (c5089Mgo5 == null) {
                                            csz.A0x("consumptionViewController");
                                        } else {
                                            c5089Mgo5.A02(c5089Mgo5.A01, 16);
                                            FragmentActivity activity2 = getActivity();
                                            if (activity2 != null) {
                                                activity2.setRequestedOrientation(1);
                                            }
                                            Context context3 = this.A00;
                                            if (context3 == null) {
                                                csz.A0x("context");
                                            } else {
                                                this.A01 = AbstractC1603L6w.A0B(context3);
                                                ((2Bt) 195.A02(131097)).A01(fbFrameLayout, this, "notes_consumption");
                                                InputMethodManager inputMethodManager = this.A01;
                                                if (inputMethodManager != null) {
                                                    inputMethodManager.showSoftInput(fbFrameLayout, 0);
                                                    05s.A08(1082886411, iA02);
                                                    return fbFrameLayout;
                                                }
                                                AbstractC1600L6t.A1G();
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    public void onDestroy() throws 0S4 {
        4ax r0;
        C4620MWu c4620MWu;
        Integer num;
        FragmentActivity activity;
        int iIntValue;
        FragmentActivity activity2;
        Window window;
        int iA02 = 05s.A02(671385839);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        C5045Mfw c5045Mfw = this.A0E;
        if (c5045Mfw != null) {
            c5045Mfw.A06 = QJa.A00;
            c5045Mfw.A0D = false;
            c5045Mfw.A00 = 0;
            c5045Mfw.A0E = false;
            c5045Mfw.A02 = null;
            c5045Mfw.A0C = null;
            c5045Mfw.A08 = null;
            c5045Mfw.A0B = null;
        }
        this.A0L = NPT.A01(18);
        if (this.A0M) {
            r0 = this.A0B;
            if (r0 == null) {
                AbstractC1600L6t.A1C();
            } else {
                r0.A0E();
                ((P1S) 19I.A0F(this.A0Z)).A00 = false;
                c4620MWu = (C4620MWu) 190.A03(131443);
                if (this.A04 == null) {
                    AbstractC1602L6v.A0n(c4620MWu.A00).markerEnd(91365879, (short) 4);
                    num = this.A0T;
                    if (num != null) {
                        iIntValue = num.intValue();
                        activity2 = getActivity();
                        if (activity2 != null && (window = activity2.getWindow()) != null) {
                            window.setSoftInputMode(iIntValue);
                        }
                    }
                    this.A0T = null;
                    activity = getActivity();
                    if (activity != null) {
                        activity.setRequestedOrientation(-1);
                    }
                    05s.A08(-1512980834, iA02);
                    return;
                }
                18k.A1I();
            }
        } else {
            5U7 r1 = this.A0Q;
            if (r1 == null) {
                csz.A0x("activeNowConversionLogger");
            } else {
                r1.A06();
                r0 = this.A0B;
                if (r0 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    r0.A0E();
                    ((P1S) 19I.A0F(this.A0Z)).A00 = false;
                    c4620MWu = (C4620MWu) 190.A03(131443);
                    if (this.A04 == null) {
                        AbstractC1602L6v.A0n(c4620MWu.A00).markerEnd(91365879, (short) 4);
                        num = this.A0T;
                        if (num != null) {
                            iIntValue = num.intValue();
                            activity2 = getActivity();
                            if (activity2 != null) {
                                window.setSoftInputMode(iIntValue);
                            }
                        }
                        this.A0T = null;
                        activity = getActivity();
                        if (activity != null) {
                            activity.setRequestedOrientation(-1);
                        }
                        05s.A08(-1512980834, iA02);
                        return;
                    }
                    18k.A1I();
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-922377016);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        LithoView lithoView = this.A06;
        if (lithoView != null) {
            lithoView.removeOnLayoutChangeListener(this.A0P);
        }
        LithoView lithoView2 = this.A06;
        if (lithoView2 != null) {
            lithoView2.A0z();
        }
        LithoView lithoView3 = this.A07;
        if (lithoView3 != null) {
            lithoView3.A0z();
        }
        this.A06 = null;
        this.A07 = null;
        this.A08 = null;
        this.A02 = null;
        this.A03 = null;
        this.A0h.EJN(0Rv.A0C);
        05s.A08(1400896143, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onPause() throws 0S4 {
        int iA02 = 05s.A02(-705946318);
        super/*androidx.fragment.app.Fragment*/.onPause();
        Function0 function0 = this.A0J;
        if (function0 != null) {
            function0.invoke();
        }
        Context context = this.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
        } else {
            if (1WZ.A00(context)) {
                A06(this);
                A05(this);
            }
            C5027Mfe c5027Mfe = this.A0D;
            if (c5027Mfe != null) {
                this.A0X = c5027Mfe.A00;
                if (c5027Mfe.A01) {
                    Note note = this.A0A;
                    if (note == null) {
                        AbstractC1600L6t.A19();
                    } else {
                        C5027Mfe.A00(note, c5027Mfe);
                        A09(this);
                    }
                }
                05s.A08(-13489273, iA02);
                return;
            }
            csz.A0x("notesMusicPlayerController");
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    public void onResume() throws 0S4 {
        C5027Mfe c5027Mfe;
        Note note;
        int iA02 = 05s.A02(1441388677);
        super/*androidx.fragment.app.Fragment*/.onResume();
        Function0 function0 = this.A0K;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.A0N) {
            if (this.A0X) {
                c5027Mfe = this.A0D;
                if (c5027Mfe == null) {
                    csz.A0x("notesMusicPlayerController");
                } else if (c5027Mfe.A01) {
                    this.A0X = false;
                    note = this.A0A;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        String strValueOf = String.valueOf(note.A09);
                        int i = (int) note.A08;
                        NotesMusicGrootComponent.Companion companion = Tk1.A07;
                        PlayerOrigin playerOrigin = PlayerOrigin.A0O;
                        NotesMusicGrootComponent.Companion.A04(playerOrigin, strValueOf, i);
                        companion.A07(playerOrigin, (Integer) null, strValueOf);
                        c5027Mfe.A00 = true;
                        A09(this);
                    }
                }
            }
            05s.A08(-1791810049, iA02);
            return;
        }
        C5089Mgo c5089Mgo = this.A0F;
        if (c5089Mgo != null) {
            c5089Mgo.A02(((Fragment) this).mView, 16);
            if (this.A0X) {
                c5027Mfe = this.A0D;
                if (c5027Mfe == null) {
                    csz.A0x("notesMusicPlayerController");
                } else if (c5027Mfe.A01) {
                    this.A0X = false;
                    note = this.A0A;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        String strValueOf2 = String.valueOf(note.A09);
                        int i2 = (int) note.A08;
                        NotesMusicGrootComponent.Companion companion2 = Tk1.A07;
                        PlayerOrigin playerOrigin2 = PlayerOrigin.A0O;
                        NotesMusicGrootComponent.Companion.A04(playerOrigin2, strValueOf2, i2);
                        companion2.A07(playerOrigin2, (Integer) null, strValueOf2);
                        c5027Mfe.A00 = true;
                        A09(this);
                    }
                }
            }
            05s.A08(-1791810049, iA02);
            return;
        }
        csz.A0x("consumptionViewController");
        throw 0S4.createAndThrow();
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        0MK r4 = this.A0Y.A00;
        ((36K) r4.get()).A01(getContext(), bundle, "note_viewer_consumption_fragment");
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            ((36K) r4.get()).A01(getContext(), bundle2, "note_viewer_consumption_fragment_args");
        }
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:104:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0105 A[EDGE_INSN: B:106:0x0105->B:60:0x0105 BREAK  A[LOOP:0: B:51:0x00e1->B:58:0x0102], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0102 A[LOOP:0: B:51:0x00e1->B:58:0x0102, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:69:0x0175  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ee  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0196, please report this as an issue */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        H8a h8a;
        C2486Lcu c2486LcuA02;
        C4643MXr c4643MXr;
        Note note;
        boolean z;
        Integer numA00;
        Integer num;
        GDF gdf;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        Context context;
        P1S p1s;
        List list;
        Note note2;
        String strA10;
        C5045Mfw c5045Mfw;
        LithoView lithoView;
        GDF gdf2;
        boolean zA1T;
        Iterator it;
        int i;
        Function1 function1;
        Object next;
        int i2;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        Context context2 = this.A00;
        if (context2 == null) {
            csz.A0x("context");
        } else {
            4nJ r7 = new 4nJ(context2);
            190.A03(100076);
            Context context3 = this.A00;
            if (context3 == null) {
                csz.A0x("context");
            } else {
                LithoView lithoView2 = this.A07;
                if (lithoView2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                FrameLayout frameLayout = this.A02;
                if (frameLayout == null) {
                    throw 001.A0Q("Required value was null.");
                }
                C5846MwV c5846MwV = this.A0d;
                FbUserSession fbUserSession2 = this.A04;
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    this.A0H = H9v.A00(context3, frameLayout, fbUserSession2, lithoView2, c5846MwV, r7);
                    this.A05 = 2C2.A00(view);
                    LithoView lithoView3 = this.A06;
                    if (lithoView3 == null) {
                        h8a = this.A0H;
                        if (h8a == null) {
                            csz.A0x("replyComposerController");
                        } else {
                            c2486LcuA02 = A02(this);
                            c4643MXr = (C4643MXr) this.A0f.getValue();
                            note = this.A0A;
                            if (note == null) {
                                csz.A0x("note");
                            } else {
                                if (!this.A0O) {
                                    z = A0A(this);
                                }
                                H8a.A00(this, note, (NotePromptResponse) null, c2486LcuA02, c4643MXr, h8a, z);
                                A04(EnumC4144MDn.CONSUMPTION_VIEW_IMPRESSION, this);
                                19I.A0H(this.A0a);
                                if (this.A04 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    numA00 = Fzg.A00();
                                    num = 0Rv.A00;
                                    if (numA00 != num) {
                                        p1s = (P1S) 19I.A0F(this.A0Z);
                                        if (!p1s.A00) {
                                            p1s.A00 = true;
                                        }
                                    }
                                    gdf = this.A0C;
                                    if (gdf == null) {
                                        threadKey = gdf.A05;
                                        if (threadKey != null) {
                                            fbUserSession = this.A04;
                                            if (fbUserSession == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                context = this.A00;
                                                if (context == null) {
                                                    csz.A0x("context");
                                                } else {
                                                    new P9N(fbUserSession, context).A00(threadKey);
                                                }
                                            }
                                        }
                                        1G9.A03(num, new NoteViewerConsumptionFragment$maybeShowNux$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), L8I.A0R(this, null, 64), LifecycleOwnerKt.getLifecycleScope(this));
                                        A07(this);
                                        return;
                                    }
                                    AbstractC1600L6t.A1H();
                                }
                            }
                        }
                    } else {
                        Note note3 = this.A0A;
                        if (note3 == null) {
                            csz.A0x("note");
                        } else if (note3.A0B == NoteTypeEnum.A02) {
                            190.A03(98853);
                            FbUserSession fbUserSession3 = this.A04;
                            if (fbUserSession3 == null) {
                                csz.A0x("fbUserSession");
                            } else if (23E.A06(fbUserSession3, true)) {
                                Context context4 = this.A00;
                                if (context4 == null) {
                                    csz.A0x("context");
                                } else {
                                    int i3 = 7Bs.A0D(context4).heightPixels;
                                    this.A0S = AbstractC1600L6t.A0t(i3, i3 < 1400 ? 0.35f : 0.5f);
                                    ViewOnLayoutChangeListenerC5448Mq3 viewOnLayoutChangeListenerC5448Mq3 = new ViewOnLayoutChangeListenerC5448Mq3(this, 2);
                                    this.A0P = viewOnLayoutChangeListenerC5448Mq3;
                                    lithoView3.addOnLayoutChangeListener(viewOnLayoutChangeListenerC5448Mq3);
                                    list = this.A0U;
                                    if (list != null) {
                                        note2 = this.A0A;
                                        if (note2 == null) {
                                            csz.A0x("note");
                                        } else {
                                            strA10 = AbstractC1600L6t.A10(note2);
                                            c5045Mfw = this.A0E;
                                            if (c5045Mfw != null) {
                                                gdf2 = this.A0C;
                                                if (gdf2 == null) {
                                                    AbstractC1600L6t.A1H();
                                                } else {
                                                    6WD r1 = gdf2.A02;
                                                    c5045Mfw.A06 = list;
                                                    zA1T = ANS.A1T(list.size(), 1);
                                                    c5045Mfw.A0D = zA1T;
                                                    c5045Mfw.A02 = r1;
                                                    if (zA1T) {
                                                        it = c5045Mfw.A06.iterator();
                                                        i = 0;
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                i = 0;
                                                                break;
                                                            }
                                                            next = it.next();
                                                            i2 = i + 1;
                                                            if (i >= 0) {
                                                                if (AbstractC1600L6t.A10(((NoteWithUserInfo) next).A00).equals(strA10)) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i = i2;
                                                            } else {
                                                                3Bc.A0L();
                                                            }
                                                        }
                                                        c5045Mfw.A00 = i;
                                                        function1 = c5045Mfw.A0B;
                                                        if (function1 != null) {
                                                            18l.A1V(true, function1);
                                                        }
                                                    }
                                                }
                                            }
                                            lithoView = this.A06;
                                            if (lithoView != null) {
                                                C1617L7k c1617L7kA04 = C1617L7k.A04(this, 124);
                                                C1617L7k c1617L7kA05 = C1617L7k.A04(this, 125);
                                                C1617L7k c1617L7kA06 = C1617L7k.A04(this, 126);
                                                C1617L7k c1617L7kA07 = C1617L7k.A04(this, 127);
                                                C1617L7k c1617L7kA08 = C1617L7k.A04(this, 128);
                                                L8W l8wA03 = L8W.A03(this, 132);
                                                C1617L7k c1617L7kA09 = C1617L7k.A04(this, 129);
                                                C4344MLp c4344MLp = new C4344MLp();
                                                c4344MLp.A0B = c1617L7kA04;
                                                c4344MLp.A0A = c1617L7kA05;
                                                c4344MLp.A07 = c1617L7kA06;
                                                c4344MLp.A08 = c1617L7kA07;
                                                c4344MLp.A09 = c1617L7kA08;
                                                c4344MLp.A0C = l8wA03;
                                                c4344MLp.A06 = c1617L7kA09;
                                                c4344MLp.A04 = 001.A07();
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView.setOnTouchListener(new ViewOnTouchListenerC5453Mq8(lithoView, c4344MLp, 4al.A02(18l.A0A(lithoView.getContext()), 5.0f)));
                                            }
                                        }
                                    }
                                    A09(this);
                                    h8a = this.A0H;
                                    if (h8a == null) {
                                        csz.A0x("replyComposerController");
                                    } else {
                                        c2486LcuA02 = A02(this);
                                        c4643MXr = (C4643MXr) this.A0f.getValue();
                                        note = this.A0A;
                                        if (note == null) {
                                            csz.A0x("note");
                                        } else {
                                            if (!this.A0O) {
                                                if (A0A(this)) {
                                                }
                                            }
                                            H8a.A00(this, note, (NotePromptResponse) null, c2486LcuA02, c4643MXr, h8a, z);
                                            A04(EnumC4144MDn.CONSUMPTION_VIEW_IMPRESSION, this);
                                            19I.A0H(this.A0a);
                                            if (this.A04 == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                numA00 = Fzg.A00();
                                                num = 0Rv.A00;
                                                if (numA00 != num) {
                                                    p1s = (P1S) 19I.A0F(this.A0Z);
                                                    if (!p1s.A00) {
                                                        p1s.A00 = true;
                                                    }
                                                }
                                                gdf = this.A0C;
                                                if (gdf == null) {
                                                    threadKey = gdf.A05;
                                                    if (threadKey != null) {
                                                        fbUserSession = this.A04;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            context = this.A00;
                                                            if (context == null) {
                                                                csz.A0x("context");
                                                            } else {
                                                                new P9N(fbUserSession, context).A00(threadKey);
                                                            }
                                                        }
                                                    }
                                                    1G9.A03(num, new NoteViewerConsumptionFragment$maybeShowNux$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), L8I.A0R(this, null, 64), LifecycleOwnerKt.getLifecycleScope(this));
                                                    A07(this);
                                                    return;
                                                }
                                                AbstractC1600L6t.A1H();
                                            }
                                        }
                                    }
                                }
                            } else {
                                list = this.A0U;
                                if (list != null && this.A0V) {
                                    note2 = this.A0A;
                                    if (note2 == null) {
                                        csz.A0x("note");
                                    } else {
                                        strA10 = AbstractC1600L6t.A10(note2);
                                        c5045Mfw = this.A0E;
                                        if (c5045Mfw != null) {
                                            gdf2 = this.A0C;
                                            if (gdf2 == null) {
                                                AbstractC1600L6t.A1H();
                                            } else {
                                                6WD r2 = gdf2.A02;
                                                c5045Mfw.A06 = list;
                                                zA1T = ANS.A1T(list.size(), 1);
                                                c5045Mfw.A0D = zA1T;
                                                c5045Mfw.A02 = r2;
                                                if (zA1T) {
                                                    it = c5045Mfw.A06.iterator();
                                                    i = 0;
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            i = 0;
                                                            break;
                                                        }
                                                        next = it.next();
                                                        i2 = i + 1;
                                                        if (i >= 0) {
                                                            if (AbstractC1600L6t.A10(((NoteWithUserInfo) next).A00).equals(strA10)) {
                                                                break;
                                                            } else {
                                                                i = i2;
                                                            }
                                                        } else {
                                                            3Bc.A0L();
                                                        }
                                                    }
                                                    c5045Mfw.A00 = i;
                                                    function1 = c5045Mfw.A0B;
                                                    if (function1 != null) {
                                                        18l.A1V(true, function1);
                                                    }
                                                }
                                            }
                                        }
                                        lithoView = this.A06;
                                        if (lithoView != null) {
                                            C1617L7k c1617L7kA010 = C1617L7k.A04(this, 124);
                                            C1617L7k c1617L7kA011 = C1617L7k.A04(this, 125);
                                            C1617L7k c1617L7kA012 = C1617L7k.A04(this, 126);
                                            C1617L7k c1617L7kA013 = C1617L7k.A04(this, 127);
                                            C1617L7k c1617L7kA014 = C1617L7k.A04(this, 128);
                                            L8W l8wA04 = L8W.A03(this, 132);
                                            C1617L7k c1617L7kA015 = C1617L7k.A04(this, 129);
                                            C4344MLp c4344MLp2 = new C4344MLp();
                                            c4344MLp2.A0B = c1617L7kA010;
                                            c4344MLp2.A0A = c1617L7kA011;
                                            c4344MLp2.A07 = c1617L7kA012;
                                            c4344MLp2.A08 = c1617L7kA013;
                                            c4344MLp2.A09 = c1617L7kA014;
                                            c4344MLp2.A0C = l8wA04;
                                            c4344MLp2.A06 = c1617L7kA015;
                                            c4344MLp2.A04 = 001.A07();
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView.setOnTouchListener(new ViewOnTouchListenerC5453Mq8(lithoView, c4344MLp2, 4al.A02(18l.A0A(lithoView.getContext()), 5.0f)));
                                        }
                                    }
                                }
                                A09(this);
                                h8a = this.A0H;
                                if (h8a == null) {
                                    csz.A0x("replyComposerController");
                                } else {
                                    c2486LcuA02 = A02(this);
                                    c4643MXr = (C4643MXr) this.A0f.getValue();
                                    note = this.A0A;
                                    if (note == null) {
                                        csz.A0x("note");
                                    } else {
                                        if (!this.A0O) {
                                            if (A0A(this)) {
                                            }
                                        }
                                        H8a.A00(this, note, (NotePromptResponse) null, c2486LcuA02, c4643MXr, h8a, z);
                                        A04(EnumC4144MDn.CONSUMPTION_VIEW_IMPRESSION, this);
                                        19I.A0H(this.A0a);
                                        if (this.A04 == null) {
                                            csz.A0x("fbUserSession");
                                        } else {
                                            numA00 = Fzg.A00();
                                            num = 0Rv.A00;
                                            if (numA00 != num) {
                                                p1s = (P1S) 19I.A0F(this.A0Z);
                                                if (!p1s.A00) {
                                                    p1s.A00 = true;
                                                }
                                            }
                                            gdf = this.A0C;
                                            if (gdf == null) {
                                                threadKey = gdf.A05;
                                                if (threadKey != null) {
                                                    fbUserSession = this.A04;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        context = this.A00;
                                                        if (context == null) {
                                                            csz.A0x("context");
                                                        } else {
                                                            new P9N(fbUserSession, context).A00(threadKey);
                                                        }
                                                    }
                                                }
                                                1G9.A03(num, new NoteViewerConsumptionFragment$maybeShowNux$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), L8I.A0R(this, null, 64), LifecycleOwnerKt.getLifecycleScope(this));
                                                A07(this);
                                                return;
                                            }
                                            AbstractC1600L6t.A1H();
                                        }
                                    }
                                }
                            }
                        } else {
                            list = this.A0U;
                            if (list != null) {
                                note2 = this.A0A;
                                if (note2 == null) {
                                    csz.A0x("note");
                                } else {
                                    strA10 = AbstractC1600L6t.A10(note2);
                                    c5045Mfw = this.A0E;
                                    if (c5045Mfw != null) {
                                        gdf2 = this.A0C;
                                        if (gdf2 == null) {
                                            AbstractC1600L6t.A1H();
                                        } else {
                                            6WD r3 = gdf2.A02;
                                            c5045Mfw.A06 = list;
                                            zA1T = ANS.A1T(list.size(), 1);
                                            c5045Mfw.A0D = zA1T;
                                            c5045Mfw.A02 = r3;
                                            if (zA1T) {
                                                it = c5045Mfw.A06.iterator();
                                                i = 0;
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        i = 0;
                                                        break;
                                                    }
                                                    next = it.next();
                                                    i2 = i + 1;
                                                    if (i >= 0) {
                                                        if (AbstractC1600L6t.A10(((NoteWithUserInfo) next).A00).equals(strA10)) {
                                                            break;
                                                            break;
                                                        }
                                                        i = i2;
                                                    } else {
                                                        3Bc.A0L();
                                                    }
                                                }
                                                c5045Mfw.A00 = i;
                                                function1 = c5045Mfw.A0B;
                                                if (function1 != null) {
                                                    18l.A1V(true, function1);
                                                }
                                            }
                                        }
                                    }
                                    lithoView = this.A06;
                                    if (lithoView != null) {
                                        C1617L7k c1617L7kA016 = C1617L7k.A04(this, 124);
                                        C1617L7k c1617L7kA017 = C1617L7k.A04(this, 125);
                                        C1617L7k c1617L7kA018 = C1617L7k.A04(this, 126);
                                        C1617L7k c1617L7kA019 = C1617L7k.A04(this, 127);
                                        C1617L7k c1617L7kA0110 = C1617L7k.A04(this, 128);
                                        L8W l8wA05 = L8W.A03(this, 132);
                                        C1617L7k c1617L7kA0111 = C1617L7k.A04(this, 129);
                                        C4344MLp c4344MLp3 = new C4344MLp();
                                        c4344MLp3.A0B = c1617L7kA016;
                                        c4344MLp3.A0A = c1617L7kA017;
                                        c4344MLp3.A07 = c1617L7kA018;
                                        c4344MLp3.A08 = c1617L7kA019;
                                        c4344MLp3.A09 = c1617L7kA0110;
                                        c4344MLp3.A0C = l8wA05;
                                        c4344MLp3.A06 = c1617L7kA0111;
                                        c4344MLp3.A04 = 001.A07();
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView.setOnTouchListener(new ViewOnTouchListenerC5453Mq8(lithoView, c4344MLp3, 4al.A02(18l.A0A(lithoView.getContext()), 5.0f)));
                                    }
                                }
                            }
                            A09(this);
                            h8a = this.A0H;
                            if (h8a == null) {
                                csz.A0x("replyComposerController");
                            } else {
                                c2486LcuA02 = A02(this);
                                c4643MXr = (C4643MXr) this.A0f.getValue();
                                note = this.A0A;
                                if (note == null) {
                                    csz.A0x("note");
                                } else {
                                    if (!this.A0O) {
                                        if (A0A(this)) {
                                        }
                                    }
                                    H8a.A00(this, note, (NotePromptResponse) null, c2486LcuA02, c4643MXr, h8a, z);
                                    A04(EnumC4144MDn.CONSUMPTION_VIEW_IMPRESSION, this);
                                    19I.A0H(this.A0a);
                                    if (this.A04 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        numA00 = Fzg.A00();
                                        num = 0Rv.A00;
                                        if (numA00 != num) {
                                            p1s = (P1S) 19I.A0F(this.A0Z);
                                            if (!p1s.A00) {
                                                p1s.A00 = true;
                                            }
                                        }
                                        gdf = this.A0C;
                                        if (gdf == null) {
                                            threadKey = gdf.A05;
                                            if (threadKey != null) {
                                                fbUserSession = this.A04;
                                                if (fbUserSession == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    context = this.A00;
                                                    if (context == null) {
                                                        csz.A0x("context");
                                                    } else {
                                                        new P9N(fbUserSession, context).A00(threadKey);
                                                    }
                                                }
                                            }
                                            1G9.A03(num, new NoteViewerConsumptionFragment$maybeShowNux$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), L8I.A0R(this, null, 64), LifecycleOwnerKt.getLifecycleScope(this));
                                            A07(this);
                                            return;
                                        }
                                        AbstractC1600L6t.A1H();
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
