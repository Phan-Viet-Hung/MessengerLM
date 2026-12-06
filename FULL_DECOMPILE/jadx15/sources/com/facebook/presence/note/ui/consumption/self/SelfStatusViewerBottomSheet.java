package com.facebook.presence.note.ui.consumption.self;

import X.001;
import X.05s;
import X.0Rv;
import X.0S4;
import X.0V3;
import X.18m;
import X.190;
import X.1EX;
import X.1G9;
import X.1zm;
import X.5Bx;
import X.5LN;
import X.6WD;
import X.8eU;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C1617L7k;
import X.C3493Ltx;
import X.C5478MqX;
import X.C5815Mvz;
import X.Fv3;
import X.Fv8;
import X.Fv9;
import X.GDF;
import X.Gsf;
import X.L82;
import X.MVD;
import X.NHX;
import X.NID;
import X.NIU;
import X.QNo;
import X.RfF;
import X.UAF;
import X.csz;
import X.fum;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SelfStatusViewerBottomSheet extends BaseMigBottomSheetDialogFragment {
    public Dialog A00;
    public FbUserSession A01;
    public LithoView A02;
    public MontageBucketPreview A03;
    public MigColorScheme A04;
    public Note A05;
    public GDF A06;
    public User A07;
    public String A08;
    public String A09;
    public List A0A;
    public Function0 A0B;
    public Function1 A0C;
    public fum A0D;
    public RfF A0E;
    public final 0V3 A0G = C1617L7k.A02(0Rv.A0C, this, 161);
    public final C5815Mvz A0F = new C5815Mvz(this, 2);

    public static final void A03(SelfStatusViewerBottomSheet selfStatusViewerBottomSheet) {
        Note note = selfStatusViewerBottomSheet.A05;
        if (note == null) {
            AbstractC1600L6t.A19();
        } else if (note.A05 != 0) {
            1G9.A06(new SelfStatusViewerBottomSheet$deleteNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NID(note, selfStatusViewerBottomSheet, (5Bx) null, 4), 1EX.A08());
            selfStatusViewerBottomSheet.A1O();
            return;
        } else {
            Context context = selfStatusViewerBottomSheet.getContext();
            if (context == null) {
                return;
            }
            if (selfStatusViewerBottomSheet.A0E != null) {
                AbstractC1600L6t.A1I(context, 2132038410);
                return;
            }
            csz.A0x("notesToast");
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View A1n() throws 0S4 {
        LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
        AbstractC1603L6w.A16(lithoView, -1, -2);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            AbstractC1600L6t.A1D();
        } else {
            MigColorScheme migColorScheme = this.A04;
            if (migColorScheme == null) {
                Fv3.A1B();
            } else {
                User user = this.A07;
                if (user == null) {
                    csz.A0x("user");
                } else {
                    Note note = this.A05;
                    if (note == null) {
                        AbstractC1600L6t.A19();
                    } else {
                        String str = this.A08;
                        List list = this.A0A;
                        GDF gdf = this.A06;
                        if (gdf != null) {
                            MontageBucketPreview montageBucketPreview = this.A03;
                            NIU niuA14 = AbstractC1600L6t.A14(this, 51);
                            lithoView.A11(new C3493Ltx(fbUserSession, montageBucketPreview, null, migColorScheme, note, gdf, null, user, str, list, C1617L7k.A04(this, 156), C1617L7k.A04(this, 157), C1617L7k.A04(this, 158), C1617L7k.A04(this, 159), null, null, null, C1617L7k.A04(this, 160), niuA14, null, null, L82.A01(6), null, MVD.A00, false, false, false));
                            this.A02 = lithoView;
                            return lithoView;
                        }
                        AbstractC1600L6t.A1H();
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
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable thA0Q;
        int i;
        Parcelable.Creator creator;
        ThreadKey threadKey;
        8eU r9;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        int iA02 = 05s.A02(-768484068);
        super.onCreate(bundle);
        this.A01 = Fv8.A0E(this);
        this.A04 = 18m.A0H();
        this.A0E = (RfF) 190.A03(213720);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            MontageBucketPreview montageBucketPreview = null;
            Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(Note.class.getDeclaredField("CREATOR"));
            if (creatorA0P != null) {
                Note noteA0G = Fv9.A0G(bundle2, creatorA0P, Note.class, "note");
                if (noteA0G != null) {
                    this.A05 = noteA0G;
                    Bundle bundle3 = ((Fragment) this).mArguments;
                    if (bundle3 != null) {
                        Object objA0z = AbstractC1601L6u.A0z(User.class);
                        if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                            thA0Q = AbstractC1603L6w.A0i(User.class);
                            i = 90633713;
                        } else {
                            User userA0G = Fv9.A0G(bundle3, creator, User.class, "user");
                            if (userA0G != null) {
                                this.A07 = userA0G;
                                Bundle bundle4 = ((Fragment) this).mArguments;
                                if (bundle4 != null) {
                                    Object objA0z2 = AbstractC1601L6u.A0z(ThreadKey.class);
                                    if (!(objA0z2 instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0z2) == null) {
                                        thA0Q = AbstractC1603L6w.A0i(ThreadKey.class);
                                        i = -1027034629;
                                    } else {
                                        threadKey = (ThreadKey) Fv9.A0G(bundle4, creator3, ThreadKey.class, "thread_key");
                                    }
                                } else {
                                    threadKey = null;
                                }
                                Bundle bundle5 = ((Fragment) this).mArguments;
                                Serializable serializable = bundle5 != null ? bundle5.getSerializable("entry_point") : null;
                                if (!(serializable instanceof 8eU) || (r9 = (8eU) serializable) == null) {
                                    r9 = 8eU.A1E;
                                }
                                Bundle bundle6 = ((Fragment) this).mArguments;
                                this.A09 = bundle6 != null ? bundle6.getString("audience_text") : null;
                                Bundle bundle7 = ((Fragment) this).mArguments;
                                if (bundle7 != null) {
                                    Object objA0z3 = AbstractC1601L6u.A0z(MontageBucketPreview.class);
                                    if (!(objA0z3 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z3) == null) {
                                        thA0Q = AbstractC1603L6w.A0i(MontageBucketPreview.class);
                                        i = -1386548868;
                                    } else {
                                        montageBucketPreview = (MontageBucketPreview) Fv9.A0G(bundle7, creator2, MontageBucketPreview.class, "montage_thread_info");
                                    }
                                }
                                this.A03 = montageBucketPreview;
                                Context contextRequireContext = requireContext();
                                User user = this.A07;
                                if (user == null) {
                                    csz.A0x("user");
                                    throw 0S4.createAndThrow();
                                }
                                this.A06 = new GDF(contextRequireContext, (6WD) null, r9, (UAF) null, threadKey, NavigationTrigger.A05("SelfStatusViewerBottomSheet"), (5LN) null, user, 1zm.A0V, 0Rv.A00, 0, false, false, false);
                                AbstractC1601L6u.A0H(this).A1P(new C5478MqX(this, 5), this, "SelfConsumptionActionSheetFragment");
                                05s.A08(170634793, iA02);
                                return;
                            }
                            thA0Q = 001.A0Q("User required");
                            i = 2044963232;
                        }
                    } else {
                        thA0Q = 001.A0Q("User required");
                        i = 2044963232;
                    }
                } else {
                    thA0Q = 001.A0Q("Note required");
                    i = -1772795404;
                }
            } else {
                thA0Q = AbstractC1603L6w.A0i(Note.class);
                i = 1033191106;
            }
        } else {
            thA0Q = 001.A0Q("Note required");
            i = -1772795404;
        }
        05s.A08(i, iA02);
        throw thA0Q;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-735435419);
        super/*X.551*/.onDestroyView();
        this.A02 = null;
        Dialog dialog = this.A00;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.A00 = null;
        05s.A08(-1804495151, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        Note note = this.A05;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        NHX.A00(this, AbstractC1600L6t.A10(note), LifecycleOwnerKt.getLifecycleScope(this), 12);
    }
}
