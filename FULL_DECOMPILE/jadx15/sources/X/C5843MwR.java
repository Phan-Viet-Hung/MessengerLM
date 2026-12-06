package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.status.viewer.SelfStatusViewerDelegate$deleteNote$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.user.model.User;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.MwR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5843MwR implements InterfaceC6741NTj {
    public Dialog A00;
    public FbUserSession A01;
    public 19I A02;
    public 19I A03;
    public LithoView A04;
    public MontageBucketPreview A05;
    public MigColorScheme A06;
    public Note A07;
    public GraphQLNotesRepository A08;
    public 4ax A09;
    public GDF A0A;
    public 5Zf A0B;
    public RfF A0C;
    public InterfaceC6667NQm A0D;
    public C5326MmW A0E;
    public StatusViewerBottomSheetFragment A0F;
    public StatusViewerViewModel A0G;
    public C5815Mvz A0H;
    public User A0I;
    public String A0J;
    public String A0K;
    public List A0L;
    public java.util.Map A0M;
    public Set A0N;
    public 0V3 A0O;
    public 0V3 A0P;
    public 0V3 A0Q;
    public fum A0R;
    public boolean A0S;
    public boolean A0T;
    public C5484Mqd A0U;
    public Long A0V;
    public 5Jf A0W;
    public boolean A0X;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final C3493Ltx A00() throws 0S4 {
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
        } else {
            MigColorScheme migColorScheme = this.A06;
            if (migColorScheme == null) {
                Fv3.A1B();
            } else {
                User user = this.A0I;
                if (user == null) {
                    csz.A0x("user");
                } else {
                    Note note = this.A07;
                    if (note == null) {
                        AbstractC1600L6t.A19();
                    } else {
                        String str = this.A0J;
                        List list = this.A0L;
                        GDF gdf = this.A0A;
                        if (gdf == null) {
                            AbstractC1600L6t.A1H();
                        } else {
                            MontageBucketPreview montageBucketPreview = this.A05;
                            StatusViewerViewModel statusViewerViewModel = this.A0G;
                            if (statusViewerViewModel != null) {
                                Fuk fuk = statusViewerViewModel.A0P;
                                NKM nkm = new NKM(this, 5);
                                NIY niyA13 = AbstractC1600L6t.A13(this, 30);
                                boolean z = statusViewerViewModel.A0C;
                                boolean z2 = this.A0X;
                                NIU niuA14 = AbstractC1600L6t.A14(this, 62);
                                NIY niyA14 = AbstractC1600L6t.A13(this, 31);
                                NIU niuA15 = AbstractC1600L6t.A14(this, 63);
                                C5326MmW c5326MmW = this.A0E;
                                boolean zA1a = 18m.A1a(this.A0Q);
                                MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) this.A0O.getValue();
                                NIU niuA16 = AbstractC1600L6t.A14(this, 64);
                                return new C3493Ltx(fbUserSession, montageBucketPreview, montageBucketPreview2, migColorScheme, note, gdf, c5326MmW, user, str, list, C6559NMh.A02(this, 157), C6559NMh.A02(this, 158), C6559NMh.A02(this, 159), C6559NMh.A02(this, 154), niuA14, niuA15, C6559NMh.A02(this, 155), C6559NMh.A02(this, 156), niuA16, niyA13, C6611NOi.A03(this, 100), niyA14, nkm, fuk, z, zA1a, z2);
                            }
                            csz.A0x("statusViewerViewModel");
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final String A01(C5843MwR c5843MwR) throws 0S4 {
        C2426Lbn c2426LbnBXI;
        Qm2 qm2;
        String str;
        StatusViewerViewModel statusViewerViewModel = c5843MwR.A0G;
        if (statusViewerViewModel == null) {
            csz.A0x("statusViewerViewModel");
            throw 0S4.createAndThrow();
        }
        NSN nsn = (NSN) statusViewerViewModel.A0N.getValue();
        if (nsn != null && (c2426LbnBXI = nsn.BXI()) != null && (qm2 = c2426LbnBXI.A01) != null && (str = qm2.A02) != null) {
            StatusViewerViewModel statusViewerViewModel2 = c5843MwR.A0G;
            if (statusViewerViewModel2 == null) {
                csz.A0x("statusViewerViewModel");
                throw 0S4.createAndThrow();
            }
            Qm2 qm3 = (Qm2) statusViewerViewModel2.A0K.get(str);
            if (qm3 != null) {
                return qm3.A00();
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(2lG r24, 2bM r25, 2bQ r26, C5843MwR c5843MwR, long j) throws 0S4 {
        C2426Lbn c2426LbnBXI;
        4ax r10 = c5843MwR.A09;
        C2407LbU c2407LbUA00 = null;
        if (r10 == null) {
            AbstractC1600L6t.A1C();
        } else {
            GDF gdf = c5843MwR.A0A;
            if (gdf == null) {
                csz.A0x("consumptionViewDataModel");
            } else {
                8eU r5 = gdf.A03;
                Integer num = 0Rv.A00;
                UAF uaf = gdf.A04;
                long jA08 = AbstractC1603L6w.A08(gdf.A08);
                Note note = c5843MwR.A07;
                if (note == null) {
                    AbstractC1600L6t.A19();
                } else {
                    long j2 = note.A07;
                    GDF gdf2 = c5843MwR.A0A;
                    if (gdf2 == null) {
                        csz.A0x("consumptionViewDataModel");
                    } else {
                        2qm r9 = gdf2.A00();
                        boolean z = gdf2.A0B;
                        int i = gdf2.A00;
                        StatusViewerViewModel statusViewerViewModel = c5843MwR.A0G;
                        if (statusViewerViewModel != null) {
                            NSN nsn = (NSN) statusViewerViewModel.A0P.getValue();
                            if (nsn != null && (c2426LbnBXI = nsn.BXI()) != null) {
                                c2407LbUA00 = MSF.A00(c2426LbnBXI.A02, null, c2426LbnBXI.A03);
                            }
                            4ax.A05(r24, r5, r25, uaf, r26, r9, r10, c2407LbUA00, num, (Long) null, i, j, jA08, j2, false, z, true);
                            return;
                        }
                        csz.A0x("statusViewerViewModel");
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A03(MontageBucketPreview montageBucketPreview, C5843MwR c5843MwR) {
        MontageBucketPreview montageBucketPreviewA23;
        C5326MmW c5326MmW = c5843MwR.A0E;
        if (c5326MmW != null) {
            c5326MmW.A0C("open_profile_tap");
        }
        C5326MmW c5326MmW2 = c5843MwR.A0E;
        if (c5326MmW2 != null) {
            c5326MmW2.A07();
        }
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = c5843MwR.A0F;
        if (statusViewerBottomSheetFragment == null || (montageBucketPreviewA23 = statusViewerBottomSheetFragment.A23(montageBucketPreview)) == null) {
            return;
        }
        if (!18m.A1a(c5843MwR.A0Q)) {
            Function1 function1 = statusViewerBottomSheetFragment.A06;
            if (function1 != null) {
                statusViewerBottomSheetFragment.A25(new C1664L9f(montageBucketPreviewA23, function1, 60));
                return;
            }
            return;
        }
        c5843MwR.A0X = true;
        A05(c5843MwR);
        Function1 function2 = statusViewerBottomSheetFragment.A06;
        if (function2 != null) {
            function2.invoke(montageBucketPreviewA23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[RETURN] */
    public static final void A04(Qm2 qm2, C5843MwR c5843MwR) {
        Note note;
        User user;
        C2426Lbn c2426LbnBXI;
        C2447LcE c2447LcE;
        Integer num;
        int iOrdinal;
        NoteWithUserInfo noteWithUserInfo = qm2.A00;
        Note note2 = noteWithUserInfo.A00;
        long j = note2.A05;
        if (j != 0) {
            Set set = c5843MwR.A0N;
            String str = qm2.A02;
            if (set.add(str)) {
                4ax r13 = c5843MwR.A09;
                C2407LbU c2407LbUA00 = null;
                if (r13 == null) {
                    AbstractC1600L6t.A1C();
                } else {
                    GDF gdf = c5843MwR.A0A;
                    if (gdf == null) {
                        csz.A0x("consumptionViewDataModel");
                    } else {
                        8eU r14 = gdf.A03;
                        Integer num2 = 0Rv.A00;
                        UAF uaf = gdf.A04;
                        long jA0H = AbstractC1602L6v.A0H(gdf);
                        long j2 = note2.A07;
                        GDF gdf2 = c5843MwR.A0A;
                        if (gdf2 == null) {
                            csz.A0x("consumptionViewDataModel");
                        } else {
                            2qm r16 = gdf2.A00();
                            boolean z = gdf2.A0B;
                            int i = gdf2.A00;
                            StatusViewerViewModel statusViewerViewModel = c5843MwR.A0G;
                            if (statusViewerViewModel == null) {
                                csz.A0x("statusViewerViewModel");
                            } else {
                                NSN nsn = (NSN) statusViewerViewModel.A0P.getValue();
                                if (nsn != null && (c2426LbnBXI = nsn.BXI()) != null && (c2447LcE = c2426LbnBXI.A02) != null) {
                                    EnumC4073MAt enumC4073MAt = (EnumC4073MAt) c5843MwR.A0M.get(str);
                                    if (enumC4073MAt == null || (iOrdinal = enumC4073MAt.ordinal()) == -1) {
                                        num = num2;
                                    } else if (iOrdinal == 0) {
                                        num = 0Rv.A01;
                                    } else {
                                        if (iOrdinal != 1) {
                                            throw 18k.A1A();
                                        }
                                        num = 0Rv.A0C;
                                    }
                                    c2407LbUA00 = MSF.A00(c2447LcE, num, str);
                                }
                                r13.A0L(r14, uaf, r16, c2407LbUA00, num2, i, j, jA0H, j2, z, true);
                                note = c5843MwR.A07;
                                if (note != null) {
                                    if (note.equals(note2)) {
                                        user = c5843MwR.A0I;
                                        if (user == null) {
                                            csz.A0x("user");
                                        } else if (user.equals(noteWithUserInfo.A01)) {
                                            return;
                                        }
                                    }
                                    c5843MwR.A07 = note2;
                                    c5843MwR.A0I = noteWithUserInfo.A01;
                                    return;
                                }
                                AbstractC1600L6t.A19();
                            }
                        }
                    }
                }
            } else {
                note = c5843MwR.A07;
                if (note != null) {
                    if (note.equals(note2)) {
                        user = c5843MwR.A0I;
                        if (user == null) {
                            csz.A0x("user");
                        } else if (user.equals(noteWithUserInfo.A01)) {
                            return;
                        }
                    }
                    c5843MwR.A07 = note2;
                    c5843MwR.A0I = noteWithUserInfo.A01;
                    return;
                }
                AbstractC1600L6t.A19();
            }
        } else {
            note = c5843MwR.A07;
            if (note != null) {
                if (note.equals(note2)) {
                    user = c5843MwR.A0I;
                    if (user == null) {
                        csz.A0x("user");
                    } else if (user.equals(noteWithUserInfo.A01)) {
                        return;
                    }
                }
                c5843MwR.A07 = note2;
                c5843MwR.A0I = noteWithUserInfo.A01;
                return;
            }
            AbstractC1600L6t.A19();
        }
        throw 0S4.createAndThrow();
    }

    public static final void A05(C5843MwR c5843MwR) {
        ComponentTree componentTree;
        LithoView lithoView = c5843MwR.A04;
        if (lithoView == null || (componentTree = lithoView.A01) == null) {
            return;
        }
        componentTree.A0V(c5843MwR.A00());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A06(C5843MwR c5843MwR, StatusViewerBottomSheetFragment statusViewerBottomSheetFragment) throws 0S4 {
        C5484Mqd c5484Mqd = c5843MwR.A0U;
        if (c5484Mqd == null) {
            c5484Mqd = (C5484Mqd) 190.A03(131436);
            c5484Mqd.A01(statusViewerBottomSheetFragment.getViewLifecycleOwner());
            c5843MwR.A0U = c5484Mqd;
        }
        C5827MwB c5827MwB = new C5827MwB(c5843MwR);
        FbUserSession fbUserSession = c5843MwR.A01;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
            throw 0S4.createAndThrow();
        }
        c5484Mqd.A02(fbUserSession, c5827MwB);
    }

    public static final void A07(C5843MwR c5843MwR, StatusViewerBottomSheetFragment statusViewerBottomSheetFragment, long j) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ((Fragment) statusViewerBottomSheetFragment).mViewLifecycleOwnerLiveData.getValue();
        if (lifecycleOwner == null || j == 0) {
            return;
        }
        Long l = c5843MwR.A0V;
        if (l == null || l.longValue() != j) {
            5Jf r0 = c5843MwR.A0W;
            if (r0 != null) {
                r0.AUe((CancellationException) null);
            }
            c5843MwR.A0V = Long.valueOf(j);
            c5843MwR.A0L = null;
            c5843MwR.A0J = null;
            c5843MwR.A0W = 1G9.A05(new NHU(c5843MwR, null, 5, j), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner));
        }
    }

    public static final void A08(C5843MwR c5843MwR, String str) {
        long jLongValue;
        Context applicationContext;
        Context context;
        Context context2;
        Long lA0A;
        if (str == null || (lA0A = 39F.A0A(str)) == null) {
            Note note = c5843MwR.A07;
            if (note == null) {
                AbstractC1600L6t.A19();
            } else {
                jLongValue = note.A05;
            }
            throw 0S4.createAndThrow();
        }
        jLongValue = lA0A.longValue();
        4ax r1 = c5843MwR.A09;
        if (r1 == null) {
            AbstractC1600L6t.A1C();
        } else {
            r1.A0S(Long.valueOf(jLongValue));
            A02(2lG.A0g, 2bM.A0D, 2bQ.A0X, c5843MwR, jLongValue);
            C5326MmW c5326MmW = c5843MwR.A0E;
            if (c5326MmW != null) {
                c5326MmW.A0C("delete_status_tap");
            }
            StatusViewerViewModel statusViewerViewModel = c5843MwR.A0G;
            if (statusViewerViewModel == null) {
                csz.A0x("statusViewerViewModel");
            } else if (statusViewerViewModel.A0N.getValue() == null) {
                Note note2 = c5843MwR.A07;
                if (note2 == null) {
                    AbstractC1600L6t.A19();
                } else {
                    long j = note2.A05;
                    LithoView lithoView = c5843MwR.A04;
                    if (j != 0) {
                        if (lithoView == null || (context = lithoView.getContext()) == null) {
                            applicationContext = null;
                        } else {
                            applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                if (c5843MwR.A0C == null) {
                                    csz.A0x("notesToast");
                                } else {
                                    AbstractC1600L6t.A1I(applicationContext, 2132038412);
                                }
                            }
                        }
                        1G9.A06(new SelfStatusViewerDelegate$deleteNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, c5843MwR, applicationContext), new NID(applicationContext, note2, c5843MwR, (5Bx) null), 1EX.A08());
                        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = c5843MwR.A0F;
                        if (statusViewerBottomSheetFragment != null) {
                            statusViewerBottomSheetFragment.A1O();
                            return;
                        }
                        return;
                    }
                    if (lithoView == null || (context2 = lithoView.getContext()) == null) {
                        return;
                    }
                    if (c5843MwR.A0C != null) {
                        AbstractC1600L6t.A1I(context2, 2132038410);
                        return;
                    }
                    csz.A0x("notesToast");
                }
            } else {
                if (str == null) {
                    return;
                }
                StatusViewerViewModel statusViewerViewModel2 = c5843MwR.A0G;
                if (statusViewerViewModel2 != null) {
                    NHX.A00(statusViewerViewModel2, str, RJH.A00(statusViewerViewModel2, 1EX.A00()), 18);
                    return;
                }
                csz.A0x("statusViewerViewModel");
            }
        }
        throw 0S4.createAndThrow();
    }

    @Override // X.InterfaceC6741NTj
    public View Abs(Context context) {
        return null;
    }

    @Override // X.InterfaceC6741NTj
    public LithoView AcB(Context context) {
        csz.A0n(context);
        LithoView lithoViewA0G = Fv5.A0G(context);
        AbstractC1603L6w.A16(lithoViewA0G, -1, -2);
        ComponentTree componentTreeA00 = ComponentTree.A05(lithoViewA0G.A0B).A00();
        lithoViewA0G.A13(componentTreeA00);
        componentTreeA00.A0V(A00());
        this.A04 = lithoViewA0G;
        return lithoViewA0G;
    }

    @Override // X.InterfaceC6741NTj
    public void Adq(Context context) {
    }

    @Override // X.InterfaceC6741NTj
    public boolean CtR() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6741NTj
    public void Ds6(FbUserSession fbUserSession, MontageBucketPreview montageBucketPreview, MigColorScheme migColorScheme, Note note, GDF gdf, C5326MmW c5326MmW, StatusViewerViewModel statusViewerViewModel, User user) throws 0S4 {
        csz.A0q(migColorScheme, 1);
        csz.A0i(statusViewerViewModel);
        this.A01 = fbUserSession;
        this.A06 = migColorScheme;
        this.A07 = note;
        this.A0L = null;
        this.A0J = null;
        this.A0S = false;
        this.A0I = user;
        this.A0A = gdf;
        this.A0G = statusViewerViewModel;
        this.A0C = (RfF) 190.A03(213720);
        this.A05 = montageBucketPreview;
        this.A0E = c5326MmW;
        4ax r4 = (4ax) 1DJ.A06(fbUserSession, 131103);
        this.A09 = r4;
        if (r4 == null) {
            AbstractC1600L6t.A1C();
            throw 0S4.createAndThrow();
        }
        4ax.A09(JcP.A00(gdf.A03), note.A0B, r4, Long.valueOf(note.A05), 1, false, true);
        if (c5326MmW != null) {
            c5326MmW.A0C("delegate_initialized");
        }
    }

    @Override // X.InterfaceC6741NTj
    public void EYx() {
        ComponentTree componentTree;
        4ax r0 = this.A09;
        if (r0 != null) {
            r0.A0E();
        }
        GraphQLNotesRepository graphQLNotesRepository = this.A08;
        if (graphQLNotesRepository != null) {
            graphQLNotesRepository.G23(this.A0B);
        }
        this.A08 = null;
        5Jf r1 = this.A0W;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A0W = null;
        this.A0V = null;
        C5484Mqd c5484Mqd = this.A0U;
        if (c5484Mqd != null) {
            c5484Mqd.A00();
        }
        this.A0U = null;
        this.A0D = C5828MwC.A00;
        this.A0L = null;
        this.A0J = null;
        this.A0S = false;
        this.A0N.clear();
        this.A0T = false;
        this.A0M.clear();
        LithoView lithoView = this.A04;
        if (lithoView != null && (componentTree = lithoView.A01) != null) {
            componentTree.A0S();
        }
        this.A04 = null;
        this.A0F = null;
        Dialog dialog = this.A00;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.A00 = null;
    }

    @Override // X.InterfaceC6741NTj
    public void F8c() {
        if (this.A0X) {
            this.A0X = false;
            A05(this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC6741NTj
    public void FGO(StatusViewerBottomSheetFragment statusViewerBottomSheetFragment) throws 0S4 {
        C5326MmW c5326MmW;
        String str;
        String str2;
        StatusViewerViewModel statusViewerViewModel;
        Note note;
        Note note2;
        StatusViewerViewModel statusViewerViewModel2;
        StatusViewerViewModel statusViewerViewModel3;
        FbUserSession fbUserSession;
        Note note3;
        if (statusViewerBottomSheetFragment.isAdded()) {
            FragmentActivity activity = statusViewerBottomSheetFragment.getActivity();
            Context context = statusViewerBottomSheetFragment.getContext();
            if (activity == null) {
                if (!1WZ.A00(context)) {
                    c5326MmW = this.A0E;
                    if (c5326MmW == null) {
                        return;
                    }
                    str = "activity_null";
                    str2 = "Sheet activity is null";
                }
                this.A0F = statusViewerBottomSheetFragment;
                statusViewerBottomSheetFragment.getChildFragmentManager().A1P(new C5478MqX(this, 15), statusViewerBottomSheetFragment, "SelfConsumptionActionSheetFragment");
                statusViewerBottomSheetFragment.getChildFragmentManager().A1P(new RwC(statusViewerBottomSheetFragment, this, 4), statusViewerBottomSheetFragment.getViewLifecycleOwner(), QJC.A00(17));
                statusViewerViewModel = this.A0G;
                if (statusViewerViewModel == null) {
                    csz.A0x("statusViewerViewModel");
                } else if (001.A1T(statusViewerViewModel.A0N.getValue())) {
                    note = this.A07;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        if (note.A0U) {
                            A06(this, statusViewerBottomSheetFragment);
                        }
                        note2 = this.A07;
                        if (note2 == null) {
                            csz.A0x("note");
                        } else if (note2.A0X) {
                            statusViewerViewModel3 = this.A0G;
                            if (statusViewerViewModel3 == null) {
                                csz.A0x("statusViewerViewModel");
                            } else if (statusViewerViewModel3.A0N.getValue() != null) {
                                statusViewerViewModel2 = this.A0G;
                                if (statusViewerViewModel2 == null) {
                                    if (statusViewerViewModel2.A0N.getValue() != null) {
                                        1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("statusViewerViewModel");
                            } else {
                                fbUserSession = this.A01;
                                if (fbUserSession == null) {
                                    AbstractC1600L6t.A1D();
                                } else {
                                    GraphQLNotesRepository graphQLNotesRepository = (GraphQLNotesRepository) 1DJ.A06(fbUserSession, 114832);
                                    this.A08 = graphQLNotesRepository;
                                    graphQLNotesRepository.FS6(this.A0B);
                                    statusViewerViewModel2 = this.A0G;
                                    if (statusViewerViewModel2 == null) {
                                        if (statusViewerViewModel2.A0N.getValue() != null) {
                                            1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("statusViewerViewModel");
                                }
                            }
                        } else {
                            statusViewerViewModel2 = this.A0G;
                            if (statusViewerViewModel2 == null) {
                                if (statusViewerViewModel2.A0N.getValue() != null) {
                                    1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                    return;
                                }
                                return;
                            }
                            csz.A0x("statusViewerViewModel");
                        }
                    }
                } else {
                    note3 = this.A07;
                    if (note3 == null) {
                        csz.A0x("note");
                    } else {
                        A07(this, statusViewerBottomSheetFragment, note3.A05);
                        note = this.A07;
                        if (note == null) {
                            csz.A0x("note");
                        } else {
                            if (note.A0U) {
                                A06(this, statusViewerBottomSheetFragment);
                            }
                            note2 = this.A07;
                            if (note2 == null) {
                                csz.A0x("note");
                            } else if (note2.A0X) {
                                statusViewerViewModel2 = this.A0G;
                                if (statusViewerViewModel2 == null) {
                                    if (statusViewerViewModel2.A0N.getValue() != null) {
                                        1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("statusViewerViewModel");
                            } else {
                                statusViewerViewModel3 = this.A0G;
                                if (statusViewerViewModel3 == null) {
                                    csz.A0x("statusViewerViewModel");
                                } else if (statusViewerViewModel3.A0N.getValue() != null) {
                                    statusViewerViewModel2 = this.A0G;
                                    if (statusViewerViewModel2 == null) {
                                        if (statusViewerViewModel2.A0N.getValue() != null) {
                                            1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("statusViewerViewModel");
                                } else {
                                    fbUserSession = this.A01;
                                    if (fbUserSession == null) {
                                        AbstractC1600L6t.A1D();
                                    } else {
                                        GraphQLNotesRepository graphQLNotesRepository2 = (GraphQLNotesRepository) 1DJ.A06(fbUserSession, 114832);
                                        this.A08 = graphQLNotesRepository2;
                                        graphQLNotesRepository2.FS6(this.A0B);
                                        statusViewerViewModel2 = this.A0G;
                                        if (statusViewerViewModel2 == null) {
                                            if (statusViewerViewModel2.A0N.getValue() != null) {
                                                1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                                return;
                                            }
                                            return;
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
            if (!09Y.A01(activity)) {
                c5326MmW = this.A0E;
                if (c5326MmW == null) {
                    return;
                }
                str = "activity_invalid";
                str2 = "Sheet activity is not valid";
            }
            this.A0F = statusViewerBottomSheetFragment;
            statusViewerBottomSheetFragment.getChildFragmentManager().A1P(new C5478MqX(this, 15), statusViewerBottomSheetFragment, "SelfConsumptionActionSheetFragment");
            statusViewerBottomSheetFragment.getChildFragmentManager().A1P(new RwC(statusViewerBottomSheetFragment, this, 4), statusViewerBottomSheetFragment.getViewLifecycleOwner(), QJC.A00(17));
            statusViewerViewModel = this.A0G;
            if (statusViewerViewModel == null) {
                csz.A0x("statusViewerViewModel");
            } else if (001.A1T(statusViewerViewModel.A0N.getValue())) {
                note = this.A07;
                if (note == null) {
                    csz.A0x("note");
                } else {
                    if (note.A0U) {
                        A06(this, statusViewerBottomSheetFragment);
                    }
                    note2 = this.A07;
                    if (note2 == null) {
                        csz.A0x("note");
                    } else if (note2.A0X) {
                        statusViewerViewModel2 = this.A0G;
                        if (statusViewerViewModel2 == null) {
                            if (statusViewerViewModel2.A0N.getValue() != null) {
                                1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                return;
                            }
                            return;
                        }
                        csz.A0x("statusViewerViewModel");
                    } else {
                        statusViewerViewModel3 = this.A0G;
                        if (statusViewerViewModel3 == null) {
                            csz.A0x("statusViewerViewModel");
                        } else if (statusViewerViewModel3.A0N.getValue() != null) {
                            statusViewerViewModel2 = this.A0G;
                            if (statusViewerViewModel2 == null) {
                                if (statusViewerViewModel2.A0N.getValue() != null) {
                                    1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                    return;
                                }
                                return;
                            }
                            csz.A0x("statusViewerViewModel");
                        } else {
                            fbUserSession = this.A01;
                            if (fbUserSession == null) {
                                AbstractC1600L6t.A1D();
                            } else {
                                GraphQLNotesRepository graphQLNotesRepository3 = (GraphQLNotesRepository) 1DJ.A06(fbUserSession, 114832);
                                this.A08 = graphQLNotesRepository3;
                                graphQLNotesRepository3.FS6(this.A0B);
                                statusViewerViewModel2 = this.A0G;
                                if (statusViewerViewModel2 == null) {
                                    if (statusViewerViewModel2.A0N.getValue() != null) {
                                        1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("statusViewerViewModel");
                            }
                        }
                    }
                }
            } else {
                note3 = this.A07;
                if (note3 == null) {
                    csz.A0x("note");
                } else {
                    A07(this, statusViewerBottomSheetFragment, note3.A05);
                    note = this.A07;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        if (note.A0U) {
                            A06(this, statusViewerBottomSheetFragment);
                        }
                        note2 = this.A07;
                        if (note2 == null) {
                            csz.A0x("note");
                        } else if (note2.A0X) {
                            statusViewerViewModel2 = this.A0G;
                            if (statusViewerViewModel2 == null) {
                                if (statusViewerViewModel2.A0N.getValue() != null) {
                                    1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                    return;
                                }
                                return;
                            }
                            csz.A0x("statusViewerViewModel");
                        } else {
                            statusViewerViewModel3 = this.A0G;
                            if (statusViewerViewModel3 == null) {
                                csz.A0x("statusViewerViewModel");
                            } else if (statusViewerViewModel3.A0N.getValue() != null) {
                                statusViewerViewModel2 = this.A0G;
                                if (statusViewerViewModel2 == null) {
                                    if (statusViewerViewModel2.A0N.getValue() != null) {
                                        1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("statusViewerViewModel");
                            } else {
                                fbUserSession = this.A01;
                                if (fbUserSession == null) {
                                    AbstractC1600L6t.A1D();
                                } else {
                                    GraphQLNotesRepository graphQLNotesRepository4 = (GraphQLNotesRepository) 1DJ.A06(fbUserSession, 114832);
                                    this.A08 = graphQLNotesRepository4;
                                    graphQLNotesRepository4.FS6(this.A0B);
                                    statusViewerViewModel2 = this.A0G;
                                    if (statusViewerViewModel2 == null) {
                                        if (statusViewerViewModel2.A0N.getValue() != null) {
                                            1G9.A07(new NIB(this, statusViewerBottomSheetFragment, (5Bx) null, 85), Fv4.A09(statusViewerBottomSheetFragment));
                                            return;
                                        }
                                        return;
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
        c5326MmW = this.A0E;
        if (c5326MmW == null) {
            return;
        }
        str = "fragment_not_added";
        str2 = "Sheet fragment is not added";
        c5326MmW.A0H(str, str2);
    }

    @Override // X.InterfaceC6741NTj
    public void onDismiss() {
    }
}
