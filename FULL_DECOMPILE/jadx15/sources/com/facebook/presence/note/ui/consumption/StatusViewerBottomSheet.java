package com.facebook.presence.note.ui.consumption;

import X.001;
import X.05s;
import X.0Rv;
import X.0S4;
import X.18l;
import X.18m;
import X.190;
import X.1DJ;
import X.1ON;
import X.2bM;
import X.2bQ;
import X.2lG;
import X.2qm;
import X.3Bd;
import X.3Bf;
import X.4ax;
import X.4bA;
import X.4nJ;
import X.5LN;
import X.7Bt;
import X.8eU;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C1617L7k;
import X.C2407LbU;
import X.C2486Lcu;
import X.C2518LdT;
import X.C3192Lp6;
import X.C4643MXr;
import X.C5027Mfe;
import X.C5075MgX;
import X.C5089Mgo;
import X.C5551Mrj;
import X.C5814Mvy;
import X.C5845MwU;
import X.Fv3;
import X.Fv8;
import X.Fv9;
import X.GDF;
import X.Gsf;
import X.H8a;
import X.H9v;
import X.HqA;
import X.HqF;
import X.JcP;
import X.L7B;
import X.Ld3;
import X.NIW;
import X.NIY;
import X.QJa;
import X.QNo;
import X.UAF;
import X.aaE;
import X.csz;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import com.facebook.resources.ui.FbFrameLayout;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusViewerBottomSheet extends BaseMigBottomSheetDialogFragment {
    public InputMethodManager A00;
    public FrameLayout A01;
    public LinearLayout A02;
    public FbUserSession A03;
    public LithoView A04;
    public MontageBucketPreview A05;
    public Note A06;
    public 4ax A07;
    public GDF A08;
    public H8a A09;
    public Function0 A0A;
    public Function1 A0B;
    public boolean A0C;
    public boolean A0D;
    public LithoView A0E;
    public MontageViewerReactionsOverlayView A0F;
    public MigColorScheme A0G;
    public C5027Mfe A0H;
    public C5089Mgo A0I;
    public final 1ON A0L = new 1ON(0Rv.A00);
    public final C5075MgX A0J = new C5075MgX(NIW.A00);
    public final C5814Mvy A0K = new C5814Mvy(this, 0);
    public final C5845MwU A0M = new C5845MwU(this);

    public static final C2486Lcu A03(StatusViewerBottomSheet statusViewerBottomSheet) {
        FbUserSession fbUserSession = statusViewerBottomSheet.A03;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
        } else {
            GDF gdf = statusViewerBottomSheet.A08;
            if (gdf != null) {
                Context context = gdf.A01;
                NavigationTrigger navigationTrigger = gdf.A06;
                User user = gdf.A08;
                boolean z = gdf.A0C;
                ThreadKey threadKey = gdf.A05;
                2qm r9 = gdf.A00();
                boolean z2 = gdf.A0B;
                int i = gdf.A00;
                return new C2486Lcu(context, gdf.A02, gdf.A03, gdf.A04, fbUserSession, threadKey, navigationTrigger, r9, user, 0Rv.A00, i, z, z2);
            }
            csz.A0x("consumptionViewDataModel");
        }
        throw 0S4.createAndThrow();
    }

    public static final void A05(2lG r30, 2bQ r31, StatusViewerBottomSheet statusViewerBottomSheet, String str) {
        4ax r10 = statusViewerBottomSheet.A07;
        if (r10 == null) {
            csz.A0x("notesLogger");
        } else {
            GDF gdf = statusViewerBottomSheet.A08;
            if (gdf == null) {
                csz.A0x("consumptionViewDataModel");
            } else {
                8eU r12 = gdf.A03;
                Integer num = 0Rv.A00;
                UAF uaf = gdf.A04;
                Note note = statusViewerBottomSheet.A06;
                if (note == null) {
                    csz.A0x("note");
                } else {
                    long j = note.A05;
                    long jA0H = AbstractC1602L6v.A0H(gdf);
                    Note note2 = statusViewerBottomSheet.A06;
                    if (note2 == null) {
                        csz.A0x("note");
                    } else {
                        long j2 = note2.A07;
                        GDF gdf2 = statusViewerBottomSheet.A08;
                        if (gdf2 == null) {
                            csz.A0x("consumptionViewDataModel");
                        } else {
                            ThreadKey threadKey = gdf2.A05;
                            long jA12 = threadKey != null ? threadKey.A12() : 0L;
                            2bM r13 = 2bM.A0A;
                            4ax r4 = statusViewerBottomSheet.A07;
                            if (r4 == null) {
                                csz.A0x("notesLogger");
                            } else {
                                4bA r15 = r4.A0D(gdf2.A00(), false);
                                GDF gdf3 = statusViewerBottomSheet.A08;
                                if (gdf3 != null) {
                                    r10.A0I(r30, r12, r13, uaf, r15, r31, (C2407LbU) null, (Boolean) null, num, Long.valueOf(j), Long.valueOf(AbstractC1602L6v.A0H(gdf3)), str, gdf3.A00, jA0H, j2, jA12, false, gdf3.A0B);
                                    return;
                                }
                                csz.A0x("consumptionViewDataModel");
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A06(StatusViewerBottomSheet statusViewerBottomSheet) {
        statusViewerBottomSheet.A0D = false;
        View view = ((Fragment) statusViewerBottomSheet).mView;
        if (view != null) {
            InputMethodManager inputMethodManager = statusViewerBottomSheet.A00;
            if (inputMethodManager == null) {
                AbstractC1600L6t.A1G();
                throw 0S4.createAndThrow();
            }
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        Fv9.A0t(statusViewerBottomSheet);
        View view2 = ((Fragment) statusViewerBottomSheet).mView;
        AbstractC1604L6x.A0o(view2 instanceof ViewGroup ? view2 : null, -2);
        AbstractC1604L6x.A0o(statusViewerBottomSheet.A02, -2);
        LinearLayout linearLayout = statusViewerBottomSheet.A02;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        FrameLayout frameLayout = statusViewerBottomSheet.A01;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    public View A1n() throws 0S4 {
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        Note note;
        C2518LdT c2518LdT;
        GDF gdf;
        User user;
        Note note2;
        C5089Mgo c5089Mgo;
        Context contextRequireContext = requireContext();
        LithoView lithoView = new LithoView(contextRequireContext, (AttributeSet) null);
        AbstractC1601L6u.A1J(lithoView, -1, 0);
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
        } else {
            MigColorScheme migColorScheme = this.A0G;
            if (migColorScheme == null) {
                Fv3.A1B();
            } else {
                GDF gdf2 = this.A08;
                if (gdf2 == null) {
                    AbstractC1600L6t.A1H();
                } else {
                    User user2 = gdf2.A08;
                    Note note3 = this.A06;
                    if (note3 == null) {
                        csz.A0x("note");
                    } else {
                        List list = note3.A0R;
                        if (list != null) {
                            arrayListA0z = 001.A0z();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                AbstractC1604L6x.A1X(arrayListA0z, it);
                            }
                        } else {
                            arrayListA0z = QJa.A00;
                        }
                        Note note4 = this.A06;
                        if (note4 == null) {
                            csz.A0x("note");
                        } else {
                            List list2 = note4.A0R;
                            if (list2 != null) {
                                arrayListA0z2 = 001.A0z();
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    7Bt.A1U(arrayListA0z2, it2);
                                }
                            } else {
                                arrayListA0z2 = QJa.A00;
                            }
                            Note note5 = this.A06;
                            if (note5 == null) {
                                csz.A0x("note");
                            } else {
                                List listA01 = note5.A0Q;
                                if (listA01 != null) {
                                    note = this.A06;
                                    if (note == null) {
                                        csz.A0x("note");
                                    } else {
                                        c2518LdT = new C2518LdT(null, null, null, null, Long.valueOf(note.A05), arrayListA0z, arrayListA0z2, listA01, 50, false, false, false, false, false, false, false, true, false);
                                        gdf = this.A08;
                                        if (gdf == null) {
                                            AbstractC1600L6t.A1H();
                                        } else {
                                            user = gdf.A08;
                                            note2 = this.A06;
                                            if (note2 == null) {
                                                csz.A0x("note");
                                            } else {
                                                Ld3 ld3 = new Ld3(this.A05, c2518LdT, user, note2.A0E, false);
                                                3Bf r15 = 3Bd.A00((Object) null);
                                                NIY niyA13 = AbstractC1600L6t.A13(this, 20);
                                                C1617L7k c1617L7kA04 = C1617L7k.A04(this, 135);
                                                L7B l7bA06 = L7B.A06(89);
                                                csz.A0f(user2);
                                                C3192Lp6 c3192Lp6 = new C3192Lp6();
                                                c3192Lp6.A01 = fbUserSession;
                                                c3192Lp6.A03 = migColorScheme;
                                                c3192Lp6.A06 = user2;
                                                c3192Lp6.A05 = ld3;
                                                c3192Lp6.A0K = r15;
                                                c3192Lp6.A07 = null;
                                                c3192Lp6.A0I = null;
                                                c3192Lp6.A0D = niyA13;
                                                c3192Lp6.A0H = null;
                                                c3192Lp6.A00 = 1.0f;
                                                c3192Lp6.A0M = false;
                                                c3192Lp6.A0C = c1617L7kA04;
                                                c3192Lp6.A0E = null;
                                                c3192Lp6.A0A = null;
                                                c3192Lp6.A0G = null;
                                                c3192Lp6.A0J = null;
                                                c3192Lp6.A0F = null;
                                                c3192Lp6.A09 = null;
                                                c3192Lp6.A04 = null;
                                                c3192Lp6.A0N = false;
                                                c3192Lp6.A0L = false;
                                                c3192Lp6.A0O = false;
                                                c3192Lp6.A02 = null;
                                                c3192Lp6.A08 = null;
                                                c3192Lp6.A0B = l7bA06;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView.A11(c3192Lp6);
                                                this.A0E = lithoView;
                                                c5089Mgo = this.A0I;
                                                if (c5089Mgo == null) {
                                                    this.A04 = c5089Mgo.A01();
                                                    FrameLayout frameLayout = new FrameLayout(contextRequireContext);
                                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                                    layoutParams.gravity = 80;
                                                    frameLayout.setLayoutParams(layoutParams);
                                                    frameLayout.setVisibility(8);
                                                    this.A01 = frameLayout;
                                                    LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(contextRequireContext, 1);
                                                    AbstractC1603L6w.A16(linearLayoutA0G, -1, -2);
                                                    linearLayoutA0G.addView(this.A0E);
                                                    linearLayoutA0G.addView(this.A04);
                                                    this.A02 = linearLayoutA0G;
                                                    MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = new MontageViewerReactionsOverlayView(contextRequireContext, (AttributeSet) null, 0);
                                                    18l.A11(montageViewerReactionsOverlayView, -1);
                                                    FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
                                                    csz.A0q(fbUserSession2, 0);
                                                    montageViewerReactionsOverlayView.A01 = fbUserSession2;
                                                    this.A0F = montageViewerReactionsOverlayView;
                                                    FbFrameLayout fbFrameLayout = new FbFrameLayout(contextRequireContext);
                                                    fbFrameLayout.setId(View.generateViewId());
                                                    AbstractC1603L6w.A16(fbFrameLayout, -1, -2);
                                                    fbFrameLayout.addView(this.A02);
                                                    fbFrameLayout.addView(this.A0F);
                                                    fbFrameLayout.addView(this.A01);
                                                    try {
                                                        fbFrameLayout.setTag(Class.forName("com.facebook.R$id").getField("content_view_manager_tag").getInt(null), new C5551Mrj(this));
                                                    } catch (Exception unused) {
                                                    }
                                                    return fbFrameLayout;
                                                }
                                                csz.A0x("consumptionViewController");
                                            }
                                        }
                                    }
                                } else {
                                    FbUserSession fbUserSession3 = this.A03;
                                    if (fbUserSession3 == null) {
                                        AbstractC1600L6t.A1D();
                                    } else {
                                        listA01 = StatusColorPalette.A01(fbUserSession3, (aaE) null, arrayListA0z2, arrayListA0z, false);
                                        note = this.A06;
                                        if (note == null) {
                                            csz.A0x("note");
                                        } else {
                                            c2518LdT = new C2518LdT(null, null, null, null, Long.valueOf(note.A05), arrayListA0z, arrayListA0z2, listA01, 50, false, false, false, false, false, false, false, true, false);
                                            gdf = this.A08;
                                            if (gdf == null) {
                                                AbstractC1600L6t.A1H();
                                            } else {
                                                user = gdf.A08;
                                                note2 = this.A06;
                                                if (note2 == null) {
                                                    csz.A0x("note");
                                                } else {
                                                    Ld3 ld4 = new Ld3(this.A05, c2518LdT, user, note2.A0E, false);
                                                    3Bf r16 = 3Bd.A00((Object) null);
                                                    NIY niyA14 = AbstractC1600L6t.A13(this, 20);
                                                    C1617L7k c1617L7kA05 = C1617L7k.A04(this, 135);
                                                    L7B l7bA07 = L7B.A06(89);
                                                    csz.A0f(user2);
                                                    C3192Lp6 c3192Lp7 = new C3192Lp6();
                                                    c3192Lp7.A01 = fbUserSession;
                                                    c3192Lp7.A03 = migColorScheme;
                                                    c3192Lp7.A06 = user2;
                                                    c3192Lp7.A05 = ld4;
                                                    c3192Lp7.A0K = r16;
                                                    c3192Lp7.A07 = null;
                                                    c3192Lp7.A0I = null;
                                                    c3192Lp7.A0D = niyA14;
                                                    c3192Lp7.A0H = null;
                                                    c3192Lp7.A00 = 1.0f;
                                                    c3192Lp7.A0M = false;
                                                    c3192Lp7.A0C = c1617L7kA05;
                                                    c3192Lp7.A0E = null;
                                                    c3192Lp7.A0A = null;
                                                    c3192Lp7.A0G = null;
                                                    c3192Lp7.A0J = null;
                                                    c3192Lp7.A0F = null;
                                                    c3192Lp7.A09 = null;
                                                    c3192Lp7.A04 = null;
                                                    c3192Lp7.A0N = false;
                                                    c3192Lp7.A0L = false;
                                                    c3192Lp7.A0O = false;
                                                    c3192Lp7.A02 = null;
                                                    c3192Lp7.A08 = null;
                                                    c3192Lp7.A0B = l7bA07;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    lithoView.A11(c3192Lp7);
                                                    this.A0E = lithoView;
                                                    c5089Mgo = this.A0I;
                                                    if (c5089Mgo == null) {
                                                        this.A04 = c5089Mgo.A01();
                                                        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
                                                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                                                        layoutParams2.gravity = 80;
                                                        frameLayout2.setLayoutParams(layoutParams2);
                                                        frameLayout2.setVisibility(8);
                                                        this.A01 = frameLayout2;
                                                        LinearLayout linearLayoutA0G2 = AbstractC1601L6u.A0G(contextRequireContext, 1);
                                                        AbstractC1603L6w.A16(linearLayoutA0G2, -1, -2);
                                                        linearLayoutA0G2.addView(this.A0E);
                                                        linearLayoutA0G2.addView(this.A04);
                                                        this.A02 = linearLayoutA0G2;
                                                        MontageViewerReactionsOverlayView montageViewerReactionsOverlayView2 = new MontageViewerReactionsOverlayView(contextRequireContext, (AttributeSet) null, 0);
                                                        18l.A11(montageViewerReactionsOverlayView2, -1);
                                                        FbUserSession fbUserSession4 = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
                                                        csz.A0q(fbUserSession4, 0);
                                                        montageViewerReactionsOverlayView2.A01 = fbUserSession4;
                                                        this.A0F = montageViewerReactionsOverlayView2;
                                                        FbFrameLayout fbFrameLayout2 = new FbFrameLayout(contextRequireContext);
                                                        fbFrameLayout2.setId(View.generateViewId());
                                                        AbstractC1603L6w.A16(fbFrameLayout2, -1, -2);
                                                        fbFrameLayout2.addView(this.A02);
                                                        fbFrameLayout2.addView(this.A0F);
                                                        fbFrameLayout2.addView(this.A01);
                                                        fbFrameLayout2.setTag(Class.forName("com.facebook.R$id").getField("content_view_manager_tag").getInt(null), new C5551Mrj(this));
                                                        return fbFrameLayout2;
                                                    }
                                                    csz.A0x("consumptionViewController");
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

    public Gsf A1p() {
        return new QNo(75);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1v() throws 0S4 {
        C5027Mfe c5027Mfe = this.A0H;
        if (c5027Mfe == null || !c5027Mfe.A01) {
            return;
        }
        Note note = this.A06;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        C5027Mfe.A00(note, c5027Mfe);
    }

    public boolean A20() {
        return !this.A0D;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:62:0x015e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0170  */
    /* JADX WARN: Code duplicated, block: B:66:0x0182  */
    /* JADX WARN: Code duplicated, block: B:68:0x0195  */
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable thA0Q;
        int i;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        Parcelable.Creator creator4;
        MontageBucketPreview montageBucketPreview;
        Parcelable.Creator creator5;
        int iA02 = 05s.A02(-644362262);
        super.onCreate(bundle);
        this.A03 = Fv8.A0E(this);
        this.A0G = 18m.A0H();
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession != null) {
            this.A07 = (4ax) 1DJ.A06(fbUserSession, 131103);
            Bundle bundle2 = ((Fragment) this).mArguments;
            if (bundle2 != null) {
                Object objA0z = AbstractC1601L6u.A0z(Note.class);
                if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                    thA0Q = AbstractC1603L6w.A0i(Note.class);
                    i = -1079960106;
                } else {
                    Note noteA0G = Fv9.A0G(bundle2, creator, Note.class, "note");
                    if (noteA0G != null) {
                        this.A06 = noteA0G;
                        Bundle bundle3 = ((Fragment) this).mArguments;
                        if (bundle3 != null) {
                            Object objA0z2 = AbstractC1601L6u.A0z(User.class);
                            if (!(objA0z2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z2) == null) {
                                thA0Q = AbstractC1603L6w.A0i(User.class);
                                i = 1814037537;
                            } else {
                                User userA0G = Fv9.A0G(bundle3, creator2, User.class, "user");
                                if (userA0G != null) {
                                    Bundle bundle4 = ((Fragment) this).mArguments;
                                    if (bundle4 != null) {
                                        Object objA0z3 = AbstractC1601L6u.A0z(ThreadKey.class);
                                        if (!(objA0z3 instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0z3) == null) {
                                            thA0Q = AbstractC1603L6w.A0i(ThreadKey.class);
                                            i = 747813664;
                                        } else {
                                            ThreadKey threadKeyA0G = Fv9.A0G(bundle4, creator3, ThreadKey.class, "thread_key");
                                            if (threadKeyA0G != null) {
                                                Bundle bundle5 = ((Fragment) this).mArguments;
                                                if (bundle5 != null) {
                                                    Object objA0z4 = AbstractC1601L6u.A0z(NoteViewerDataModel.class);
                                                    if (!(objA0z4 instanceof Parcelable.Creator) || (creator4 = (Parcelable.Creator) objA0z4) == null) {
                                                        thA0Q = AbstractC1603L6w.A0i(NoteViewerDataModel.class);
                                                        i = -543245420;
                                                    } else {
                                                        NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) Fv9.A0G(bundle5, creator4, NoteViewerDataModel.class, "note_viewer_data_model");
                                                        if (noteViewerDataModel != null) {
                                                            Bundle bundle6 = ((Fragment) this).mArguments;
                                                            if (bundle6 != null) {
                                                                Object objA0z5 = AbstractC1601L6u.A0z(MontageBucketPreview.class);
                                                                if (!(objA0z5 instanceof Parcelable.Creator) || (creator5 = (Parcelable.Creator) objA0z5) == null) {
                                                                    thA0Q = AbstractC1603L6w.A0i(MontageBucketPreview.class);
                                                                    i = 525913732;
                                                                } else {
                                                                    montageBucketPreview = (MontageBucketPreview) Fv9.A0G(bundle6, creator5, MontageBucketPreview.class, "montage_thread_info");
                                                                }
                                                            } else {
                                                                montageBucketPreview = null;
                                                            }
                                                            this.A05 = montageBucketPreview;
                                                            GDF gdf = new GDF(requireContext(), noteViewerDataModel.A01, noteViewerDataModel.A02, noteViewerDataModel.A03, threadKeyA0G, noteViewerDataModel.A04, (5LN) null, userA0G, noteViewerDataModel.A05, 0Rv.A00, noteViewerDataModel.A00, false, noteViewerDataModel.A06, true);
                                                            this.A08 = gdf;
                                                            4ax r6 = this.A07;
                                                            if (r6 == null) {
                                                                AbstractC1600L6t.A1C();
                                                            } else {
                                                                MsgrNoteEntryPoint msgrNoteEntryPointA00 = JcP.A00(gdf.A03);
                                                                Note note = this.A06;
                                                                if (note == null) {
                                                                    csz.A0x("note");
                                                                } else {
                                                                    4ax.A09(msgrNoteEntryPointA00, note.A0B, r6, Long.valueOf(note.A05), 2, false, true);
                                                                    190.A03(247522);
                                                                    Note note2 = this.A06;
                                                                    if (note2 != null) {
                                                                        this.A0H = new C5027Mfe(note2);
                                                                        Context contextA02 = HqA.A02(this, 115858);
                                                                        View view = ((Fragment) this).mView;
                                                                        FragmentActivity activity = getActivity();
                                                                        this.A0I = new C5089Mgo(contextA02, view, activity != null ? activity.getWindow() : null, this.A0L);
                                                                        this.A00 = HqF.A05(this);
                                                                        05s.A08(-1416154762, iA02);
                                                                        return;
                                                                    }
                                                                    csz.A0x("note");
                                                                }
                                                            }
                                                        } else {
                                                            thA0Q = 001.A0Q("NoteViewerDataModel required");
                                                            i = 342902287;
                                                        }
                                                    }
                                                } else {
                                                    thA0Q = 001.A0Q("NoteViewerDataModel required");
                                                    i = 342902287;
                                                }
                                            } else {
                                                thA0Q = 001.A0Q("ThreadKey required");
                                                i = 17715329;
                                            }
                                        }
                                    } else {
                                        thA0Q = 001.A0Q("ThreadKey required");
                                        i = 17715329;
                                    }
                                } else {
                                    thA0Q = 001.A0Q("User required");
                                    i = -658676684;
                                }
                            }
                        } else {
                            thA0Q = 001.A0Q("User required");
                            i = -658676684;
                        }
                    } else {
                        thA0Q = 001.A0Q("Note required");
                        i = -1414078267;
                    }
                }
            } else {
                thA0Q = 001.A0Q("Note required");
                i = -1414078267;
            }
            05s.A08(i, iA02);
            throw thA0Q;
        }
        AbstractC1600L6t.A1D();
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        int iA02 = 05s.A02(-592250699);
        4ax r0 = this.A07;
        if (r0 == null) {
            AbstractC1600L6t.A1C();
            throw 0S4.createAndThrow();
        }
        r0.A0E();
        this.A0C = false;
        super/*X.551*/.onDestroyView();
        this.A0E = null;
        this.A04 = null;
        this.A01 = null;
        this.A02 = null;
        05s.A08(964422277, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        4nJ r13 = new 4nJ(requireContext());
        Context contextA02 = HqA.A02(this, 100076);
        LithoView lithoView = this.A04;
        if (lithoView == null) {
            throw 001.A0Q("Required value was null.");
        }
        FrameLayout frameLayout = this.A01;
        if (frameLayout == null) {
            throw 001.A0Q("Required value was null.");
        }
        C5845MwU c5845MwU = this.A0M;
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
        } else {
            H8a h8aA00 = H9v.A00(contextA02, frameLayout, fbUserSession, lithoView, c5845MwU, r13);
            this.A09 = h8aA00;
            C2486Lcu c2486LcuA03 = A03(this);
            Note note = this.A06;
            if (note != null) {
                H8a.A00(this, note, (NotePromptResponse) null, c2486LcuA03, (C4643MXr) null, h8aA00, false);
                return;
            }
            AbstractC1600L6t.A19();
        }
        throw 0S4.createAndThrow();
    }
}
