package com.facebook.presence.note.ui.nux.controller;

import X.001;
import X.04M;
import X.0YG;
import X.18k;
import X.18l;
import X.18n;
import X.190;
import X.19I;
import X.1HI;
import X.5Bx;
import X.AbstractC4854Mcl;
import X.C1663L9e;
import X.C4350MLv;
import X.C5478MqX;
import X.EnumC4071MAr;
import X.EnumC4131MDa;
import X.Gq9;
import X.MKB;
import X.NSM;
import X.csz;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.note.ui.nux.launcher.NotesMigNuxBottomSheet;
import com.facebook.presence.note.ui.nux.model.NuxStatus;
import com.facebook.presence.note.ui.shared.NotesNuxStatusManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesNuxController {
    public FbUserSession A00;
    public 19I A01;
    public 19I A02;
    public 19I A03;

    public static final void A00(Fragment fragment) {
        if (!(fragment instanceof NSM)) {
            throw 001.A0O("Fragment must implement NotesNuxResultHandler");
        }
        fragment.getChildFragmentManager().A1P(new C5478MqX(fragment, 9), fragment, "notes_nux_result_key");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v29 */
    public final Object A01(Fragment fragment, EnumC4071MAr enumC4071MAr, List list, 5Bx r16, Function1 function1) {
        C1663L9e c1663L9e;
        NotesNuxStatusManager notesNuxStatusManager;
        Object obj;
        Iterator it;
        NuxStatus nuxStatus;
        String str;
        Object next;
        EnumC4131MDa enumC4131MDa;
        int iA1W;
        Object obj2;
        if (Settings.enabled("growth")) {
            return Boolean.FALSE;
        }
        Function1 function2 = function1;
        if (r16 instanceof C1663L9e) {
            c1663L9e = (C1663L9e) r16;
            if (c1663L9e.$t == 2) {
                int i = c1663L9e.A01;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c1663L9e.A01 = i - Integer.MIN_VALUE;
                } else {
                    c1663L9e = new C1663L9e(this, r16, 2);
                }
            } else {
                c1663L9e = new C1663L9e(this, r16, 2);
            }
        } else {
            c1663L9e = new C1663L9e(this, r16, 2);
        }
        Object objA01 = c1663L9e.A04;
        1HI r3 = 1HI.A02;
        int i2 = c1663L9e.A01;
        boolean z = false;
        if (i2 == 0) {
            04M.A01(objA01);
            19I.A0H(this.A02);
            FbUserSession fbUserSession = this.A00;
            if (!18k.A1Y(18k.A0X(fbUserSession, 0), 72339876476031406L)) {
                Context contextRequireContext = fragment.requireContext();
                190.A03(213722);
                notesNuxStatusManager = new NotesNuxStatusManager();
                notesNuxStatusManager.A00 = fbUserSession;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = enumC4071MAr;
                if (list == null) {
                    List listA02 = A02(enumC4071MAr);
                    c1663L9e.A02 = fragment;
                    c1663L9e.A03 = enumC4071MAr;
                    c1663L9e.A05 = null;
                    c1663L9e.A06 = function2;
                    c1663L9e.A07 = contextRequireContext;
                    c1663L9e.A08 = notesNuxStatusManager;
                    c1663L9e.A01 = 1;
                    objA01 = notesNuxStatusManager.A01(listA02, c1663L9e);
                    obj2 = enumC4071MAr;
                    if (objA01 == r3) {
                        return r3;
                    }
                    list = (List) objA01;
                    obj = obj2;
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            nuxStatus = (NuxStatus) it.next();
                            if (nuxStatus.A01) {
                            }
                        }
                    }
                    c1663L9e.A02 = null;
                    c1663L9e.A03 = null;
                    c1663L9e.A05 = null;
                    c1663L9e.A06 = null;
                    c1663L9e.A07 = null;
                    c1663L9e.A08 = null;
                    c1663L9e.A09 = null;
                    c1663L9e.A0A = null;
                    c1663L9e.A00 = iA1W;
                    c1663L9e.A01 = 2;
                    if (notesNuxStatusManager.A00(enumC4131MDa, c1663L9e) == r3) {
                        return r3;
                    }
                    z = true;
                } else {
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            nuxStatus = (NuxStatus) it.next();
                            if (nuxStatus.A01) {
                            }
                        }
                    }
                    c1663L9e.A02 = null;
                    c1663L9e.A03 = null;
                    c1663L9e.A05 = null;
                    c1663L9e.A06 = null;
                    c1663L9e.A07 = null;
                    c1663L9e.A08 = null;
                    c1663L9e.A09 = null;
                    c1663L9e.A0A = null;
                    c1663L9e.A00 = iA1W;
                    c1663L9e.A01 = 2;
                    if (notesNuxStatusManager.A00(enumC4131MDa, c1663L9e) == r3) {
                        return r3;
                    }
                    z = true;
                }
            }
        } else if (i2 == 1) {
            notesNuxStatusManager = (NotesNuxStatusManager) c1663L9e.A08;
            function2 = (Function1) c1663L9e.A06;
            Object obj3 = c1663L9e.A03;
            fragment = (Fragment) c1663L9e.A02;
            04M.A01(objA01);
            obj2 = obj3;
            list = (List) objA01;
            obj = obj2;
            it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    nuxStatus = (NuxStatus) it.next();
                    if (nuxStatus.A01 && (str = nuxStatus.A00) != null) {
                        Iterator it2 = EnumC4131MDa.A00.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!str.equals(((EnumC4131MDa) next).value));
                        enumC4131MDa = (EnumC4131MDa) next;
                        if (enumC4131MDa != null) {
                            MKB mkb = (MKB) 19I.A0F(this.A01);
                            csz.A0q(obj, 2);
                            AbstractC4854Mcl abstractC4854MclA00 = ((C4350MLv) 19I.A0F(mkb.A01)).A00(enumC4131MDa);
                            if (abstractC4854MclA00 != null && obj == abstractC4854MclA00.A02) {
                                19I.A0H(this.A01);
                                csz.A0q(fragment, 1);
                                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                                Bundle bundleA06 = 001.A06();
                                bundleA06.putSerializable("arg_nux_type", enumC4131MDa);
                                NotesMigNuxBottomSheet notesMigNuxBottomSheet = new NotesMigNuxBottomSheet();
                                notesMigNuxBottomSheet.setArguments(bundleA06);
                                0YG r2 = 18l.A0E(fragment);
                                if (!r2.A1W() && !r2.A0B && r2.A0a("NotesMigNuxBottomSheet") == null) {
                                    notesMigNuxBottomSheet.A1L(r2, "NotesMigNuxBottomSheet");
                                }
                                iA1W = 1;
                                break;
                            }
                            if (function2 != null && (iA1W = 18n.A1W(enumC4131MDa, function2)) != 0) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            c1663L9e.A02 = null;
            c1663L9e.A03 = null;
            c1663L9e.A05 = null;
            c1663L9e.A06 = null;
            c1663L9e.A07 = null;
            c1663L9e.A08 = null;
            c1663L9e.A09 = null;
            c1663L9e.A0A = null;
            c1663L9e.A00 = iA1W;
            c1663L9e.A01 = 2;
            if (notesNuxStatusManager.A00(enumC4131MDa, c1663L9e) == r3) {
                return r3;
            }
            z = true;
        } else {
            if (i2 != 2) {
                throw 18k.A0i();
            }
            int i3 = c1663L9e.A00;
            04M.A01(objA01);
            if (i3 != 0) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public final List A02(EnumC4071MAr enumC4071MAr) {
        csz.A0n(enumC4071MAr);
        EnumC4131MDa[] enumC4131MDaArrValues = EnumC4131MDa.values();
        ArrayList arrayListA0z = 001.A0z();
        for (EnumC4131MDa enumC4131MDa : enumC4131MDaArrValues) {
            AbstractC4854Mcl abstractC4854MclA00 = ((C4350MLv) 19I.A0F(this.A03)).A00(enumC4131MDa);
            if (abstractC4854MclA00 != null && enumC4071MAr == abstractC4854MclA00.A02 && abstractC4854MclA00.A04()) {
                arrayListA0z.add(enumC4131MDa);
            }
        }
        return arrayListA0z;
    }
}
