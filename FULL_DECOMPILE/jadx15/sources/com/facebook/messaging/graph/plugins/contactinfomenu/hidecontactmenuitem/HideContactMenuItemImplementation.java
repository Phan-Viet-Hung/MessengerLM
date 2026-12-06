package com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem;

import X.001;
import X.0YG;
import X.18j;
import X.18l;
import X.18w;
import X.195;
import X.19I;
import X.1EB;
import X.1i4;
import X.2lF;
import X.3FW;
import X.4HX;
import X.62T;
import X.7Gy;
import X.7J0;
import X.7Nj;
import X.C4923Mds;
import X.Fv6;
import X.JYT;
import X.Nc0;
import X.PBb;
import X.csz;
import X.eSf;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class HideContactMenuItemImplementation {
    public int A00;
    public Context A01;
    public 0YG A02;
    public 3FW A03;
    public FbUserSession A04;
    public 19I A05;
    public 62T A06;
    public MontageBucketPreview A07;
    public Note A08;
    public User A09;
    public String A0A;

    public static final PBb A00(Context context) {
        csz.A0n(context);
        HashSet hashSetA13 = 001.A13();
        String string = context.getString(2132021470);
        return new PBb(1i4.A2r, context.getString(2132021456), string, 4HX.A0o("icon", hashSetA13, hashSetA13), 8, true);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:52:0x011b  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public final void A01() {
        String strA00;
        String strA01;
        String strA02;
        0YG r2;
        int i;
        3FW r12;
        eSf esf;
        String str;
        MontageBucketPreview montageBucketPreview = this.A07;
        7J0 r7 = montageBucketPreview != null ? new 7J0(montageBucketPreview) : null;
        Note note = this.A08;
        7Nj r6 = note != null ? new 7Nj(note.A05) : null;
        7Gy r3 = this.A06;
        if (r3 != null) {
            long j = 0;
            boolean z = r3 instanceof 7Gy;
            2lF r8 = (2lF) 195.A02(180265);
            FbUserSession fbUserSession = this.A04;
            if (z) {
                7Gy r4 = r3;
                User userA08 = r4.A08();
                if (userA08 != null && (str = userA08.A18) != null) {
                    j = Long.parseLong(str);
                }
                2lF.A08(fbUserSession, r4.A04, r6, r7, r8, this.A00, j, r4.A0A(), r4.A0F);
            } else {
                2lF.A08(fbUserSession, (RankingLoggingItem) null, r6, r7, r8, this.A00, r3.C7E().A05, false, false);
            }
        }
        19I.A0H(this.A05);
        Context context = this.A01;
        User user = this.A09;
        FbUserSession fbUserSession2 = this.A04;
        Fv6.A1X(context, user, fbUserSession2);
        18w r9 = 18w.A00(131424);
        18w r10 = 18w.A00(246847);
        1EB.A00(context, 116078);
        String str2 = this.A0A;
        switch (str2.hashCode()) {
            case -1573191092:
                strA00 = Nc0.A00(552);
                if (str2.equals(strA00)) {
                    strA02 = 18j.A00(439);
                    r2 = this.A02;
                    i = this.A00;
                    r12 = this.A03;
                    if (r12 != null) {
                        throw 18l.A0W();
                    }
                    csz.A0q(r2, 0);
                    r10.get();
                    esf = new eSf(context, fbUserSession2, user, 0);
                    if (JYT.A00()) {
                        r9.get();
                        C4923Mds.A00(context, r12, fbUserSession2, null, esf, user, strA02, i);
                        return;
                    } else {
                        HideContactNuxFragment hideContactNuxFragmentA03 = HideContactNuxFragment.A03(r12, user, strA02, i);
                        hideContactNuxFragmentA03.A04 = esf;
                        hideContactNuxFragmentA03.A03 = null;
                        hideContactNuxFragmentA03.A1L(r2, "hide_contact_confirmation_nux_fragment");
                        return;
                    }
                }
                return;
            case -1329370001:
                strA01 = Nc0.A00(191);
                if (!str2.equals(strA01)) {
                    return;
                }
                strA02 = "inbox_tray";
                r2 = this.A02;
                i = this.A00;
                r12 = this.A03;
                if (r12 != null) {
                    throw 18l.A0W();
                }
                csz.A0q(r2, 0);
                r10.get();
                esf = new eSf(context, fbUserSession2, user, 0);
                if (JYT.A00()) {
                    r9.get();
                    C4923Mds.A00(context, r12, fbUserSession2, null, esf, user, strA02, i);
                    return;
                } else {
                    HideContactNuxFragment hideContactNuxFragmentA04 = HideContactNuxFragment.A03(r12, user, strA02, i);
                    hideContactNuxFragmentA04.A04 = esf;
                    hideContactNuxFragmentA04.A03 = null;
                    hideContactNuxFragmentA04.A1L(r2, "hide_contact_confirmation_nux_fragment");
                    return;
                }
            case 379114192:
                strA00 = Nc0.A00(594);
                if (str2.equals(strA00)) {
                    strA02 = 18j.A00(439);
                    r2 = this.A02;
                    i = this.A00;
                    r12 = this.A03;
                    if (r12 != null) {
                        throw 18l.A0W();
                    }
                    csz.A0q(r2, 0);
                    r10.get();
                    esf = new eSf(context, fbUserSession2, user, 0);
                    if (JYT.A00()) {
                        r9.get();
                        C4923Mds.A00(context, r12, fbUserSession2, null, esf, user, strA02, i);
                        return;
                    } else {
                        HideContactNuxFragment hideContactNuxFragmentA05 = HideContactNuxFragment.A03(r12, user, strA02, i);
                        hideContactNuxFragmentA05.A04 = esf;
                        hideContactNuxFragmentA05.A03 = null;
                        hideContactNuxFragmentA05.A1L(r2, "hide_contact_confirmation_nux_fragment");
                        return;
                    }
                }
                return;
            case 468594311:
                if (str2.equals(Nc0.A00(636))) {
                    strA02 = 18j.A00(1056);
                    r2 = this.A02;
                    i = this.A00;
                    r12 = this.A03;
                    if (r12 != null) {
                        throw 18l.A0W();
                    }
                    csz.A0q(r2, 0);
                    r10.get();
                    esf = new eSf(context, fbUserSession2, user, 0);
                    if (JYT.A00()) {
                        r9.get();
                        C4923Mds.A00(context, r12, fbUserSession2, null, esf, user, strA02, i);
                        return;
                    } else {
                        HideContactNuxFragment hideContactNuxFragmentA06 = HideContactNuxFragment.A03(r12, user, strA02, i);
                        hideContactNuxFragmentA06.A04 = esf;
                        hideContactNuxFragmentA06.A03 = null;
                        hideContactNuxFragmentA06.A1L(r2, "hide_contact_confirmation_nux_fragment");
                        return;
                    }
                }
                return;
            case 1678663270:
                strA01 = "story_preview_long_click";
                if (!str2.equals(strA01)) {
                    return;
                }
                strA02 = "inbox_tray";
                r2 = this.A02;
                i = this.A00;
                r12 = this.A03;
                if (r12 != null) {
                    throw 18l.A0W();
                }
                csz.A0q(r2, 0);
                r10.get();
                esf = new eSf(context, fbUserSession2, user, 0);
                if (JYT.A00()) {
                    r9.get();
                    C4923Mds.A00(context, r12, fbUserSession2, null, esf, user, strA02, i);
                    return;
                } else {
                    HideContactNuxFragment hideContactNuxFragmentA07 = HideContactNuxFragment.A03(r12, user, strA02, i);
                    hideContactNuxFragmentA07.A04 = esf;
                    hideContactNuxFragmentA07.A03 = null;
                    hideContactNuxFragmentA07.A1L(r2, "hide_contact_confirmation_nux_fragment");
                    return;
                }
            case 1852541173:
                if (!str2.equals(Nc0.A00(190))) {
                    return;
                }
                strA02 = "inbox_tray";
                r2 = this.A02;
                i = this.A00;
                r12 = this.A03;
                if (r12 != null) {
                    throw 18l.A0W();
                }
                csz.A0q(r2, 0);
                r10.get();
                esf = new eSf(context, fbUserSession2, user, 0);
                if (JYT.A00()) {
                    r9.get();
                    C4923Mds.A00(context, r12, fbUserSession2, null, esf, user, strA02, i);
                    return;
                } else {
                    HideContactNuxFragment hideContactNuxFragmentA08 = HideContactNuxFragment.A03(r12, user, strA02, i);
                    hideContactNuxFragmentA08.A04 = esf;
                    hideContactNuxFragmentA08.A03 = null;
                    hideContactNuxFragmentA08.A1L(r2, "hide_contact_confirmation_nux_fragment");
                    return;
                }
            default:
                return;
        }
    }
}
