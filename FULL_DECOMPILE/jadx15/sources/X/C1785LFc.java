package X;

import android.content.Context;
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
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.resources.ui.FbFrameLayout;
import com.facebook.user.model.User;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1785LFc extends 38y implements 5o5 {
    public static final String __redex_internal_original_name = "NotePromptResponseConsumptionFragment";
    public FbUserSession A00;
    public LithoView A01;
    public MigColorScheme A02;
    public NotePromptResponse A03;
    public GDF A04;
    public C4720MaY A05;
    public InputMethodManager A06;
    public FrameLayout A07;
    public LinearLayout A08;
    public 5KX A09;
    public LithoView A0A;
    public MontageViewerReactionsOverlayView A0B;
    public C5089Mgo A0C;
    public Integer A0D;
    public final 1ON A0E = new 1ON(0Rv.A00);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1a(boolean z, boolean z2) throws 0S4 {
        1ON r1;
        Integer num;
        super.A1a(z, z2);
        C5089Mgo c5089Mgo = this.A0C;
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
    public void A1e(Bundle bundle) throws IllegalAccessException, 0S4 {
        ThreadKey threadKey;
        NoteViewerDataModel noteViewerDataModel;
        8eU r6;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        this.A00 = Fv8.A0E(this);
        this.A02 = 18m.A0H();
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(NotePromptResponse.class.getDeclaredField("CREATOR"));
            if (creatorA0P == null) {
                throw AbstractC1603L6w.A0i(NotePromptResponse.class);
            }
            NotePromptResponse notePromptResponse = (NotePromptResponse) Fv9.A0G(bundle2, creatorA0P, NotePromptResponse.class, "note_prompt_response");
            if (notePromptResponse != null) {
                this.A03 = notePromptResponse;
                Bundle bundle3 = ((Fragment) this).mArguments;
                if (bundle3 != null) {
                    Object objA0z = AbstractC1601L6u.A0z(ThreadKey.class);
                    if (!(objA0z instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z) == null) {
                        throw AbstractC1603L6w.A0i(ThreadKey.class);
                    }
                    threadKey = (ThreadKey) Fv9.A0G(bundle3, creator2, ThreadKey.class, "thread_key");
                } else {
                    threadKey = null;
                }
                Bundle bundle4 = ((Fragment) this).mArguments;
                if (bundle4 != null) {
                    Object objA0z2 = AbstractC1601L6u.A0z(NoteViewerDataModel.class);
                    if (!(objA0z2 instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z2) == null) {
                        throw AbstractC1603L6w.A0i(NoteViewerDataModel.class);
                    }
                    noteViewerDataModel = (NoteViewerDataModel) Fv9.A0G(bundle4, creator, NoteViewerDataModel.class, "note_viewer_data_model");
                } else {
                    noteViewerDataModel = null;
                }
                Context contextRequireContext = requireContext();
                if (noteViewerDataModel == null || (r6 = noteViewerDataModel.A02) == null) {
                    throw 001.A0Q("Entry point required");
                }
                UAF uaf = noteViewerDataModel.A03;
                NotePromptResponse notePromptResponse2 = this.A03;
                if (notePromptResponse2 == null) {
                    csz.A0x("response");
                    throw 0S4.createAndThrow();
                }
                User user = notePromptResponse2.A03;
                1zm r12 = noteViewerDataModel.A05;
                NavigationTrigger navigationTrigger = noteViewerDataModel.A04;
                if (threadKey == null) {
                    throw 001.A0Q("Thread key required");
                }
                this.A04 = new GDF(contextRequireContext, noteViewerDataModel.A01, r6, uaf, threadKey, navigationTrigger, (5LN) null, user, r12, (Integer) null, noteViewerDataModel.A00, false, noteViewerDataModel.A06, false);
                Context contextA02 = HqA.A02(this, 115858);
                View view = ((Fragment) this).mView;
                FragmentActivity activity = getActivity();
                this.A0C = new C5089Mgo(contextA02, view, activity != null ? activity.getWindow() : null, this.A0E);
                return;
            }
        }
        throw 001.A0Q("Prompt response required");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public boolean EPP() throws 0S4 {
        C4720MaY c4720MaY = this.A05;
        if (c4720MaY == null) {
            csz.A0x("responseConsumptionController");
            throw 0S4.createAndThrow();
        }
        if (!c4720MaY.A0J) {
            return false;
        }
        c4720MaY.A02();
        c4720MaY.A01();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        Window window;
        WindowManager.LayoutParams attributes;
        int iA02 = 05s.A02(1959168638);
        C5089Mgo c5089Mgo = this.A0C;
        Integer numValueOf = null;
        if (c5089Mgo == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        LithoView lithoView = new LithoView(c5089Mgo.A02, (AttributeSet) null);
        20b r2 = ComponentTree.A05(lithoView.A0B);
        r2.A07 = c5089Mgo.A03;
        AbstractC1600L6t.A1S(r2, lithoView);
        AbstractC1601L6u.A1J(lithoView, -1, 0);
        this.A01 = lithoView;
        C5089Mgo c5089Mgo2 = this.A0C;
        if (c5089Mgo2 == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        this.A0A = c5089Mgo2.A01();
        FrameLayout frameLayoutA0A = Fv6.A0A(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        frameLayoutA0A.setLayoutParams(layoutParams);
        this.A07 = frameLayoutA0A;
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(this.A01);
        linearLayout.addView(this.A0A);
        this.A08 = linearLayout;
        C5089Mgo c5089Mgo3 = this.A0C;
        if (c5089Mgo3 == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = new MontageViewerReactionsOverlayView(c5089Mgo3.A00, (AttributeSet) null, 0);
        18l.A11(montageViewerReactionsOverlayView, -1);
        this.A0B = montageViewerReactionsOverlayView;
        C5089Mgo c5089Mgo4 = this.A0C;
        if (c5089Mgo4 == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        FbFrameLayout fbFrameLayout = new FbFrameLayout(c5089Mgo4.A00);
        18l.A11(fbFrameLayout, -1);
        fbFrameLayout.addView(this.A08);
        fbFrameLayout.addView(this.A0B);
        fbFrameLayout.addView(this.A07);
        if (this.A0D == null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                numValueOf = Integer.valueOf(attributes.softInputMode);
            }
            this.A0D = numValueOf;
        }
        C5089Mgo c5089Mgo5 = this.A0C;
        if (c5089Mgo5 == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        c5089Mgo5.A02(c5089Mgo5.A01, 16);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.setRequestedOrientation(1);
        }
        InputMethodManager inputMethodManagerA05 = HqF.A05(this);
        this.A06 = inputMethodManagerA05;
        inputMethodManagerA05.showSoftInput(fbFrameLayout, 0);
        05s.A08(1212551086, iA02);
        return fbFrameLayout;
    }

    public void onDestroy() {
        Window window;
        int iA02 = 05s.A02(1885539866);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        Integer num = this.A0D;
        if (num != null) {
            int iIntValue = num.intValue();
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.setSoftInputMode(iIntValue);
            }
        }
        this.A0D = null;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.setRequestedOrientation(-1);
        }
        05s.A08(526997235, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1428992360);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A01 = null;
        this.A0A = null;
        this.A0B = null;
        this.A07 = null;
        this.A08 = null;
        this.A0E.EJN(0Rv.A0C);
        05s.A08(-1532475904, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onPause() throws 0S4 {
        int iA02 = 05s.A02(-1392468703);
        super/*androidx.fragment.app.Fragment*/.onPause();
        if (1WZ.A00(requireContext())) {
            C4720MaY c4720MaY = this.A05;
            if (c4720MaY == null) {
                csz.A0x("responseConsumptionController");
                throw 0S4.createAndThrow();
            }
            c4720MaY.A02();
            C4720MaY c4720MaY2 = this.A05;
            if (c4720MaY2 == null) {
                csz.A0x("responseConsumptionController");
                throw 0S4.createAndThrow();
            }
            c4720MaY2.A01();
        }
        05s.A08(-1149861025, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onResume() throws 0S4 {
        int iA02 = 05s.A02(-899756377);
        super/*androidx.fragment.app.Fragment*/.onResume();
        C4720MaY c4720MaY = this.A05;
        if (c4720MaY == null) {
            csz.A0x("responseConsumptionController");
            throw 0S4.createAndThrow();
        }
        if (!c4720MaY.A0J) {
            C5089Mgo c5089Mgo = this.A0C;
            if (c5089Mgo == null) {
                csz.A0x("consumptionViewController");
                throw 0S4.createAndThrow();
            }
            c5089Mgo.A02(c5089Mgo.A01, 16);
        }
        05s.A08(-1921994596, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX WARN: Code duplicated, block: B:42:0x0115  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:46:0x0177  */
    /* JADX WARN: Code duplicated, block: B:47:0x017c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0180  */
    /* JADX WARN: Code duplicated, block: B:51:0x0184  */
    /* JADX WARN: Code duplicated, block: B:52:0x0189  */
    /* JADX WARN: Code duplicated, block: B:54:0x0196  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        C4720MaY c4720MaY;
        Context context;
        4nJ r3;
        LithoView lithoView;
        FrameLayout frameLayout;
        GDF gdf;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        this.A09 = 2C2.A00(view);
        Context contextA02 = HqA.A02(this, 247511);
        FbUserSession fbUserSession2 = this.A00;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
        } else {
            5KX r9 = this.A09;
            if (r9 == null) {
                csz.A0x("contentViewManager");
            } else {
                NotePromptResponse notePromptResponse = this.A03;
                if (notePromptResponse == null) {
                    csz.A0x("response");
                } else {
                    GDF gdf2 = this.A04;
                    if (gdf2 == null) {
                        csz.A0x("consumptionViewDataModel");
                    } else {
                        InputMethodManager inputMethodManager = this.A06;
                        if (inputMethodManager == null) {
                            AbstractC1600L6t.A1G();
                        } else {
                            C5089Mgo c5089Mgo = this.A0C;
                            if (c5089Mgo == null) {
                                csz.A0x("consumptionViewController");
                            } else {
                                LithoView lithoView2 = this.A0A;
                                MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = this.A0B;
                                LinearLayout linearLayout = this.A08;
                                FrameLayout frameLayout2 = this.A07;
                                C4720MaY c4720MaY2 = new C4720MaY();
                                c4720MaY2.A00 = contextA02;
                                c4720MaY2.A06 = fbUserSession2;
                                c4720MaY2.A05 = this;
                                c4720MaY2.A07 = r9;
                                c4720MaY2.A0C = notePromptResponse;
                                c4720MaY2.A0D = gdf2;
                                c4720MaY2.A01 = view;
                                c4720MaY2.A02 = inputMethodManager;
                                c4720MaY2.A0E = c5089Mgo;
                                c4720MaY2.A0A = lithoView2;
                                c4720MaY2.A0B = montageViewerReactionsOverlayView;
                                c4720MaY2.A04 = linearLayout;
                                c4720MaY2.A03 = frameLayout2;
                                c4720MaY2.A0I = C1617L7k.A02(0Rv.A0C, c4720MaY2, 149);
                                c4720MaY2.A09 = 19H.A00(180265);
                                c4720MaY2.A08 = 19H.A00(82143);
                                c4720MaY2.A0H = new C5846MwV(c4720MaY2, 1);
                                C5814Mvy c5814Mvy = new C5814Mvy(c4720MaY2, 2);
                                c4720MaY2.A0F = c5814Mvy;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A05 = c4720MaY2;
                                LithoView lithoView3 = this.A01;
                                if (lithoView3 == null) {
                                    c4720MaY = this.A05;
                                    if (c4720MaY == null) {
                                        csz.A0x("responseConsumptionController");
                                    } else {
                                        190.A03(100076);
                                        context = c4720MaY.A00;
                                        r3 = new 4nJ(context);
                                        lithoView = c4720MaY.A0A;
                                        if (lithoView != null) {
                                            throw 001.A0Q("Required value was null.");
                                        }
                                        frameLayout = c4720MaY.A03;
                                        if (frameLayout != null) {
                                            throw 001.A0Q("Required value was null.");
                                        }
                                        Ho9 ho9 = c4720MaY.A0H;
                                        FbUserSession fbUserSession3 = c4720MaY.A06;
                                        H8a h8aA00 = H9v.A00(context, frameLayout, fbUserSession3, lithoView, ho9, r3);
                                        c4720MaY.A0G = h8aA00;
                                        Fragment fragment = c4720MaY.A05;
                                        GDF gdf3 = c4720MaY.A0D;
                                        Context context2 = gdf3.A01;
                                        NavigationTrigger navigationTrigger = gdf3.A06;
                                        User user = gdf3.A08;
                                        boolean z = gdf3.A0C;
                                        ThreadKey threadKey2 = gdf3.A05;
                                        2qm r26 = gdf3.A00();
                                        boolean z2 = gdf3.A0B;
                                        int i = gdf3.A00;
                                        H8a.A00(fragment, (Note) null, c4720MaY.A0C, new C2486Lcu(context2, gdf3.A02, gdf3.A03, gdf3.A04, fbUserSession3, threadKey2, navigationTrigger, r26, user, null, i, z, z2), (C4643MXr) null, h8aA00, false);
                                        gdf = this.A04;
                                        if (gdf == null) {
                                            csz.A0x("consumptionViewDataModel");
                                        } else {
                                            threadKey = gdf.A05;
                                            if (threadKey != null) {
                                                return;
                                            }
                                            fbUserSession = this.A00;
                                            if (fbUserSession == null) {
                                                new P9N(fbUserSession, requireContext()).A00(threadKey);
                                                return;
                                            }
                                            csz.A0x("fbUserSession");
                                        }
                                    }
                                } else {
                                    FbUserSession fbUserSession4 = this.A00;
                                    if (fbUserSession4 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        MigColorScheme migColorScheme = this.A02;
                                        if (migColorScheme == null) {
                                            Fv3.A1B();
                                        } else {
                                            NotePromptResponse notePromptResponse2 = this.A03;
                                            if (notePromptResponse2 == null) {
                                                csz.A0x("response");
                                            } else {
                                                GDF gdf4 = this.A04;
                                                if (gdf4 == null) {
                                                    csz.A0x("consumptionViewDataModel");
                                                } else {
                                                    csz.A0h(c5814Mvy);
                                                    C2940Ll2 c2940Ll2 = new C2940Ll2();
                                                    c2940Ll2.A00 = fbUserSession4;
                                                    c2940Ll2.A01 = migColorScheme;
                                                    c2940Ll2.A02 = notePromptResponse2;
                                                    c2940Ll2.A03 = gdf4;
                                                    c2940Ll2.A04 = c5814Mvy;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    lithoView3.A12(c2940Ll2);
                                                    c4720MaY = this.A05;
                                                    if (c4720MaY == null) {
                                                        csz.A0x("responseConsumptionController");
                                                    } else {
                                                        190.A03(100076);
                                                        context = c4720MaY.A00;
                                                        r3 = new 4nJ(context);
                                                        lithoView = c4720MaY.A0A;
                                                        if (lithoView != null) {
                                                            throw 001.A0Q("Required value was null.");
                                                        }
                                                        frameLayout = c4720MaY.A03;
                                                        if (frameLayout != null) {
                                                            throw 001.A0Q("Required value was null.");
                                                        }
                                                        Ho9 ho10 = c4720MaY.A0H;
                                                        FbUserSession fbUserSession5 = c4720MaY.A06;
                                                        H8a h8aA01 = H9v.A00(context, frameLayout, fbUserSession5, lithoView, ho10, r3);
                                                        c4720MaY.A0G = h8aA01;
                                                        Fragment fragment2 = c4720MaY.A05;
                                                        GDF gdf5 = c4720MaY.A0D;
                                                        Context context3 = gdf5.A01;
                                                        NavigationTrigger navigationTrigger2 = gdf5.A06;
                                                        User user2 = gdf5.A08;
                                                        boolean z3 = gdf5.A0C;
                                                        ThreadKey threadKey3 = gdf5.A05;
                                                        2qm r27 = gdf5.A00();
                                                        boolean z4 = gdf5.A0B;
                                                        int i2 = gdf5.A00;
                                                        H8a.A00(fragment2, (Note) null, c4720MaY.A0C, new C2486Lcu(context3, gdf5.A02, gdf5.A03, gdf5.A04, fbUserSession5, threadKey3, navigationTrigger2, r27, user2, null, i2, z3, z4), (C4643MXr) null, h8aA01, false);
                                                        gdf = this.A04;
                                                        if (gdf == null) {
                                                            csz.A0x("consumptionViewDataModel");
                                                        } else {
                                                            threadKey = gdf.A05;
                                                            if (threadKey != null) {
                                                                return;
                                                            }
                                                            fbUserSession = this.A00;
                                                            if (fbUserSession == null) {
                                                                new P9N(fbUserSession, requireContext()).A00(threadKey);
                                                                return;
                                                            }
                                                            csz.A0x("fbUserSession");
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
            }
        }
        throw 0S4.createAndThrow();
    }
}
