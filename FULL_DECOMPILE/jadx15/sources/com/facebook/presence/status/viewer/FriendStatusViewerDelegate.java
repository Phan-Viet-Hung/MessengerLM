package com.facebook.presence.status.viewer;

import X.000;
import X.001;
import X.04M;
import X.09Y;
import X.0Hq;
import X.0I6;
import X.0OO;
import X.0OP;
import X.0Rv;
import X.0S4;
import X.0V3;
import X.0YG;
import X.0ry;
import X.18k;
import X.18l;
import X.18m;
import X.18w;
import X.190;
import X.19I;
import X.1B2;
import X.1DJ;
import X.1G9;
import X.1HI;
import X.1KD;
import X.1ON;
import X.1WZ;
import X.2OW;
import X.2bM;
import X.2bQ;
import X.2lG;
import X.2qm;
import X.3Bc;
import X.4HW;
import X.4ax;
import X.4bA;
import X.4nJ;
import X.4te;
import X.5Bx;
import X.5qS;
import X.5zX;
import X.6Eb;
import X.7Bs;
import X.8eU;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.AbstractC4930Me0;
import X.AbstractC4931Me1;
import X.AlO;
import X.C1664L9f;
import X.C1677L9t;
import X.C2407LbU;
import X.C2424Lbl;
import X.C2447LcE;
import X.C2451LcI;
import X.C2486Lcu;
import X.C3192Lp6;
import X.C4643MXr;
import X.C5027Mfe;
import X.C5075MgX;
import X.C5089Mgo;
import X.C5196MjY;
import X.C5326MmW;
import X.C5814Mvy;
import X.C5817Mw1;
import X.C5847MwW;
import X.C5986Myn;
import X.C6437NGf;
import X.C6559NMh;
import X.C6571NMt;
import X.C6611NOi;
import X.Dhm;
import X.EnumC4238MHn;
import X.Fuk;
import X.Fv3;
import X.Fv4;
import X.Fv5;
import X.Fv7;
import X.Fv9;
import X.GDF;
import X.GR1;
import X.Gq9;
import X.H8a;
import X.H9v;
import X.HOp;
import X.Ho9;
import X.HqA;
import X.HqC;
import X.InterfaceC6741NTj;
import X.JcP;
import X.L7F;
import X.L7H;
import X.L82;
import X.LCD;
import X.LcU;
import X.Ld3;
import X.M1J;
import X.M1K;
import X.M1L;
import X.M1M;
import X.M1N;
import X.M1O;
import X.M1P;
import X.M1Q;
import X.M1R;
import X.M1S;
import X.M1T;
import X.M1U;
import X.MDB;
import X.MIS;
import X.MIT;
import X.MKI;
import X.MM2;
import X.MS4;
import X.MSF;
import X.NIC;
import X.NIU;
import X.NIY;
import X.NKM;
import X.RunnableC6271N8y;
import X.UAF;
import X.Uis;
import X.ViewTreeObserverOnGlobalLayoutListenerC5460MqF;
import X.csz;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.ui.consumption.NoteViewerActionSheetFragment;
import com.facebook.presence.status.creation.closefriends.api.CloseFriendsConsumptionHelper;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FriendStatusViewerDelegate implements InterfaceC6741NTj {
    public float A00;
    public ViewTreeObserver.OnGlobalLayoutListener A01;
    public InputMethodManager A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public FbUserSession A05;
    public 19I A06;
    public LithoView A07;
    public LithoView A08;
    public LithoView A09;
    public 1ON A0A;
    public MontageBucketPreview A0B;
    public MontageViewerReactionsOverlayView A0C;
    public Note A0D;
    public 4ax A0E;
    public GDF A0F;
    public NoteViewerDataModel A0G;
    public C5075MgX A0H;
    public MM2 A0I;
    public C5326MmW A0J;
    public C5817Mw1 A0K;
    public StatusViewerBottomSheetFragment A0L;
    public C2451LcI A0M;
    public StatusViewerViewModel A0N;
    public H8a A0O;
    public C5814Mvy A0P;
    public 4nJ A0Q;
    public Float A0R;
    public String A0S;
    public List A0T;
    public Map A0U;
    public Set A0V;
    public Set A0W;
    public 0V3 A0X;
    public 0V3 A0Y;
    public 0V3 A0Z;
    public 0V3 A0a;
    public Function1 A0b;
    public Function1 A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public MigColorScheme A0j;
    public C5027Mfe A0k;
    public C5089Mgo A0l;
    public String A0m;
    public boolean A0n;
    public boolean A0o;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final C2407LbU A00(FriendStatusViewerDelegate friendStatusViewerDelegate, Integer num, String str) throws 0S4 {
        StatusViewerViewModel statusViewerViewModel = friendStatusViewerDelegate.A0N;
        if (statusViewerViewModel == null) {
            csz.A0x("statusViewerViewModel");
            throw 0S4.createAndThrow();
        }
        C2447LcE c2447LcE = (C2447LcE) statusViewerViewModel.A0Q.getValue();
        if (c2447LcE != null) {
            return MSF.A00(c2447LcE, num, str);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final C2486Lcu A01(FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
        } else {
            GDF gdf = friendStatusViewerDelegate.A0F;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final C3192Lp6 A02(FriendStatusViewerDelegate friendStatusViewerDelegate, float f) throws 0S4 {
        NIY niyA13;
        friendStatusViewerDelegate.A0R = Float.valueOf(f);
        2OW r2 = AbstractC1602L6v.A0m();
        FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
        C6559NMh c6559NMhA02 = null;
        if (fbUserSession == null) {
            csz.A0x("userSession");
        } else {
            boolean zA1Y = r2.A08(fbUserSession) ? 18k.A1Y(1B2.A06(), 72342522182577614L) : false;
            GDF gdf = friendStatusViewerDelegate.A0F;
            if (gdf == null) {
                csz.A0x("consumptionViewDataModel");
            } else {
                Context context = gdf.A01;
                float fA00 = ((((7Bs.A0D(context).heightPixels / 18m.A00(context)) * 0.6f) - 24.0f) - 68.0f) - 80.0f;
                if (fA00 < 0.0f) {
                    fA00 = 0.0f;
                }
                FbUserSession fbUserSession2 = friendStatusViewerDelegate.A05;
                if (fbUserSession2 == null) {
                    csz.A0x("userSession");
                } else {
                    MigColorScheme migColorScheme = friendStatusViewerDelegate.A0j;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                    } else {
                        GDF gdf2 = friendStatusViewerDelegate.A0F;
                        if (gdf2 == null) {
                            csz.A0x("consumptionViewDataModel");
                        } else {
                            User user = gdf2.A08;
                            Note note = friendStatusViewerDelegate.A0D;
                            if (note == null) {
                                AbstractC1600L6t.A19();
                            } else {
                                Float fValueOf = Float.valueOf(fA00);
                                MontageBucketPreview montageBucketPreview = friendStatusViewerDelegate.A0B;
                                csz.A0o(user);
                                Ld3 ld3 = new Ld3(montageBucketPreview, C5196MjY.A00(fbUserSession2, note, fValueOf), user, note.A0E, note.A0U);
                                StatusViewerViewModel statusViewerViewModel = friendStatusViewerDelegate.A0N;
                                if (statusViewerViewModel != null) {
                                    Fuk fuk = statusViewerViewModel.A0Q;
                                    String str = friendStatusViewerDelegate.A0m;
                                    NIY niyA14 = AbstractC1600L6t.A13(friendStatusViewerDelegate, 26);
                                    NIY niyA15 = AbstractC1600L6t.A13(friendStatusViewerDelegate, 27);
                                    boolean z = statusViewerViewModel.A0C;
                                    NIU niuA14 = AbstractC1600L6t.A14(friendStatusViewerDelegate, 59);
                                    NIU niuA15 = AbstractC1600L6t.A14(friendStatusViewerDelegate, 60);
                                    NIY niyA16 = AbstractC1600L6t.A13(friendStatusViewerDelegate, 28);
                                    NKM nkm = new NKM(friendStatusViewerDelegate, 4);
                                    if (zA1Y) {
                                        niyA13 = AbstractC1600L6t.A13(friendStatusViewerDelegate, 29);
                                        c6559NMhA02 = C6559NMh.A02(friendStatusViewerDelegate, 146);
                                    } else {
                                        niyA13 = null;
                                    }
                                    C5326MmW c5326MmW = friendStatusViewerDelegate.A0J;
                                    boolean zA1a = 18m.A1a(friendStatusViewerDelegate.A0Z);
                                    boolean zA1a2 = 18m.A1a(friendStatusViewerDelegate.A0a);
                                    MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) friendStatusViewerDelegate.A0Y.getValue();
                                    boolean z2 = friendStatusViewerDelegate.A0o;
                                    NIU niuA16 = AbstractC1600L6t.A14(friendStatusViewerDelegate, 61);
                                    NIU niuA17 = AbstractC1600L6t.A14(friendStatusViewerDelegate, 58);
                                    L7H l7hA02 = L7H.A02(friendStatusViewerDelegate, 49);
                                    C6611NOi c6611NOiA03 = C6611NOi.A03(friendStatusViewerDelegate, 99);
                                    C3192Lp6 c3192Lp6 = new C3192Lp6();
                                    c3192Lp6.A01 = fbUserSession2;
                                    c3192Lp6.A03 = migColorScheme;
                                    c3192Lp6.A06 = user;
                                    c3192Lp6.A05 = ld3;
                                    c3192Lp6.A0K = fuk;
                                    c3192Lp6.A07 = str;
                                    c3192Lp6.A0I = l7hA02;
                                    c3192Lp6.A0D = niyA14;
                                    c3192Lp6.A0H = niyA15;
                                    c3192Lp6.A00 = f;
                                    c3192Lp6.A0M = z;
                                    c3192Lp6.A0C = niuA14;
                                    c3192Lp6.A0E = c6611NOiA03;
                                    c3192Lp6.A0A = niuA15;
                                    c3192Lp6.A0G = niyA16;
                                    c3192Lp6.A0J = nkm;
                                    c3192Lp6.A0F = niyA13;
                                    c3192Lp6.A09 = c6559NMhA02;
                                    c3192Lp6.A04 = c5326MmW;
                                    c3192Lp6.A0N = zA1a;
                                    c3192Lp6.A0L = z2;
                                    c3192Lp6.A0O = zA1a2;
                                    c3192Lp6.A02 = montageBucketPreview2;
                                    c3192Lp6.A08 = niuA16;
                                    c3192Lp6.A0B = niuA17;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return c3192Lp6;
                                }
                                csz.A0x("statusViewerViewModel");
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    private final void A03() {
        4ax r1;
        if (this.A0n || (r1 = this.A0E) == null) {
            return;
        }
        this.A0n = true;
        r1.A0E();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A04() throws 0S4 {
        C5027Mfe c5027Mfe = this.A0k;
        if (c5027Mfe == null || !c5027Mfe.A01) {
            return;
        }
        Note note = this.A0D;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        C5027Mfe.A00(note, c5027Mfe);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A05(2lG r22, 2bM r23, 2bQ r24, Note note, FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        4ax r10 = friendStatusViewerDelegate.A0E;
        if (r10 == null) {
            AbstractC1600L6t.A1C();
        } else {
            GDF gdf = friendStatusViewerDelegate.A0F;
            if (gdf == null) {
                csz.A0x("consumptionViewDataModel");
            } else {
                8eU r5 = gdf.A03;
                Integer num = 0Rv.A00;
                UAF uaf = gdf.A04;
                long j = note.A05;
                long jA0H = AbstractC1602L6v.A0H(gdf);
                long j2 = note.A07;
                GDF gdf2 = friendStatusViewerDelegate.A0F;
                if (gdf2 != null) {
                    2qm r9 = gdf2.A00();
                    boolean z = gdf2.A0B;
                    4ax.A05(r22, r5, r23, uaf, r24, r9, r10, A00(friendStatusViewerDelegate, null, String.valueOf(j)), num, (Long) null, gdf2.A00, j, jA0H, j2, false, z, false);
                    return;
                }
                csz.A0x("consumptionViewDataModel");
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A06(2lG r33, 2bM r34, 2bQ r35, Note note, FriendStatusViewerDelegate friendStatusViewerDelegate, Boolean bool, String str) throws 0S4 {
        4ax r13 = friendStatusViewerDelegate.A0E;
        if (r13 == null) {
            csz.A0x("notesLogger");
        } else {
            GDF gdf = friendStatusViewerDelegate.A0F;
            if (gdf == null) {
                csz.A0x("consumptionViewDataModel");
            } else {
                8eU r15 = gdf.A03;
                Integer num = 0Rv.A00;
                UAF uaf = gdf.A04;
                long j = note.A05;
                long jA0H = AbstractC1602L6v.A0H(gdf);
                long j2 = note.A07;
                GDF gdf2 = friendStatusViewerDelegate.A0F;
                if (gdf2 == null) {
                    csz.A0x("consumptionViewDataModel");
                } else {
                    ThreadKey threadKey = gdf2.A05;
                    long jA12 = threadKey != null ? threadKey.A12() : 0L;
                    4ax r6 = friendStatusViewerDelegate.A0E;
                    if (r6 == null) {
                        csz.A0x("notesLogger");
                    } else {
                        4bA r18 = r6.A0D(gdf2.A00(), false);
                        GDF gdf3 = friendStatusViewerDelegate.A0F;
                        if (gdf3 != null) {
                            r13.A0I(r33, r15, r34, uaf, r18, r35, A00(friendStatusViewerDelegate, null, String.valueOf(j)), bool, num, Long.valueOf(j), Long.valueOf(AbstractC1602L6v.A0H(gdf3)), str, gdf3.A00, jA0H, j2, jA12, false, gdf3.A0B);
                            return;
                        }
                        csz.A0x("consumptionViewDataModel");
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A07(MontageBucketPreview montageBucketPreview) throws 0S4 {
        Function1 function1;
        Function1 function2;
        C5326MmW c5326MmW = this.A0J;
        if (c5326MmW != null) {
            c5326MmW.A0C("open_profile_tap");
        }
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = this.A0L;
        MontageBucketPreview montageBucketPreviewA23 = statusViewerBottomSheetFragment != null ? statusViewerBottomSheetFragment.A23(montageBucketPreview) : null;
        C5326MmW c5326MmW2 = this.A0J;
        if (c5326MmW2 != null) {
            c5326MmW2.A0G("leading_visual_destination", montageBucketPreviewA23 != null ? "story" : 000.A00(343));
        }
        2bM r3 = 2bM.A0B;
        2bQ r2 = montageBucketPreviewA23 != null ? 2bQ.A19 : 2bQ.A16;
        2lG r1 = 2lG.A0J;
        Note note = this.A0D;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        A05(r1, r3, r2, note, this);
        C5326MmW c5326MmW3 = this.A0J;
        if (c5326MmW3 != null) {
            c5326MmW3.A07();
        }
        if (montageBucketPreviewA23 == null) {
            A0H(this, 0Rv.A0C);
            return;
        }
        if (!18m.A1a(this.A0a)) {
            StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = this.A0L;
            if (statusViewerBottomSheetFragment2 == null || (function1 = statusViewerBottomSheetFragment2.A06) == null) {
                return;
            }
            statusViewerBottomSheetFragment2.A25(new C1664L9f(montageBucketPreviewA23, function1, 60));
            return;
        }
        this.A0o = true;
        A04();
        LithoView lithoView = this.A07;
        if (lithoView != null) {
            lithoView.A12(A02(this, 1.0f));
        }
        A03();
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment3 = this.A0L;
        if (statusViewerBottomSheetFragment3 == null || (function2 = statusViewerBottomSheetFragment3.A06) == null) {
            return;
        }
        function2.invoke(montageBucketPreviewA23);
    }

    public static final void A08(Note note, C4643MXr c4643MXr, FriendStatusViewerDelegate friendStatusViewerDelegate, Ho9 ho9, String str, String str2) {
        Context context;
        C2486Lcu c2486LcuA01;
        ThreadKey threadKey;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment == null || (context = statusViewerBottomSheetFragment.getContext()) == null || (threadKey = (c2486LcuA01 = A01(friendStatusViewerDelegate)).A04) == null) {
            return;
        }
        190.A03(98787);
        FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
        if (fbUserSession == null) {
            csz.A0x("userSession");
            throw 0S4.createAndThrow();
        }
        HOp hOpA00 = HOp.A00(fbUserSession, threadKey, c2486LcuA01.A05, new C5986Myn(context, note, null, c2486LcuA01, c4643MXr, ho9, 0Rv.A00, "StatusViewerBottomSheetFragment", false, false), ImmutableList.of(new 4te(fbUserSession, context)));
        String strA0w = 4HW.A0w();
        AlO alO = new AlO();
        ((6Eb) alO).A08 = "";
        alO.A02 = str;
        ((6Eb) alO).A0A = strA0w;
        5qS r0 = new 5qS(alO);
        FbUserSession fbUserSession2 = friendStatusViewerDelegate.A05;
        if (fbUserSession2 == null) {
            csz.A0x("userSession");
            throw 0S4.createAndThrow();
        }
        hOpA00.FdH(fbUserSession2, (5zX) null, r0, str2, (String) null);
    }

    public static final void A09(Note note, StatusElementModel.StatusMusicElementModel statusMusicElementModel, FriendStatusViewerDelegate friendStatusViewerDelegate) {
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment != null) {
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            C6571NMt c6571NMtA02 = C6571NMt.A02(note, statusMusicElementModel, friendStatusViewerDelegate, 61);
            MusicReshareActionSheetFragment musicReshareActionSheetFragment = new MusicReshareActionSheetFragment();
            musicReshareActionSheetFragment.A00 = c6571NMtA02;
            0YG parentFragmentManager = statusViewerBottomSheetFragment.getParentFragmentManager();
            if (parentFragmentManager.A1W() || parentFragmentManager.A0B || parentFragmentManager.A0a("MusicReshareActionSheetFragment") != null) {
                return;
            }
            musicReshareActionSheetFragment.A1L(parentFragmentManager, "MusicReshareActionSheetFragment");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0A(Note note, FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        C5326MmW c5326MmW = friendStatusViewerDelegate.A0J;
        if (c5326MmW != null) {
            c5326MmW.A0C("open_thread_avatar_tap");
        }
        A06(2lG.A0J, 2bM.A09, 2bQ.A0S, note, friendStatusViewerDelegate, null, null);
        A0H(friendStatusViewerDelegate, 0Rv.A01);
    }

    public static final void A0B(Note note, FriendStatusViewerDelegate friendStatusViewerDelegate, StatusViewerBottomSheetFragment statusViewerBottomSheetFragment) {
        Context contextA02 = HqA.A02(statusViewerBottomSheetFragment, 100076);
        4nJ r15 = friendStatusViewerDelegate.A0Q;
        if (r15 == null) {
            csz.A0x("composerContext");
            throw 0S4.createAndThrow();
        }
        LithoView lithoView = friendStatusViewerDelegate.A08;
        if (lithoView == null) {
            throw 001.A0Q("Required value was null.");
        }
        FrameLayout frameLayout = friendStatusViewerDelegate.A03;
        if (frameLayout == null) {
            throw 001.A0Q("Required value was null.");
        }
        C5847MwW c5847MwW = new C5847MwW(note, friendStatusViewerDelegate, false, true);
        FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
            throw 0S4.createAndThrow();
        }
        H8a h8aA00 = H9v.A00(contextA02, frameLayout, fbUserSession, lithoView, c5847MwW, r15);
        friendStatusViewerDelegate.A0O = h8aA00;
        H8a.A00(statusViewerBottomSheetFragment, note, (NotePromptResponse) null, A01(friendStatusViewerDelegate), (C4643MXr) null, h8aA00, false);
        friendStatusViewerDelegate.A0S = AbstractC1600L6t.A10(note);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0C(Note note, FriendStatusViewerDelegate friendStatusViewerDelegate, StatusViewerBottomSheetFragment statusViewerBottomSheetFragment, User user) throws 0S4 {
        GDF gdf = friendStatusViewerDelegate.A0F;
        if (gdf == null) {
            csz.A0x("consumptionViewDataModel");
            throw 0S4.createAndThrow();
        }
        ThreadKey threadKey = gdf.A05;
        if (threadKey != null) {
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            NoteViewerActionSheetFragment.A03(gdf.A03, gdf.A04, threadKey, gdf.A00(), note, friendStatusViewerDelegate.A0P, user, gdf.A00, gdf.A0C, gdf.A0B).A25(statusViewerBottomSheetFragment.getParentFragmentManager());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0D(FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        View view;
        H8a h8a = friendStatusViewerDelegate.A0O;
        if (h8a != null) {
            h8a.A01();
        }
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment == null || (view = ((Fragment) statusViewerBottomSheetFragment).mView) == null) {
            return;
        }
        InputMethodManager inputMethodManager = friendStatusViewerDelegate.A02;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
            throw 0S4.createAndThrow();
        }
        Fv7.A19(view, inputMethodManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0E(FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        View view;
        if (friendStatusViewerDelegate.A0g) {
            friendStatusViewerDelegate.A0g = false;
            StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
            if (statusViewerBottomSheetFragment != null && (view = ((Fragment) statusViewerBottomSheetFragment).mView) != null) {
                InputMethodManager inputMethodManager = friendStatusViewerDelegate.A02;
                if (inputMethodManager == null) {
                    AbstractC1600L6t.A1G();
                    throw 0S4.createAndThrow();
                }
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = friendStatusViewerDelegate.A0L;
            if (statusViewerBottomSheetFragment2 != null) {
                Fv9.A0t(statusViewerBottomSheetFragment2);
            }
            StatusViewerBottomSheetFragment statusViewerBottomSheetFragment3 = friendStatusViewerDelegate.A0L;
            View view2 = statusViewerBottomSheetFragment3 != null ? ((Fragment) statusViewerBottomSheetFragment3).mView : null;
            AbstractC1604L6x.A0o(view2 instanceof ViewGroup ? view2 : null, -2);
            AbstractC1604L6x.A0o(friendStatusViewerDelegate.A04, -2);
            LinearLayout linearLayout = friendStatusViewerDelegate.A04;
            if (linearLayout != null) {
                linearLayout.setPadding(0, 0, 0, 0);
            }
            FrameLayout frameLayout = friendStatusViewerDelegate.A03;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public static final void A0F(FriendStatusViewerDelegate friendStatusViewerDelegate, StatusViewerBottomSheetFragment statusViewerBottomSheetFragment) {
        LithoView lithoView = friendStatusViewerDelegate.A09;
        if (lithoView != null) {
            Note note = friendStatusViewerDelegate.A0D;
            if (note != null) {
                boolean zA0J = A0J(note, friendStatusViewerDelegate);
                friendStatusViewerDelegate.A0d = zA0J;
                int i = 8;
                if (zA0J) {
                    MigColorScheme migColorScheme = friendStatusViewerDelegate.A0j;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                    } else {
                        FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
                        if (fbUserSession == null) {
                            AbstractC1600L6t.A1D();
                        } else {
                            LifecycleCoroutineScope lifecycleCoroutineScopeA09 = Fv4.A09(statusViewerBottomSheetFragment);
                            Note note2 = friendStatusViewerDelegate.A0D;
                            if (note2 == null) {
                                csz.A0x("note");
                            } else {
                                GDF gdf = friendStatusViewerDelegate.A0F;
                                if (gdf == null) {
                                    AbstractC1600L6t.A1H();
                                } else {
                                    C5817Mw1 c5817Mw1 = friendStatusViewerDelegate.A0K;
                                    L82 l82A01 = L82.A01(30);
                                    GR1 gr1 = new GR1();
                                    gr1.A02 = migColorScheme;
                                    gr1.A01 = fbUserSession;
                                    gr1.A00 = lifecycleCoroutineScopeA09;
                                    gr1.A03 = note2;
                                    gr1.A04 = gdf;
                                    gr1.A05 = c5817Mw1;
                                    gr1.A06 = l82A01;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView.A11(gr1);
                                    if (friendStatusViewerDelegate.A0h) {
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                }
                lithoView.setVisibility(i);
                return;
            }
            csz.A0x("note");
            throw 0S4.createAndThrow();
        }
    }

    public static final void A0G(FriendStatusViewerDelegate friendStatusViewerDelegate, MIT mit) {
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        Context context;
        View view;
        Function0 function0;
        if (mit instanceof M1R) {
            2bM r3 = 2bM.A0B;
            2bQ r2 = 2bQ.A07;
            2lG r1 = 2lG.A1M;
            Note note = friendStatusViewerDelegate.A0D;
            if (note == null) {
                csz.A0x("note");
            } else {
                A05(r1, r3, r2, note, friendStatusViewerDelegate);
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment2 == null) {
                    return;
                }
                Note note2 = friendStatusViewerDelegate.A0D;
                if (note2 == null) {
                    csz.A0x("note");
                } else {
                    GDF gdf = friendStatusViewerDelegate.A0F;
                    if (gdf != null) {
                        A0C(note2, friendStatusViewerDelegate, statusViewerBottomSheetFragment2, gdf.A08);
                        return;
                    }
                    AbstractC1600L6t.A1H();
                }
            }
        } else if (mit instanceof M1T) {
            C5326MmW c5326MmW = friendStatusViewerDelegate.A0J;
            if (c5326MmW != null) {
                c5326MmW.A0C("open_status_composer_tap");
            }
            2bM r4 = 2bM.A0B;
            2bQ r5 = 2bQ.A07;
            2lG r6 = 2lG.A0c;
            Note note3 = friendStatusViewerDelegate.A0D;
            if (note3 != null) {
                A05(r6, r4, r5, note3, friendStatusViewerDelegate);
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment3 = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment3 == null || (function0 = statusViewerBottomSheetFragment3.A04) == null) {
                    return;
                }
                statusViewerBottomSheetFragment3.A25(function0);
                return;
            }
            csz.A0x("note");
        } else {
            if (mit instanceof M1U) {
                friendStatusViewerDelegate.A07(null);
                return;
            }
            if (mit instanceof M1O) {
                friendStatusViewerDelegate.A07(((M1O) mit).A00);
                return;
            }
            if (mit instanceof M1S) {
                2bM r7 = 2bM.A0B;
                2bQ r8 = 2bQ.A16;
                2lG r9 = 2lG.A27;
                Note note4 = friendStatusViewerDelegate.A0D;
                if (note4 != null) {
                    A05(r9, r7, r8, note4, friendStatusViewerDelegate);
                    A0H(friendStatusViewerDelegate, 0Rv.A0C);
                    return;
                }
                csz.A0x("note");
            } else if (mit instanceof M1P) {
                Note note5 = friendStatusViewerDelegate.A0D;
                if (note5 != null) {
                    A0A(note5, friendStatusViewerDelegate);
                    return;
                }
                csz.A0x("note");
            } else if (mit instanceof M1Q) {
                FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
                if (fbUserSession == null) {
                    csz.A0x("userSession");
                } else {
                    AbstractC4931Me1.A01(EnumC4238MHn.CF_STAR_TAP, fbUserSession);
                    2bM r10 = 2bM.A0B;
                    2bQ r11 = 2bQ.A07;
                    Note note6 = friendStatusViewerDelegate.A0D;
                    if (note6 == null) {
                        csz.A0x("note");
                    } else {
                        A05(null, r10, r11, note6, friendStatusViewerDelegate);
                        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment4 = friendStatusViewerDelegate.A0L;
                        if (statusViewerBottomSheetFragment4 == null) {
                            return;
                        }
                        GDF gdf2 = friendStatusViewerDelegate.A0F;
                        if (gdf2 != null) {
                            1G9.A07(new NIC(statusViewerBottomSheetFragment4, gdf2.A08, friendStatusViewerDelegate, null, 32), Fv4.A09(statusViewerBottomSheetFragment4));
                            return;
                        }
                        AbstractC1600L6t.A1H();
                    }
                }
            } else if (mit instanceof M1M) {
                StatusElementModel.StatusGifElementModel statusGifElementModel = ((M1M) mit).A00;
                if (statusGifElementModel instanceof StatusElementModel.StatusPhotoElementModel) {
                    StatusViewerBottomSheetFragment statusViewerBottomSheetFragment5 = friendStatusViewerDelegate.A0L;
                    if (statusViewerBottomSheetFragment5 != null) {
                        AbstractC4930Me0.A00(statusViewerBottomSheetFragment5, statusGifElementModel);
                        return;
                    }
                    return;
                }
                if (statusGifElementModel instanceof StatusElementModel.StatusGifElementModel) {
                    StatusViewerBottomSheetFragment statusViewerBottomSheetFragment6 = friendStatusViewerDelegate.A0L;
                    if (statusViewerBottomSheetFragment6 != null) {
                        AbstractC4930Me0.A01(18l.A0E(statusViewerBottomSheetFragment6), MDB.GIF, statusGifElementModel.A05, null);
                        return;
                    }
                    return;
                }
                if (statusGifElementModel instanceof StatusElementModel.StatusActivityElementModel) {
                    String str = ((StatusElementModel.StatusActivityElementModel) statusGifElementModel).A07;
                    if (str == null) {
                        str = "";
                    }
                    if (str.length() > 0) {
                        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment7 = friendStatusViewerDelegate.A0L;
                        if (statusViewerBottomSheetFragment7 == null || (view = ((Fragment) statusViewerBottomSheetFragment7).mView) == null) {
                            return;
                        }
                        0OP r0 = 0OO.A00(view);
                        if (r0 != null && r0.A00.A0V(8)) {
                            A0D(friendStatusViewerDelegate);
                            return;
                        }
                        H8a h8a = friendStatusViewerDelegate.A0O;
                        if (h8a != null) {
                            h8a.A02();
                            return;
                        }
                        return;
                    }
                }
                if (!(statusGifElementModel instanceof StatusElementModel.StatusLocationElementModel) || (statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L) == null || (context = statusViewerBottomSheetFragment.getContext()) == null) {
                    return;
                }
                190.A03(98874);
                if (friendStatusViewerDelegate.A05 != null) {
                    if (18k.A1Y(1B2.A06(), 72342728328884307L)) {
                        MS4.A00(context, (StatusElementModel.StatusLocationElementModel) statusGifElementModel);
                        return;
                    }
                    return;
                }
                csz.A0x("userSession");
            } else {
                if (!(mit instanceof M1N)) {
                    throw 18k.A1A();
                }
                StatusElementModel.StatusMusicElementModel statusMusicElementModel = ((M1N) mit).A00;
                if (!(statusMusicElementModel instanceof StatusElementModel.StatusMusicElementModel)) {
                    return;
                }
                StatusElementModel.StatusMusicElementModel statusMusicElementModel2 = statusMusicElementModel;
                if (!statusMusicElementModel2.A0K) {
                    return;
                }
                Note note7 = friendStatusViewerDelegate.A0D;
                if (note7 != null) {
                    A09(note7, statusMusicElementModel2, friendStatusViewerDelegate);
                    return;
                }
                csz.A0x("note");
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void A0H(FriendStatusViewerDelegate friendStatusViewerDelegate, Integer num) throws 0S4 {
        Context context;
        C5326MmW c5326MmW;
        4ax r1;
        Uis uis;
        FbUserSession fbUserSession;
        GDF gdf;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment == null || (context = statusViewerBottomSheetFragment.getContext()) == null) {
            return;
        }
        18w r6 = 18w.A00(180827);
        if (num == 0Rv.A0C) {
            2OW r2 = AbstractC1602L6v.A0m();
            FbUserSession fbUserSession2 = friendStatusViewerDelegate.A05;
            if (fbUserSession2 == null) {
                AbstractC1600L6t.A1D();
            } else if (!r2.A08(fbUserSession2) || !18k.A1Y(1B2.A06(), 72342522182381003L)) {
                C5326MmW c5326MmW2 = friendStatusViewerDelegate.A0J;
                if (c5326MmW2 != null) {
                    c5326MmW2.A0C("open_thread_tap");
                }
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment2 != null) {
                    statusViewerBottomSheetFragment2.A1O();
                }
                Uis uis2 = (Uis) r6.get();
                FbUserSession fbUserSession3 = friendStatusViewerDelegate.A05;
                if (fbUserSession3 == null) {
                    csz.A0x("userSession");
                } else {
                    GDF gdf2 = friendStatusViewerDelegate.A0F;
                    if (gdf2 != null) {
                        uis2.A00(context, fbUserSession3, gdf2.A05, gdf2.A08, "StatusViewerBottomSheetFragment", (Function0) null, C6559NMh.A02(friendStatusViewerDelegate, 149));
                        return;
                    }
                    csz.A0x("consumptionViewDataModel");
                }
            } else {
                if (!friendStatusViewerDelegate.A0i) {
                    return;
                }
                friendStatusViewerDelegate.A0i = true;
                c5326MmW = friendStatusViewerDelegate.A0J;
                if (c5326MmW != null) {
                    c5326MmW.A0C("open_thread_tap");
                }
                r1 = friendStatusViewerDelegate.A0E;
                if (r1 == null) {
                    AbstractC1600L6t.A1C();
                } else if (friendStatusViewerDelegate.A05 == null) {
                    csz.A0x("userSession");
                } else {
                    r1.A0R((NoteTypeEnum) null, (Long) null);
                    uis = (Uis) r6.get();
                    fbUserSession = friendStatusViewerDelegate.A05;
                    if (fbUserSession == null) {
                        csz.A0x("userSession");
                    } else {
                        gdf = friendStatusViewerDelegate.A0F;
                        if (gdf == null) {
                            uis.A00(context, fbUserSession, gdf.A05, gdf.A08, "StatusViewerBottomSheetFragment", C6559NMh.A02(friendStatusViewerDelegate, 150), C6559NMh.A02(friendStatusViewerDelegate, 151));
                            return;
                        }
                        csz.A0x("consumptionViewDataModel");
                    }
                }
            }
        } else {
            if (!friendStatusViewerDelegate.A0i) {
                return;
            }
            friendStatusViewerDelegate.A0i = true;
            c5326MmW = friendStatusViewerDelegate.A0J;
            if (c5326MmW != null) {
                c5326MmW.A0C("open_thread_tap");
            }
            r1 = friendStatusViewerDelegate.A0E;
            if (r1 == null) {
                AbstractC1600L6t.A1C();
            } else if (friendStatusViewerDelegate.A05 == null) {
                csz.A0x("userSession");
            } else {
                r1.A0R((NoteTypeEnum) null, (Long) null);
                uis = (Uis) r6.get();
                fbUserSession = friendStatusViewerDelegate.A05;
                if (fbUserSession == null) {
                    csz.A0x("userSession");
                } else {
                    gdf = friendStatusViewerDelegate.A0F;
                    if (gdf == null) {
                        uis.A00(context, fbUserSession, gdf.A05, gdf.A08, "StatusViewerBottomSheetFragment", C6559NMh.A02(friendStatusViewerDelegate, 150), C6559NMh.A02(friendStatusViewerDelegate, 151));
                        return;
                    }
                    csz.A0x("consumptionViewDataModel");
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0I(FriendStatusViewerDelegate friendStatusViewerDelegate, List list) {
        ViewGroup viewGroup;
        LithoView lithoView;
        LinearLayout linearLayout = friendStatusViewerDelegate.A04;
        ViewParent parent = linearLayout != null ? linearLayout.getParent() : null;
        if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null || (lithoView = friendStatusViewerDelegate.A07) == null) {
            return;
        }
        float fA02 = AbstractC1602L6v.A02(viewGroup);
        List<LCD> list2 = friendStatusViewerDelegate.A0T;
        for (LCD lcd : list2) {
            lcd.A01 = null;
            AnimatorSet animatorSet = lcd.A00;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            lcd.A00 = null;
            Dhm.A0x(lcd);
        }
        list2.clear();
        int[] iArr = new int[2];
        viewGroup.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        lithoView.getLocationInWindow(iArr2);
        float f = (iArr2[1] - iArr[1]) + (56.0f * fA02);
        float f2 = ((300.0f * fA02) / 2.0f) + f;
        float fA03 = AbstractC1600L6t.A02(lithoView) / 2.0f;
        if (lithoView.getWidth() != 0) {
            float f3 = f2 - (50.0f * fA02);
            float f4 = -((f3 - f) + (10.0f * fA02));
            float f5 = 30.0f * fA02;
            int i = (int) f5;
            float f6 = 24.0f * fA02;
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = i2 + 1;
                String strA0n = 001.A0n(it);
                csz.A0q(strA0n, 0);
                if (strA0n.length() != 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                    csz.A0a(bitmapCreateBitmap);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(f6);
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    float f7 = i / 2.0f;
                    canvas.drawText(strA0n, f7, f7 - ((textPaint.descent() + textPaint.ascent()) / 2.0f), textPaint);
                    LCD lcd2 = new LCD(18l.A08(viewGroup));
                    lcd2.setImageBitmap(bitmapCreateBitmap);
                    lcd2.setScaleX(0.0f);
                    lcd2.setScaleY(0.0f);
                    viewGroup.addView(lcd2, 0, new ViewGroup.LayoutParams(-2, -2));
                    list2.add(lcd2);
                    long j = i2 * 500;
                    1KD r3 = 1KD.A01;
                    float fA04 = (((r3.A02() * f5) * 2.0f) - f5) + fA03;
                    C1664L9f c1664L9fA03 = C1664L9f.A03(lcd2, friendStatusViewerDelegate, 58);
                    AnimatorSet animatorSet2 = lcd2.A00;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    lcd2.A01 = c1664L9fA03;
                    float f8 = fA02 * 100.0f;
                    float fA05 = (((r3.A02() * f8) * 2.0f) + fA04) - f8;
                    lcd2.setX(fA04);
                    lcd2.setY(f3);
                    ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], f3, f4 + f3, 1);
                    valueAnimatorA09.setDuration(3000L);
                    AbstractC1601L6u.A1B(valueAnimatorA09);
                    L7F.A01(valueAnimatorA09, lcd2, 39);
                    ValueAnimator valueAnimatorA010 = AbstractC1601L6u.A09(new float[2], fA04, fA05, 1);
                    valueAnimatorA010.setDuration(3000L);
                    AbstractC1601L6u.A1B(valueAnimatorA010);
                    L7F.A01(valueAnimatorA010, lcd2, 38);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-30.0f, 30.0f);
                    valueAnimatorOfFloat.setDuration(800L);
                    valueAnimatorOfFloat.setRepeatCount(3);
                    valueAnimatorOfFloat.setRepeatMode(2);
                    valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                    L7F.A01(valueAnimatorOfFloat, lcd2, 36);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat2.setDuration(3000L);
                    L7F.A01(valueAnimatorOfFloat2, lcd2, 37);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat3.setDuration(3000L);
                    L7F.A01(valueAnimatorOfFloat3, lcd2, 35);
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.playTogether(valueAnimatorA09, valueAnimatorA010, valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                    animatorSet3.setStartDelay(j);
                    C1677L9t.A00(animatorSet3, lcd2, 10);
                    0Hq.A00(animatorSet3);
                    lcd2.A00 = animatorSet3;
                }
                i2 = i3;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:24:0x0044 A[RETURN] */
    public static final boolean A0J(Note note, FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        csz.A0q(note, 0);
        if (!18m.A1a(friendStatusViewerDelegate.A0X)) {
            List list = note.A0R;
            if (list != null) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (!(it.next() instanceof StatusElementModel.StatusEmojiElementModel) && (i = i + 1) < 0) {
                            3Bc.A0K();
                            throw 0S4.createAndThrow();
                        }
                    }
                    if (i <= 1) {
                        return true;
                    }
                    return false;
                }
            } else if (note.A0B == NoteTypeEnum.A04) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final boolean A0K(FriendStatusViewerDelegate friendStatusViewerDelegate) throws 0S4 {
        2OW r3 = AbstractC1602L6v.A0m();
        FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
            throw 0S4.createAndThrow();
        }
        Object objA0y = AbstractC1600L6t.A0y();
        csz.A0o(objA0y);
        return objA0y == 0ry.A09 && r3.A08(fbUserSession) && 18k.A1Y(1B2.A06(), 72342522188082699L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3 A[PHI: r7
      0x00b3: PHI (r7v3 X.MIS) = (r7v1 X.MIS), (r7v4 X.MIS), (r7v5 X.MIS) binds: [B:53:0x00d3, B:51:0x00c2, B:47:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    public final Object A0L(User user, 5Bx r16) throws 0S4 {
        C6437NGf c6437NGfA00;
        String strA00;
        LcU lcU;
        0I6 r0;
        String strA18;
        String strA05;
        MIS m1k;
        FbUserSession fbUserSession;
        boolean zA00;
        C2424Lbl c2424Lbl;
        if (r16 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r16;
            if (c6437NGfA00.$t == 7) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r16, 7);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r16, 7);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r16, 7);
        }
        Object objBHX = c6437NGfA00.A04;
        1HI r7 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objBHX);
            Name name = user.A0b;
            strA00 = name.firstName;
            if (strA00 == null) {
                strA00 = name.A00();
            }
            try {
                CloseFriendsConsumptionHelper closeFriendsConsumptionHelper = (CloseFriendsConsumptionHelper) 190.A03(165538);
                try {
                    FbUserSession fbUserSession2 = this.A05;
                    if (fbUserSession2 == null) {
                        csz.A0x("userSession");
                        throw 0S4.createAndThrow();
                    }
                    try {
                        c6437NGfA00.A01 = user;
                        c6437NGfA00.A02 = strA00;
                        c6437NGfA00.A03 = null;
                        c6437NGfA00.A00 = 1;
                        objBHX = closeFriendsConsumptionHelper.BHX(fbUserSession2, c6437NGfA00);
                        if (objBHX == r7) {
                            return r7;
                        }
                    } catch (Exception e) {
                        e = e;
                        if (!(e instanceof CancellationException)) {
                            r0.report();
                        }
                        lcU = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                String str = user.A18;
                csz.A0a(str);
                strA18 = HqC.A18(user);
                csz.A0p(strA00);
                strA05 = user.A05();
                if (lcU != null || (c2424Lbl = lcU.A00) == null) {
                    m1k = new M1K(strA18, strA00, strA05);
                    if (lcU == null) {
                        fbUserSession = this.A05;
                        if (fbUserSession == null) {
                            csz.A0x("userSession");
                            throw 0S4.createAndThrow();
                        }
                        zA00 = CloseFriendsConsumptionHelper.A00(fbUserSession);
                    }
                    MKI mki = new MKI();
                    mki.A00 = m1k;
                    mki.A01 = zA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mki;
                }
                m1k = c2424Lbl.A03.contains(str) ? new M1J(strA18, strA00, strA05) : new M1L(strA18, strA00, strA05, c2424Lbl.A01, c2424Lbl.A02, c2424Lbl.A00);
                zA00 = lcU.A01;
                MKI mki2 = new MKI();
                mki2.A00 = m1k;
                mki2.A01 = zA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mki2;
            } catch (Exception unused) {
                String strA01 = name.A00();
                csz.A0a(strA01);
                csz.A0p(strA00);
                M1K m1k2 = new M1K(strA01, strA00, user.A05());
                FbUserSession fbUserSession3 = this.A05;
                if (fbUserSession3 == null) {
                    csz.A0x("userSession");
                    throw 0S4.createAndThrow();
                }
                boolean zA01 = CloseFriendsConsumptionHelper.A00(fbUserSession3);
                MKI mki3 = new MKI();
                mki3.A00 = m1k2;
                mki3.A01 = zA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mki3;
            }
            if (!(e instanceof CancellationException) && (r0 = AbstractC1602L6v.A0W(this.A06).A01("status_cf_audience_fetch_failed", "FriendStatusViewerDelegate", (String) null, (String) null)) != null) {
                r0.report();
            }
            lcU = null;
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            strA00 = (String) c6437NGfA00.A02;
            user = (User) c6437NGfA00.A01;
            try {
                04M.A01(objBHX);
            } catch (Exception e3) {
                e = e3;
                if (!(e instanceof CancellationException)) {
                    r0.report();
                }
                lcU = null;
            }
        }
        lcU = (LcU) objBHX;
        String str2 = user.A18;
        csz.A0a(str2);
        strA18 = HqC.A18(user);
        csz.A0p(strA00);
        strA05 = user.A05();
        if (lcU != null) {
            m1k = new M1K(strA18, strA00, strA05);
            if (lcU == null) {
                fbUserSession = this.A05;
                if (fbUserSession == null) {
                    csz.A0x("userSession");
                    throw 0S4.createAndThrow();
                }
                zA00 = CloseFriendsConsumptionHelper.A00(fbUserSession);
            } else {
                zA00 = lcU.A01;
            }
        } else {
            m1k = new M1K(strA18, strA00, strA05);
            if (lcU == null) {
                fbUserSession = this.A05;
                if (fbUserSession == null) {
                    csz.A0x("userSession");
                    throw 0S4.createAndThrow();
                }
                zA00 = CloseFriendsConsumptionHelper.A00(fbUserSession);
            } else {
                zA00 = lcU.A01;
            }
        }
        MKI mki4 = new MKI();
        mki4.A00 = m1k;
        mki4.A01 = zA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mki4;
    }

    public final boolean A0M() {
        View view;
        0OP r0;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = this.A0L;
        Boolean boolValueOf = null;
        if (statusViewerBottomSheetFragment != null && (view = ((Fragment) statusViewerBottomSheetFragment).mView) != null && (r0 = 0OO.A00(view)) != null) {
            boolValueOf = Boolean.valueOf(r0.A00.A0V(8));
        }
        boolean zBooleanValue = this.A0h;
        if (this.A0g) {
            return true;
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6741NTj
    public View Abs(Context context) throws 0S4 {
        View view;
        this.A0Q = new 4nJ(context);
        190.A03(115858);
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = this.A0L;
        Window window = null;
        if (statusViewerBottomSheetFragment != null) {
            view = ((Fragment) statusViewerBottomSheetFragment).mView;
            FragmentActivity activity = statusViewerBottomSheetFragment.getActivity();
            if (activity != null) {
                window = activity.getWindow();
            }
        } else {
            view = null;
        }
        this.A0l = new C5089Mgo(context, view, window, this.A0A);
        this.A02 = AbstractC1603L6w.A0B(context);
        C5089Mgo c5089Mgo = this.A0l;
        if (c5089Mgo == null) {
            csz.A0x("consumptionViewController");
            throw 0S4.createAndThrow();
        }
        LithoView lithoViewA01 = c5089Mgo.A01();
        this.A08 = lithoViewA01;
        return lithoViewA01;
    }

    @Override // X.InterfaceC6741NTj
    public LithoView AcB(Context context) {
        csz.A0q(context, 0);
        LithoView lithoViewA0G = Fv5.A0G(context);
        AbstractC1601L6u.A1J(lithoViewA0G, -1, 0);
        lithoViewA0G.A11(A02(this, 1.0f));
        this.A07 = lithoViewA0G;
        return lithoViewA0G;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6741NTj
    public void Adq(Context context) throws 0S4 {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setVisibility(8);
        this.A03 = frameLayout;
        MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = new MontageViewerReactionsOverlayView(context, (AttributeSet) null, 0);
        18l.A11(montageViewerReactionsOverlayView, -1);
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
            throw 0S4.createAndThrow();
        }
        montageViewerReactionsOverlayView.A01 = fbUserSession;
        this.A0C = montageViewerReactionsOverlayView;
    }

    @Override // X.InterfaceC6741NTj
    public boolean CtR() {
        return !this.A0g;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6741NTj
    public void Ds6(FbUserSession fbUserSession, MontageBucketPreview montageBucketPreview, MigColorScheme migColorScheme, Note note, GDF gdf, C5326MmW c5326MmW, StatusViewerViewModel statusViewerViewModel, User user) throws 0S4 {
        csz.A0q(migColorScheme, 1);
        csz.A0i(statusViewerViewModel);
        this.A0W.clear();
        this.A05 = fbUserSession;
        this.A0j = migColorScheme;
        this.A0D = note;
        long j = note.A05;
        this.A0m = String.valueOf(j);
        this.A0F = gdf;
        this.A0N = statusViewerViewModel;
        this.A0M = null;
        this.A0S = null;
        this.A0B = montageBucketPreview;
        this.A0J = c5326MmW;
        190.A03(247522);
        this.A0k = new C5027Mfe(note);
        4ax r4 = (4ax) 1DJ.A06(fbUserSession, 131103);
        this.A0E = r4;
        if (r4 == null) {
            AbstractC1600L6t.A1C();
            throw 0S4.createAndThrow();
        }
        4ax.A09(JcP.A00(gdf.A03), note.A0B, r4, Long.valueOf(j), 2, false, true);
        if (c5326MmW != null) {
            c5326MmW.A0C("delegate_initialized");
        }
    }

    @Override // X.InterfaceC6741NTj
    public void EYx() {
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        Dialog dialogA1B;
        Window window;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        this.A0i = false;
        this.A0V.clear();
        this.A0f = false;
        this.A0U.clear();
        A03();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.A01;
        if (onGlobalLayoutListener != null && (statusViewerBottomSheetFragment = this.A0L) != null && (dialogA1B = statusViewerBottomSheetFragment.A1B()) != null && (window = dialogA1B.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        this.A01 = null;
        this.A00 = 0.0f;
        this.A0h = false;
        this.A0g = false;
        this.A0S = null;
        this.A0d = false;
        List<LCD> list = this.A0T;
        for (LCD lcd : list) {
            lcd.A01 = null;
            AnimatorSet animatorSet = lcd.A00;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            lcd.A00 = null;
            Dhm.A0x(lcd);
        }
        list.clear();
        this.A07 = null;
        this.A08 = null;
        this.A03 = null;
        this.A04 = null;
        this.A09 = null;
        this.A0L = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6741NTj
    public void F8c() throws 0S4 {
        if (this.A0o) {
            this.A0o = false;
            A04();
            LithoView lithoView = this.A07;
            if (lithoView != null) {
                lithoView.A12(A02(this, 1.0f));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    @Override // X.InterfaceC6741NTj
    public void FGO(StatusViewerBottomSheetFragment statusViewerBottomSheetFragment) throws 0S4 {
        C5326MmW c5326MmW;
        String str;
        String str2;
        Note note;
        2OW r4;
        FbUserSession fbUserSession;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2;
        FbUserSession fbUserSession2;
        Window window;
        Dialog dialogA1B;
        Window window2;
        View decorView;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment3;
        if (statusViewerBottomSheetFragment.isAdded()) {
            FragmentActivity activity = statusViewerBottomSheetFragment.getActivity();
            Context context = statusViewerBottomSheetFragment.getContext();
            if (activity != null) {
                if (!09Y.A01(activity)) {
                    c5326MmW = this.A0J;
                    if (c5326MmW == null) {
                        return;
                    }
                    str = "activity_invalid";
                    str2 = "Sheet activity is not valid";
                }
                this.A0L = statusViewerBottomSheetFragment;
                note = this.A0D;
                if (note == null) {
                    AbstractC1600L6t.A19();
                    throw 0S4.createAndThrow();
                }
                A0B(note, this, statusViewerBottomSheetFragment);
                r4 = AbstractC1602L6v.A0m();
                fbUserSession = this.A05;
                if (fbUserSession == null) {
                    csz.A0x("userSession");
                    throw 0S4.createAndThrow();
                }
                if (r4.A08(fbUserSession)) {
                    1G9.A07(new NIC(this, null, 31), Fv4.A09(statusViewerBottomSheetFragment3));
                }
                A0F(this, statusViewerBottomSheetFragment);
                statusViewerBottomSheetFragment2 = this.A0L;
                if (statusViewerBottomSheetFragment2 != null) {
                    ViewTreeObserverOnGlobalLayoutListenerC5460MqF viewTreeObserverOnGlobalLayoutListenerC5460MqF = new ViewTreeObserverOnGlobalLayoutListenerC5460MqF(decorView, this, 2);
                    this.A01 = viewTreeObserverOnGlobalLayoutListenerC5460MqF;
                    decorView.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC5460MqF);
                }
                fbUserSession2 = this.A05;
                if (fbUserSession2 == null) {
                    csz.A0x("userSession");
                    throw 0S4.createAndThrow();
                }
                if (r4.A08(fbUserSession2)) {
                    return;
                } else {
                    return;
                }
            }
            if (context == null || !1WZ.A00(context)) {
                c5326MmW = this.A0J;
                if (c5326MmW == null) {
                    return;
                }
                str = "activity_null";
                str2 = "Sheet activity is null";
            }
            this.A0L = statusViewerBottomSheetFragment;
            note = this.A0D;
            if (note == null) {
                AbstractC1600L6t.A19();
                throw 0S4.createAndThrow();
            }
            A0B(note, this, statusViewerBottomSheetFragment);
            r4 = AbstractC1602L6v.A0m();
            fbUserSession = this.A05;
            if (fbUserSession == null) {
                csz.A0x("userSession");
                throw 0S4.createAndThrow();
            }
            if (r4.A08(fbUserSession) && 18k.A1Y(1B2.A06(), 72342522170387807L) && (statusViewerBottomSheetFragment3 = this.A0L) != null) {
                1G9.A07(new NIC(this, null, 31), Fv4.A09(statusViewerBottomSheetFragment3));
            }
            A0F(this, statusViewerBottomSheetFragment);
            statusViewerBottomSheetFragment2 = this.A0L;
            if (statusViewerBottomSheetFragment2 != null && (dialogA1B = statusViewerBottomSheetFragment2.A1B()) != null && (window2 = dialogA1B.getWindow()) != null && (decorView = window2.getDecorView()) != null) {
                ViewTreeObserverOnGlobalLayoutListenerC5460MqF viewTreeObserverOnGlobalLayoutListenerC5460MqF2 = new ViewTreeObserverOnGlobalLayoutListenerC5460MqF(decorView, this, 2);
                this.A01 = viewTreeObserverOnGlobalLayoutListenerC5460MqF2;
                decorView.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC5460MqF2);
            }
            fbUserSession2 = this.A05;
            if (fbUserSession2 == null) {
                csz.A0x("userSession");
                throw 0S4.createAndThrow();
            }
            if (r4.A08(fbUserSession2) || !18k.A1Y(1B2.A06(), 72342522171698539L)) {
                return;
            }
            Dialog dialogA1B2 = statusViewerBottomSheetFragment.A1B();
            if (dialogA1B2 != null && (window = dialogA1B2.getWindow()) != null) {
                window.setSoftInputMode(21);
            }
            H8a h8a = this.A0O;
            if (h8a == null) {
                csz.A0x("replyComposerController");
                throw 0S4.createAndThrow();
            }
            h8a.A02();
            LithoView lithoView = this.A08;
            if (lithoView != null) {
                lithoView.post(new RunnableC6271N8y(this));
                return;
            }
            return;
        }
        c5326MmW = this.A0J;
        if (c5326MmW == null) {
            return;
        }
        str = "fragment_not_added";
        str2 = "Sheet fragment is not added";
        c5326MmW.A0H(str, str2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6741NTj
    public void onDismiss() throws 0S4 {
        A04();
        A03();
    }
}
