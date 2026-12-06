package com.facebook.presence.note.ui.consumption;

import X.001;
import X.081;
import X.0Da;
import X.0YG;
import X.18m;
import X.1DJ;
import X.1Jx;
import X.1PS;
import X.2qm;
import X.4ax;
import X.8eU;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C1617L7k;
import X.C3169Loj;
import X.Fv8;
import X.Fv9;
import X.Gsf;
import X.InterfaceC6737NTf;
import X.QNo;
import X.UAF;
import X.csz;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NoteViewerActionSheetFragment extends MigBottomSheetDialogFragment {
    public InterfaceC6737NTf A00;

    public static final NoteViewerActionSheetFragment A03(8eU r5, UAF uaf, ThreadKey threadKey, 2qm r8, Note note, InterfaceC6737NTf interfaceC6737NTf, User user, int i, boolean z, boolean z2) {
        csz.A0f(user);
        csz.A0g(r5);
        csz.A0m(interfaceC6737NTf);
        NoteViewerActionSheetFragment noteViewerActionSheetFragment = new NoteViewerActionSheetFragment();
        Bundle bundleA06 = 001.A06();
        0Da.A02(bundleA06, threadKey, "thread_key");
        0Da.A02(bundleA06, note, "note");
        0Da.A02(bundleA06, user, "user");
        bundleA06.putSerializable("entry_point", r5);
        bundleA06.putSerializable("notification_type", uaf);
        bundleA06.putSerializable("profile_badge_type", r8);
        bundleA06.putInt("relative_position", i);
        bundleA06.putBoolean("is_chained_viewer", z);
        bundleA06.putBoolean("has_active_story", z2);
        noteViewerActionSheetFragment.setArguments(bundleA06);
        noteViewerActionSheetFragment.A00 = interfaceC6737NTf;
        return noteViewerActionSheetFragment;
    }

    public Gsf A1p() {
        return new QNo(60);
    }

    public void A1v() {
        InterfaceC6737NTf interfaceC6737NTf = this.A00;
        if (interfaceC6737NTf != null) {
            interfaceC6737NTf.ELz();
        }
    }

    public 1Jx A23(1PS r17) throws IllegalAccessException {
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        8eU r8;
        2qm r6;
        csz.A0n(r17);
        FbUserSession fbUserSessionA0E = Fv8.A0E(this);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        4ax r13 = (4ax) 1DJ.A06(fbUserSessionA0E, 131103);
        0YG parentFragmentManager = getParentFragmentManager();
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle != null) {
            Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(ThreadKey.class.getDeclaredField("CREATOR"));
            if (creatorA0P == null) {
                throw AbstractC1603L6w.A0i(ThreadKey.class);
            }
            ThreadKey threadKeyA0G = Fv9.A0G(bundle, creatorA0P, ThreadKey.class, "thread_key");
            if (threadKeyA0G != null) {
                Bundle bundle2 = ((Fragment) this).mArguments;
                if (bundle2 != null) {
                    Object objA0z = AbstractC1601L6u.A0z(Note.class);
                    if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                        throw AbstractC1603L6w.A0i(Note.class);
                    }
                    Note noteA0G = Fv9.A0G(bundle2, creator, Note.class, "note");
                    if (noteA0G != null) {
                        Bundle bundle3 = ((Fragment) this).mArguments;
                        if (bundle3 != null) {
                            Object objA0z2 = AbstractC1601L6u.A0z(User.class);
                            if (!(objA0z2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z2) == null) {
                                throw AbstractC1603L6w.A0i(User.class);
                            }
                            User userA0G = Fv9.A0G(bundle3, creator2, User.class, "user");
                            if (userA0G != null) {
                                Bundle bundle4 = ((Fragment) this).mArguments;
                                if (bundle4 == null || (r8 = 081.A00(bundle4, 8eU.class, "entry_point")) == null) {
                                    throw 001.A0Q("Entry point required");
                                }
                                Bundle bundle5 = ((Fragment) this).mArguments;
                                UAF uaf = bundle5 != null ? (UAF) 081.A00(bundle5, UAF.class, "notification_type") : null;
                                Bundle bundle6 = ((Fragment) this).mArguments;
                                if (bundle6 == null || (r6 = 081.A00(bundle6, 2qm.class, "profile_badge_type")) == null) {
                                    throw 001.A0Q("Profile badge type required");
                                }
                                Bundle bundle7 = ((Fragment) this).mArguments;
                                int i = bundle7 != null ? bundle7.getInt("relative_position") : 0;
                                Bundle bundle8 = ((Fragment) this).mArguments;
                                boolean z = bundle8 != null ? bundle8.getBoolean("is_chained_viewer") : false;
                                Bundle bundle9 = ((Fragment) this).mArguments;
                                boolean z2 = bundle9 != null ? bundle9.getBoolean("has_active_story") : false;
                                InterfaceC6737NTf interfaceC6737NTf = this.A00;
                                C1617L7k c1617L7kA04 = C1617L7k.A04(this, 117);
                                csz.A0e(migColorSchemeA0H);
                                csz.A0q(r13, 13);
                                C3169Loj c3169Loj = new C3169Loj();
                                c3169Loj.A04 = fbUserSessionA0E;
                                c3169Loj.A01 = parentFragmentManager;
                                c3169Loj.A05 = threadKeyA0G;
                                c3169Loj.A08 = noteA0G;
                                c3169Loj.A0B = userA0G;
                                c3169Loj.A02 = r8;
                                c3169Loj.A03 = uaf;
                                c3169Loj.A06 = r6;
                                c3169Loj.A00 = i;
                                c3169Loj.A0E = z;
                                c3169Loj.A0D = z2;
                                c3169Loj.A07 = migColorSchemeA0H;
                                c3169Loj.A0A = interfaceC6737NTf;
                                c3169Loj.A09 = r13;
                                c3169Loj.A0C = c1617L7kA04;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c3169Loj;
                            }
                        }
                        throw 001.A0Q("User required");
                    }
                }
                throw 001.A0Q("Note required");
            }
        }
        throw 001.A0Q("ThreadKey required");
    }

    public final void A25(0YG r3) {
        if (r3.A1W() || r3.A0B || r3.A0a("NotesViewerActionSheetFragment") != null) {
            return;
        }
        A1L(r3, "NotesViewerActionSheetFragment");
    }
}
