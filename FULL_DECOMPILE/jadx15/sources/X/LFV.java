package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFV extends 38y {
    public static final String __redex_internal_original_name = "StatusFullScreenSelfConsumptionFragment";
    public FbUserSession A00;
    public 5KX A01;
    public Note A02;
    public GDF A03;
    public User A04;
    public Integer A05;
    public String A06;
    public Function0 A08;
    public LithoView A09;
    public 7aW A0A;
    public boolean A0B;
    public final 0V3 A0D = C1617L7k.A02(0Rv.A0C, this, 167);
    public List A07 = QJa.A00;
    public final C5815Mvz A0C = new C5815Mvz(this, 3);

    public static final LFV A01(UAF uaf, NoteWithUserInfo noteWithUserInfo, String str, Function0 function0, boolean z) {
        LFV lfv = new LFV();
        AbstractC1603L6w.A1A(lfv, noteWithUserInfo, uaf, str, z);
        lfv.A08 = function0;
        return lfv;
    }

    public static final void A02(LFV lfv) {
        2QA c3084LnM;
        LithoView lithoView = lfv.A09;
        if (lithoView != null) {
            User user = lfv.A04;
            if (user != null) {
                Note note = lfv.A02;
                if (note == null) {
                    AbstractC1600L6t.A19();
                } else {
                    MigColorScheme migColorSchemeA0H = 18m.A0H();
                    FbUserSession fbUserSessionA0E = Fv8.A0E(lfv);
                    List list = lfv.A07;
                    C5815Mvz c5815Mvz = lfv.A0C;
                    GDF gdf = lfv.A03;
                    if (gdf == null) {
                        AbstractC1600L6t.A1H();
                    } else {
                        String str = lfv.A06;
                        7Bs.A1O(fbUserSessionA0E, migColorSchemeA0H, list);
                        csz.A0j(c5815Mvz);
                        c3084LnM = new C3084LnM();
                        c3084LnM.A00 = fbUserSessionA0E;
                        c3084LnM.A01 = migColorSchemeA0H;
                        c3084LnM.A05 = user;
                        c3084LnM.A02 = note;
                        c3084LnM.A07 = list;
                        c3084LnM.A04 = c5815Mvz;
                        c3084LnM.A03 = gdf;
                        c3084LnM.A06 = str;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                throw 0S4.createAndThrow();
            }
            c3084LnM = AbstractC1600L6t.A0P();
            lithoView.A12(c3084LnM);
        }
    }

    public static final void A03(LFV lfv, User user) {
        Uis uis = (Uis) 190.A03(180827);
        Context contextRequireContext = lfv.requireContext();
        FbUserSession fbUserSession = lfv.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        uis.A00(contextRequireContext, fbUserSession, (ThreadKey) null, user, "status_full_screen_self_consumption_fragment", (Function0) null, (Function0) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1e(Bundle bundle) throws IllegalAccessException, 0S4 {
        Parcelable.Creator creator;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.A05 = Integer.valueOf((bundle == null || !bundle.containsKey("orientation_before_fragment")) ? activity.getRequestedOrientation() : bundle.getInt("orientation_before_fragment"));
            activity.setRequestedOrientation(1);
        }
        Bundle bundleRequireArguments = requireArguments();
        Parcelable.Creator creatorA0P = AbstractC1602L6v.A0P(User.class.getDeclaredField("CREATOR"));
        if (creatorA0P == null) {
            throw AbstractC1603L6w.A0i(User.class);
        }
        this.A04 = Fv9.A0G(bundleRequireArguments, creatorA0P, User.class, "user");
        Bundle bundleRequireArguments2 = requireArguments();
        Object objA0z = AbstractC1601L6u.A0z(Note.class);
        if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
            throw AbstractC1603L6w.A0i(Note.class);
        }
        Note noteA0G = Fv9.A0G(bundleRequireArguments2, creator, Note.class, "note");
        if (noteA0G == null) {
            throw 001.A0Q("Note required");
        }
        this.A02 = noteA0G;
        requireArguments().getString("audience_text");
        this.A0B = requireArguments().getBoolean("has_active_story");
        UAF serializable = requireArguments().getSerializable("notification_type");
        UAF uaf = serializable instanceof UAF ? serializable : null;
        FbUserSession fbUserSessionA0E = Fv8.A0E(this);
        this.A00 = fbUserSessionA0E;
        if (fbUserSessionA0E == null) {
            18k.A1I();
        } else {
            this.A0A = (7aW) 1DJ.A06(fbUserSessionA0E, 100052);
            Context contextRequireContext = requireContext();
            8eU r8 = uaf != null ? 8eU.A0g : 8eU.A0G;
            User user = this.A04;
            if (user == null) {
                throw 001.A0Q("User required");
            }
            1zm r14 = 1zm.A0V;
            NavigationTrigger navigationTriggerA05 = NavigationTrigger.A05(__redex_internal_original_name);
            boolean z = this.A0B;
            Integer num = 0Rv.A00;
            this.A03 = new GDF(contextRequireContext, (6WD) null, r8, uaf, (ThreadKey) null, navigationTriggerA05, (5LN) null, user, r14, num, 0, false, z, false);
            Note note = this.A02;
            if (note != null) {
                if (!note.A0X) {
                    1G9.A03(num, 1Eu.A00, new NHX(this, AbstractC1600L6t.A10(note), null, 14), LifecycleOwnerKt.getLifecycleScope(this));
                    return;
                }
                return;
            }
            csz.A0x("note");
        }
        throw 0S4.createAndThrow();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1964646091);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A09 = lithoViewA0K;
        05s.A08(-375610429, iA02);
        return lithoViewA0K;
    }

    public void onDestroy() {
        int iA02 = 05s.A02(1352193040);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            FragmentActivity activity2 = getActivity();
            Integer num = this.A05;
            if (num != null) {
                int iIntValue = num.intValue();
                this.A05 = null;
                if (activity2 != null) {
                    activity2.setRequestedOrientation(iIntValue);
                }
            }
        }
        05s.A08(-967172706, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1372436524);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A09 = null;
        05s.A08(1558999916, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onPause() throws 0S4 {
        int iA02 = 05s.A02(2032415022);
        super/*androidx.fragment.app.Fragment*/.onPause();
        Note note = this.A02;
        if (note == null) {
            AbstractC1600L6t.A19();
            throw 0S4.createAndThrow();
        }
        QJa qJa = note.A0R;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : qJa) {
            if (obj instanceof StatusElementModel.StatusMusicElementModel) {
                arrayListA0z.add(obj);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            String strA02 = ((StatusElementModel.StatusMusicElementModel) it.next()).A02();
            if (strA02 != null) {
                arrayListA0z2.add(strA02);
            }
        }
        Iterator it2 = QJb.A1K(arrayListA0z2).iterator();
        while (it2.hasNext()) {
            NotesMusicGrootComponent.Companion.A00(PlayerOrigin.A0O, 001.A0n(it2));
        }
        05s.A08(-714424004, iA02);
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        Integer num = this.A05;
        if (num != null) {
            bundle.putInt("orientation_before_fragment", num.intValue());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A01 = 2C2.A00(view);
        7aW r0 = this.A0A;
        if (r0 == null) {
            csz.A0x("notesTrayReactionManager");
            throw 0S4.createAndThrow();
        }
        r0.A00();
        A02(this);
    }
}
