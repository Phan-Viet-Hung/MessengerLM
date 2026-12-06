package com.facebook.presence.note.settings.ui;

import X.001;
import X.002;
import X.02y;
import X.04M;
import X.0MK;
import X.0Rv;
import X.0Up;
import X.0V3;
import X.18k;
import X.18l;
import X.19I;
import X.19h;
import X.1B2;
import X.1DJ;
import X.1HI;
import X.1nX;
import X.2OW;
import X.2lG;
import X.393;
import X.39B;
import X.4aA;
import X.5Bx;
import X.5KX;
import X.7Br;
import X.8eU;
import X.8iT;
import X.C1617L7k;
import X.C1790LFh;
import X.C2422Lbj;
import X.C2545LeT;
import X.C5839MwN;
import X.C5841MwP;
import X.InterfaceC6728NSw;
import X.NGG;
import X.NGT;
import X.csz;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.util.NotesCustomAudienceParser;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesSettingsCreationController {
    public NotesAudienceControlType A00;
    public List A01;
    public boolean A02;
    public final FbUserSession A04;
    public final 5KX A05;
    public final 19I A06;
    public final 19I A08;
    public final 19I A0A;
    public final InputMethodManager A0D;
    public final Fragment A0E;
    public final 19I A09 = 19h.A00(98853);
    public final 19I A0B = 19h.A00(98874);
    public final 19I A07 = 19h.A00(100166);
    public final 0V3 A0C = C1617L7k.A03(this, 115);
    public boolean A03 = true;

    public NotesSettingsCreationController(InputMethodManager inputMethodManager, Fragment fragment, FbUserSession fbUserSession, 5KX r6) {
        this.A04 = fbUserSession;
        this.A0D = inputMethodManager;
        this.A05 = r6;
        this.A0E = fragment;
        this.A06 = 1DJ.A01(fbUserSession, 131104);
        this.A0A = 1DJ.A01(fbUserSession, 131125);
        this.A08 = 1DJ.A01(fbUserSession, 100038);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C2422Lbj A00(Context context, NotesAudienceControlType notesAudienceControlType, int i, boolean z) throws 0Up {
        int i2;
        int i3;
        switch (notesAudienceControlType.ordinal()) {
            case 0:
                i2 = 2132033281;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i2 = 2132033273;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i2 = 2132033276;
                break;
            case 3:
                i2 = 2132033285;
                break;
            case 4:
                i2 = 2132033288;
                break;
            case 5:
                i2 = 2132033268;
                break;
            default:
                throw 18k.A1A();
        }
        if (notesAudienceControlType == NotesAudienceControlType.CONTACTS) {
            i3 = 2132033311;
            if (z) {
                i3 = 2132038449;
            }
        } else {
            i3 = 2132033312;
            if (z) {
                i3 = 2132038450;
            }
        }
        String string = context.getString(i2);
        String string2 = context.getString(i3);
        C2422Lbj c2422Lbj = new C2422Lbj();
        c2422Lbj.A01 = notesAudienceControlType;
        c2422Lbj.A02 = string;
        c2422Lbj.A03 = string2;
        c2422Lbj.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2422Lbj;
    }

    public static final NotesAudienceControlType A01(NotesSettingsCreationController notesSettingsCreationController) {
        NotesAudienceControlType notesAudienceControlType = notesSettingsCreationController.A00;
        return (notesAudienceControlType == null || A03(notesSettingsCreationController)) ? ((8iT) 19I.A0F(notesSettingsCreationController.A0A)).A03(notesSettingsCreationController.A02, notesSettingsCreationController.A03) : notesAudienceControlType;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    public static final Object A02(Context context, NotesSettingsCreationController notesSettingsCreationController, 5Bx r13, int i, boolean z) {
        NGG ngg;
        02y r6;
        int i2 = i;
        Context context2 = context;
        if (r13 instanceof NGG) {
            ngg = (NGG) r13;
            if (ngg.$t == 2) {
                int i3 = ngg.A01;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    ngg.A01 = i3 - Integer.MIN_VALUE;
                } else {
                    ngg = new NGG(notesSettingsCreationController, r13, 2);
                }
            } else {
                ngg = new NGG(notesSettingsCreationController, r13, 2);
            }
        } else {
            ngg = new NGG(notesSettingsCreationController, r13, 2);
        }
        Object objAow = ngg.A05;
        1HI r2 = 1HI.A02;
        int i4 = ngg.A01;
        if (i4 == 0) {
            04M.A01(objAow);
            InterfaceC6728NSw interfaceC6728NSw = (InterfaceC6728NSw) 19I.A0F(notesSettingsCreationController.A08);
            NotesAudienceListType notesAudienceListType = NotesAudienceListType.ALLOWLIST;
            ngg.A02 = context;
            ngg.A00 = i;
            ngg.A06 = z;
            ngg.A01 = 1;
            objAow = interfaceC6728NSw.Aow(notesAudienceListType, ngg);
            if (objAow != r2) {
            }
            return r2;
        }
        if (i4 == 1) {
            z = ngg.A06;
            i2 = ngg.A00;
            context2 = (Context) ngg.A02;
            04M.A01(objAow);
        } else {
            if (i4 != 2) {
                throw 18k.A0i();
            }
            z = ngg.A06;
            i2 = ngg.A00;
            context2 = (Context) ngg.A02;
            04M.A01(objAow);
        }
        r6 = (02y) objAow;
        if (r6 != null) {
            String str = (String) r6.first;
            String str2 = (String) r6.second;
            NotesAudienceControlType notesAudienceControlType = NotesAudienceControlType.CUSTOM;
            csz.A0q(str, 1);
            csz.A0q(str2, 2);
            C2422Lbj c2422Lbj = new C2422Lbj();
            c2422Lbj.A01 = notesAudienceControlType;
            c2422Lbj.A02 = str;
            c2422Lbj.A03 = str2;
            c2422Lbj.A00 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2422Lbj;
        }
        return notesSettingsCreationController.A04(context2, z);
        List list = (List) objAow;
        if (list != null) {
            notesSettingsCreationController.A01 = list;
        }
        if (z) {
            return A00(context2, NotesAudienceControlType.CUSTOM, i2, true);
        }
        if (list != null) {
            ImmutableList.Builder builderA0q = 7Br.A0q();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                builderA0q.add(UserKey.A00(7Br.A0w(002.A09(it))));
            }
            NotesCustomAudienceParser notesCustomAudienceParser = (NotesCustomAudienceParser) 19I.A0F(notesSettingsCreationController.A07);
            FbUserSession fbUserSession = notesSettingsCreationController.A04;
            ImmutableList immutableListA00 = 393.A00(builderA0q);
            ngg.A02 = context2;
            ngg.A03 = null;
            ngg.A04 = null;
            ngg.A00 = i2;
            ngg.A06 = z;
            ngg.A01 = 2;
            objAow = notesCustomAudienceParser.A01(context2, fbUserSession, immutableListA00, ngg, false, z);
            if (objAow != r2) {
                z = false;
                r6 = (02y) objAow;
                if (r6 != null) {
                    String str3 = (String) r6.first;
                    String str4 = (String) r6.second;
                    NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.CUSTOM;
                    csz.A0q(str3, 1);
                    csz.A0q(str4, 2);
                    C2422Lbj c2422Lbj2 = new C2422Lbj();
                    c2422Lbj2.A01 = notesAudienceControlType2;
                    c2422Lbj2.A02 = str3;
                    c2422Lbj2.A03 = str4;
                    c2422Lbj2.A00 = i2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2422Lbj2;
                }
            }
            return r2;
        }
        return notesSettingsCreationController.A04(context2, z);
    }

    public static final boolean A03(NotesSettingsCreationController notesSettingsCreationController) {
        boolean zA06 = ((8iT) 19I.A0F(notesSettingsCreationController.A0A)).A06();
        if (zA06) {
            notesSettingsCreationController.A00 = null;
        }
        return zA06;
    }

    public C2422Lbj A04(Context context, boolean z) {
        csz.A0n(context);
        String string = context.getString(2132033281);
        String string2 = context.getString(z ? 2132038450 : 2132033312);
        int iA01 = ((8iT) 19I.A0F(this.A0A)).A01();
        C2422Lbj c2422Lbj = new C2422Lbj();
        c2422Lbj.A01 = null;
        c2422Lbj.A02 = string;
        c2422Lbj.A03 = string2;
        c2422Lbj.A00 = iA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2422Lbj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public NotesAudienceListType A05(NotesAudienceControlType notesAudienceControlType) throws 0Up {
        switch (notesAudienceControlType.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                8iT r0 = (8iT) 19I.A0F(this.A0A);
                NotesAudienceListType notesAudienceListType = NotesAudienceListType.BLOCKLIST;
                if (r0.A02(notesAudienceListType) > 0) {
                    return notesAudienceListType;
                }
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return NotesAudienceListType.ALLOWLIST;
            case 3:
            case 4:
            case 5:
                return null;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public Object A06(Context context, 5Bx r6, boolean z) {
        boolean z2;
        NotesAudienceControlType notesAudienceControlTypeA01 = A01(this);
        if (z) {
            z2 = 18k.A1Y(19I.A09(this.A0B), 2378185531402890769L);
        }
        if (z && !z2 && notesAudienceControlTypeA01 == NotesAudienceControlType.CONTACTS) {
            notesAudienceControlTypeA01 = NotesAudienceControlType.FRIENDS;
        }
        int iA01 = ((8iT) 19I.A0F(this.A0A)).A01();
        return notesAudienceControlTypeA01 == NotesAudienceControlType.CUSTOM ? A02(context, this, r6, iA01, z) : A00(context, notesAudienceControlTypeA01, iA01, z);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    public Object A07(5Bx r6) {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 0) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(this, r6, 0);
                }
            } else {
                ngt = new NGT(this, r6, 0);
            }
        } else {
            ngt = new NGT(this, r6, 0);
        }
        Object objAow = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(objAow);
            InterfaceC6728NSw interfaceC6728NSw = (InterfaceC6728NSw) 19I.A0F(this.A08);
            NotesAudienceListType notesAudienceListType = NotesAudienceListType.ALLOWLIST;
            ngt.A00 = 1;
            objAow = interfaceC6728NSw.Aow(notesAudienceListType, ngt);
            if (objAow == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objAow);
        }
        List list = (List) objAow;
        if (list == null) {
            return C5841MwP.A00;
        }
        this.A01 = list;
        if (list.isEmpty()) {
            return C5839MwN.A00;
        }
        int size = list.size();
        C2545LeT c2545LeT = new C2545LeT();
        c2545LeT.A00 = size;
        if (size <= 0) {
            throw 001.A0N();
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2545LeT;
    }

    public List A08() {
        1nX r3 = 39B.A05();
        19I.A0H(this.A09);
        FbUserSession fbUserSession = this.A04;
        if (18k.A1Y(18l.A0M(fbUserSession), 72339876473475488L)) {
            r3.add(NotesAudienceControlType.PUBLIC);
        }
        r3.add(NotesAudienceControlType.FRIENDS);
        0MK r1 = this.A0B.A00;
        if (((2OW) r1.get()).A07(fbUserSession)) {
            r3.add(NotesAudienceControlType.CLOSE_FRIENDS);
        }
        r3.add(NotesAudienceControlType.CUSTOM);
        r1.get();
        if (18k.A1Y(1B2.A06(), 2378185531402890769L)) {
            r3.add(NotesAudienceControlType.CONTACTS);
        }
        return 39B.A07(r3);
    }

    public boolean A09(2lG r6, 8eU r7, Integer num, Long l, boolean z) {
        IBinder windowToken;
        View view = this.A0E.mView;
        if (view == null || (windowToken = view.getWindowToken()) == null) {
            return false;
        }
        this.A0D.hideSoftInputFromWindow(windowToken, 0);
        0MK r1 = this.A06.A00;
        ((4aA) r1.get()).A07(0);
        ((4aA) r1.get()).A07(23);
        5KX r3 = this.A05;
        if (!r3.E4M()) {
            return false;
        }
        C1790LFh c1790LFh = new C1790LFh();
        Bundle bundleA06 = 001.A06();
        bundleA06.putSerializable("original_entrypoint_key", r7);
        bundleA06.putSerializable("action_context_button_entrypoint_key", r6);
        bundleA06.putSerializable("previous_note_id_key", l);
        bundleA06.putBoolean("is_status", z);
        if (num != null) {
            bundleA06.putInt("close_friends_list_size", num.intValue());
        }
        c1790LFh.setArguments(bundleA06);
        r3.FtW(c1790LFh, 0Rv.A0j, "NotesPreferenceFragment");
        return true;
    }

    public boolean A0A(NotesAudienceControlType notesAudienceControlType) {
        if (this.A00 != null || A03(this) || (!(notesAudienceControlType != NotesAudienceControlType.CLOSE_FRIENDS || this.A02 || ((2OW) 19I.A0F(this.A0B)).A07(this.A04)) || (notesAudienceControlType == NotesAudienceControlType.CONTACTS && !this.A03))) {
            return false;
        }
        this.A00 = notesAudienceControlType;
        return true;
    }
}
