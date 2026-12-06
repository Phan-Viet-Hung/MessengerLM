package X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.ui.consumption.StatusViewerBottomSheet;

/* JADX INFO: renamed from: X.MwU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5845MwU implements Ho9 {
    public String A00;
    public final /* synthetic */ StatusViewerBottomSheet A01;

    public C5845MwU(StatusViewerBottomSheet statusViewerBottomSheet) {
        this.A01 = statusViewerBottomSheet;
    }

    public void AXx() {
        StatusViewerBottomSheet.A06(this.A01);
    }

    public LifecycleOwner Boi() {
        return (LifecycleOwner) ((Fragment) this.A01).mViewLifecycleOwnerLiveData.getValue();
    }

    public boolean EFM(int i) {
        return i == 13;
    }

    public void EWm(String str) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EhN(int i) throws 0S4 {
        StatusViewerBottomSheet statusViewerBottomSheet = this.A01;
        2bM r7 = 2bM.A0A;
        2bQ r9 = 2bQ.A07;
        2lG r5 = 2lG.A0X;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        4ax r11 = statusViewerBottomSheet.A07;
        if (r11 == null) {
            AbstractC1600L6t.A1C();
        } else {
            GDF gdf = statusViewerBottomSheet.A08;
            if (gdf == null) {
                csz.A0x("consumptionViewDataModel");
            } else {
                8eU r6 = gdf.A03;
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
                        if (gdf2 != null) {
                            4ax.A06(r5, r6, r7, uaf, r9, gdf2.A00(), r11, num, gdf2.A00, j, jA0H, j2, false, gdf2.A0B);
                            if (statusViewerBottomSheet.A0D) {
                                StatusViewerBottomSheet.A06(statusViewerBottomSheet);
                                return;
                            }
                            statusViewerBottomSheet.A0D = true;
                            LithoView lithoView = statusViewerBottomSheet.A04;
                            if (lithoView != null) {
                                lithoView.clearFocus();
                            }
                            H8a h8a = statusViewerBottomSheet.A09;
                            if (h8a != null) {
                                h8a.A01();
                            }
                            View view = ((Fragment) statusViewerBottomSheet).mView;
                            if (view != null) {
                                InputMethodManager inputMethodManager = statusViewerBottomSheet.A00;
                                if (inputMethodManager == null) {
                                    AbstractC1600L6t.A1G();
                                } else {
                                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                                }
                            }
                            AbstractC1604L6x.A0r(statusViewerBottomSheet);
                            View view2 = ((Fragment) statusViewerBottomSheet).mView;
                            if (!(view2 instanceof ViewGroup)) {
                                view2 = null;
                            }
                            AbstractC1604L6x.A0o(view2, -1);
                            AbstractC1604L6x.A0o(statusViewerBottomSheet.A02, -1);
                            LinearLayout linearLayout = statusViewerBottomSheet.A02;
                            if (linearLayout != null) {
                                linearLayout.setPadding(0, 0, 0, i);
                            }
                            AbstractC1604L6x.A0o(statusViewerBottomSheet.A01, -1);
                            FrameLayout frameLayout = statusViewerBottomSheet.A01;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(0);
                                return;
                            }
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
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    public void EzE(View view, C2486Lcu c2486Lcu, String str) throws 0S4 {
        Dialog dialogA1B;
        C2486Lcu c2486LcuA03;
        Context contextRequireContext;
        FbUserSession fbUserSession;
        Note note;
        Window window;
        View decorView;
        ViewGroup viewGroup;
        StatusViewerBottomSheet statusViewerBottomSheet = this.A01;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        C5075MgX c5075MgX = statusViewerBottomSheet.A0J;
        Note note2 = statusViewerBottomSheet.A06;
        if (note2 == null) {
            AbstractC1600L6t.A19();
        } else if (c5075MgX.A00(AbstractC1600L6t.A10(note2))) {
            dialogA1B = statusViewerBottomSheet.A1B();
            if (dialogA1B != null) {
                AbstractC4494MRu.A00(view, viewGroup, str);
            }
            c2486LcuA03 = StatusViewerBottomSheet.A03(statusViewerBottomSheet);
            contextRequireContext = statusViewerBottomSheet.requireContext();
            fbUserSession = statusViewerBottomSheet.A03;
            if (fbUserSession == null) {
                AbstractC1600L6t.A1D();
            } else {
                note = statusViewerBottomSheet.A06;
                if (note == null) {
                    AbstractC4497MRx.A00(contextRequireContext, fbUserSession, note, c2486LcuA03, str, AbstractC1600L6t.A10(note), note.A0D.A00(0), true);
                    StatusViewerBottomSheet.A05(2lG.A1b, 2bQ.A07, statusViewerBottomSheet, null);
                    return;
                }
                csz.A0x("note");
            }
        } else {
            190.A03(98874);
            if (statusViewerBottomSheet.A03 == null) {
                AbstractC1600L6t.A1D();
            } else {
                if (18k.A1Y(1B2.A06(), 72342522188606990L)) {
                    return;
                }
                dialogA1B = statusViewerBottomSheet.A1B();
                if (dialogA1B != null && (window = dialogA1B.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewGroup = (ViewGroup) decorView.findViewById(R.id.content)) != null) {
                    AbstractC4494MRu.A00(view, viewGroup, str);
                }
                c2486LcuA03 = StatusViewerBottomSheet.A03(statusViewerBottomSheet);
                contextRequireContext = statusViewerBottomSheet.requireContext();
                fbUserSession = statusViewerBottomSheet.A03;
                if (fbUserSession == null) {
                    AbstractC1600L6t.A1D();
                } else {
                    note = statusViewerBottomSheet.A06;
                    if (note == null) {
                        AbstractC4497MRx.A00(contextRequireContext, fbUserSession, note, c2486LcuA03, str, AbstractC1600L6t.A10(note), note.A0D.A00(0), true);
                        StatusViewerBottomSheet.A05(2lG.A1b, 2bQ.A07, statusViewerBottomSheet, null);
                        return;
                    }
                    csz.A0x("note");
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void F0t() throws 0S4 {
        StatusViewerBottomSheet statusViewerBottomSheet = this.A01;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        4ax r1 = statusViewerBottomSheet.A07;
        if (r1 == null) {
            AbstractC1600L6t.A1C();
            throw 0S4.createAndThrow();
        }
        this.A00 = r1.A01;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void F0u(int i) throws 0S4 {
        if (i == 13) {
            StatusViewerBottomSheet statusViewerBottomSheet = this.A01;
            StatusViewerBottomSheet.A05(2lG.A1o, 2bQ.A0S, statusViewerBottomSheet, this.A00);
        }
        StatusViewerBottomSheet statusViewerBottomSheet2 = this.A01;
        View view = ((Fragment) statusViewerBottomSheet2).mView;
        if (view != null) {
            1cg r0 = BaseMigBottomSheetDialogFragment.A00;
            InputMethodManager inputMethodManager = statusViewerBottomSheet2.A00;
            if (inputMethodManager == null) {
                AbstractC1600L6t.A1G();
                throw 0S4.createAndThrow();
            }
            Fv7.A19(view, inputMethodManager);
        }
    }

    public void FBD() {
    }

    public void FBE() {
        StatusViewerBottomSheet statusViewerBottomSheet = this.A01;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        LithoView lithoView = statusViewerBottomSheet.A04;
        if (lithoView != null) {
            lithoView.A18(true);
        }
    }

    public void FBF() {
        StatusViewerBottomSheet statusViewerBottomSheet = this.A01;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        if (statusViewerBottomSheet.A0D) {
            StatusViewerBottomSheet.A06(statusViewerBottomSheet);
        }
    }

    public /* synthetic */ boolean FsP() {
        return false;
    }
}
