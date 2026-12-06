package X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.tabs.creation.SocialMessengerCreationDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragmentConfig;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MwQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5842MwQ implements InterfaceC0780KpV {
    public final 19I A00 = 19H.A00(213003);
    public final 19I A03 = 19h.A00(98874);
    public final 19I A02 = 19h.A00(131450);
    public final 19I A01 = 19h.A00(131446);

    public static void A00(2lT r4) {
        2lT.A02(r4).A01(r4.A03, r4.A04, null);
    }

    public final void A01(FbUserSession fbUserSession, 5KX r10, String str) {
        E8K(null, 8eU.A0G, MsgrNoteEntryPoint.A01, fbUserSession, r10, null, str);
    }

    @Override // X.InterfaceC0780KpV
    public void E8I(View view, 2lG r24, 8eU r25, MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession) {
        InputMethodManager inputMethodManager;
        LifecycleOwner lifecycleOwner;
        csz.A0n(fbUserSession);
        csz.A0f(msgrNoteEntryPoint);
        if (((1mJ) 19I.A0F(this.A00)).A03(fbUserSession, 113)) {
            NMU nmu = new NMU(7, r24, view, r25, fbUserSession, msgrNoteEntryPoint, this);
            5KX r4 = 2C2.A01(view);
            if (r4 != null && 18k.A1Y(19I.A09(this.A03), 72344828617836204L) && !r4.E4M()) {
                if (view == null || (lifecycleOwner = ViewTreeLifecycleOwner.get(view)) == null || 18l.A0F(lifecycleOwner) == Lifecycle.State.DESTROYED) {
                    0sS.A0F("NoteStatusCreationLauncher", "Dropping note creation launch: host saved its state and has no live lifecycle");
                    return;
                } else {
                    lifecycleOwner.getLifecycle().addObserver(new PRV(view, nmu, 2));
                    return;
                }
            }
            boolean zA09 = ((2OW) 19I.A0F(this.A03)).A09(fbUserSession);
            R4O r4o = zA09 ? R4O.A04 : R4O.A02;
            C2520LdV c2520LdV = new C2520LdV(r24, r25, msgrNoteEntryPoint, null);
            if (view != null && !1WZ.A00(view.getContext())) {
                5KX r5 = 2C2.A00(view);
                if (Rp2.A01(fbUserSession, r4o, false, false) && r5.E4M()) {
                    SocialMessengerCreationDialogFragment socialMessengerCreationDialogFragment = new SocialMessengerCreationDialogFragment();
                    Bundle bundleA06 = ((Fragment) socialMessengerCreationDialogFragment).mArguments;
                    if (bundleA06 == null) {
                        bundleA06 = 001.A06();
                    }
                    bundleA06.putString(4HV.A00(672), r4o.name());
                    c2520LdV.A01(bundleA06);
                    0Da.A02(bundleA06, (Parcelable) null, QJC.A00(35));
                    socialMessengerCreationDialogFragment.setArguments(bundleA06);
                    r5.Ft5(socialMessengerCreationDialogFragment, QJC.A00(134));
                    return;
                }
            }
            if (!zA09) {
                19I.A0H(this.A01);
                5KX r3 = 2C2.A00(view);
                NotesCreationFragment notesCreationFragmentA00 = AbstractC4498MRy.A00(r24, r25, msgrNoteEntryPoint, null, MAq.STANDALONE, false, false);
                notesCreationFragmentA00.A0X = null;
                notesCreationFragmentA00.A0R = null;
                r3.FtW(notesCreationFragmentA00, 0Rv.A0j, "NotesCreationFragment");
                return;
            }
            19I.A0H(this.A02);
            if (view != null) {
                Object systemService = view.getContext().getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    Fv7.A19(view, inputMethodManager);
                }
            }
            C1791LFi.A0E(2C2.A00(view), new StatusComposerFragmentConfig(r24, r25, msgrNoteEntryPoint, null, null, null, null, null, null, false, false, false, false, false));
        }
    }

    @Override // X.InterfaceC0780KpV
    public void E8J(Fragment fragment, 2lG r25, 8eU r26, MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession, Note note, Function0 function0, Function0 function1) {
        csz.A0n(fbUserSession);
        csz.A0o(fragment);
        if (fragment.isAdded() && ((1mJ) 19I.A0F(this.A00)).A03(fbUserSession, 113)) {
            boolean zA09 = ((2OW) 19I.A0F(this.A03)).A09(fbUserSession);
            if (Rp2.A00(fragment, fbUserSession, (53l) null, (RiR) null, (note == null && zA09) ? R4O.A04 : R4O.A02, new C2520LdV(r25, r26, msgrNoteEntryPoint, null), note, (String) null)) {
                ((MZ7) 19I.A0F(this.A02)).A00(fragment, function0, function1);
                return;
            }
            if (zA09 && note == null) {
                ((MZ7) 19I.A0F(this.A02)).A00(fragment, function0, function1);
                C1791LFi.A0E(2C2.A00(fragment.requireView()), new StatusComposerFragmentConfig(r25, r26, msgrNoteEntryPoint, note, null, null, null, null, null, false, false, false, false, false));
            } else {
                19I.A0H(this.A01);
                C4928Mdy.A00(fragment, r25, r26, msgrNoteEntryPoint, note, function0, function1);
            }
        }
    }

    @Override // X.InterfaceC0780KpV
    public void E8K(View view, 8eU r25, MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession, 5KX r28, Integer num, String str) {
        CharSequence contentDescription;
        csz.A0n(fbUserSession);
        csz.A0o(r28);
        if (((1mJ) 19I.A0F(this.A00)).A03(fbUserSession, 113)) {
            0MK r6 = this.A03.A00;
            r6.get();
            if (18k.A1Y(1B2.A06(), 72344828617836204L) && !r28.E4M()) {
                0sS.A0F("NoteStatusCreationLauncher", "Dropping note creation launch: host saved its state and has no lifecycle here");
                return;
            }
            boolean zA09 = ((2OW) r6.get()).A09(fbUserSession);
            if (Rp2.A00.A03(fbUserSession, r28, zA09 ? R4O.A04 : R4O.A02, new C2520LdV(null, r25, msgrNoteEntryPoint, str), num)) {
                return;
            }
            if (zA09) {
                19I.A0H(this.A02);
                C1791LFi.A0E(r28, new StatusComposerFragmentConfig(null, r25, msgrNoteEntryPoint, null, num, str, null, null, null, false, false, false, false, false));
                return;
            }
            19I.A0H(this.A01);
            NotesCreationFragment notesCreationFragmentA00 = AbstractC4498MRy.A00(null, r25, msgrNoteEntryPoint, null, MAq.STANDALONE, false, false);
            String string = null;
            notesCreationFragmentA00.A0X = view != null ? 18k.A10(view) : null;
            if (view != null && (contentDescription = view.getContentDescription()) != null) {
                string = contentDescription.toString();
            }
            notesCreationFragmentA00.A0R = string;
            r28.FtW(notesCreationFragmentA00, 0Rv.A0j, "NotesCreationFragment");
        }
    }
}
