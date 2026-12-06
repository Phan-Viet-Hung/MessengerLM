package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mmc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5332Mmc {
    public EnumC4240MHp A00;
    public FbUserSession A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public static 0K2 A00(C5332Mmc c5332Mmc) {
        return 1Nf.A00(c5332Mmc.A01).A5Z("close_friends_status_curation_event");
    }

    public static 0K2 A01(C5332Mmc c5332Mmc) {
        return 1Nf.A00(c5332Mmc.A01).A5Z("status_creation");
    }

    public static final EnumC4240MHp A02(MsgrNoteEntryPoint msgrNoteEntryPoint) {
        if (msgrNoteEntryPoint == null) {
            return null;
        }
        MS8 ms8 = MS8.$redex_init_class;
        switch (msgrNoteEntryPoint.ordinal()) {
            case 0:
                return EnumC4240MHp.INBOX_TRAY;
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            default:
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 17:
                return EnumC4240MHp.THREAD_SETTINGS_PROFILE_PICTURE;
            case 3:
                return EnumC4240MHp.ONBOARDING_NUX;
            case 6:
            case 13:
                return EnumC4240MHp.NOTIFICATION;
            case 11:
                return EnumC4240MHp.MIMICRY;
            case 15:
                return EnumC4240MHp.TREP;
            case 16:
                return EnumC4240MHp.THREAD_VIEW_HEADER;
            case 18:
                return EnumC4240MHp.THREAD_LIST_STATUS_POG;
            case 19:
                return EnumC4240MHp.SOCIAL_MESSENGER_CREATION;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00af  */
    public static final EnumC4240MHp A03(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (str != null) {
            String strA0i = Dhg.A0i(str);
            switch (strA0i.hashCode()) {
                case -2094724931:
                    if (strA0i.equals("SOCIAL_MESSENGER_CREATION")) {
                        return EnumC4240MHp.SOCIAL_MESSENGER_CREATION;
                    }
                    break;
                case -1998828314:
                    str2 = "MOODS_STORY_FLOATING_MIMICRY";
                    if (strA0i.equals(str2)) {
                        return EnumC4240MHp.FLOATING_MIMICRY;
                    }
                    break;
                case -1948441888:
                    str4 = "PROFILE_NOTES_BUBBLE";
                    if (strA0i.equals(str4)) {
                        return EnumC4240MHp.FB_PROFILE;
                    }
                    break;
                case -1888886488:
                    str3 = "STORY_MIMICRY";
                    if (strA0i.equals(str3)) {
                        return EnumC4240MHp.MIMICRY;
                    }
                    break;
                case -1554197793:
                    str5 = "NOTE_STORIES_MIDCARD";
                    if (strA0i.equals(str5)) {
                        return EnumC4240MHp.MIDCARD_FROM_POG;
                    }
                    break;
                case -878762652:
                    str3 = "MSGR_MIMICRY";
                    if (strA0i.equals(str3)) {
                        return EnumC4240MHp.MIMICRY;
                    }
                    break;
                case -819194689:
                    if (strA0i.equals("SHARE_SHEET")) {
                        return EnumC4240MHp.SHARE_SHEET;
                    }
                    break;
                case -802295424:
                    str8 = "EXPIRATION_NOTIF";
                    if (strA0i.equals(str8)) {
                        return EnumC4240MHp.NOTIFICATION;
                    }
                    break;
                case -498512968:
                    str6 = "FBM_INBOX";
                    if (strA0i.equals(str6)) {
                        return EnumC4240MHp.FBM_INBOX_TRAY;
                    }
                    break;
                case -366810888:
                    str8 = "LWR_NOTIF";
                    if (strA0i.equals(str8)) {
                        return EnumC4240MHp.NOTIFICATION;
                    }
                    break;
                case 2583465:
                    str7 = "TREP";
                    if (strA0i.equals(str7)) {
                        return EnumC4240MHp.TREP;
                    }
                    break;
                case 443716252:
                    str7 = "TREP_FRIENDLY_FEED";
                    if (strA0i.equals(str7)) {
                        return EnumC4240MHp.TREP;
                    }
                    break;
                case 492377945:
                    str2 = "FLOATING_MIMICRY";
                    if (strA0i.equals(str2)) {
                        return EnumC4240MHp.FLOATING_MIMICRY;
                    }
                    break;
                case 764136608:
                    if (strA0i.equals("NOTE_STORIES_ATS_MIDCARD")) {
                        return EnumC4240MHp.MIDCARD;
                    }
                    break;
                case 929234780:
                    str6 = "MESSAGING_INBOX_IN_BLUE_ACTIVE_NOW";
                    if (strA0i.equals(str6)) {
                        return EnumC4240MHp.FBM_INBOX_TRAY;
                    }
                    break;
                case 965443348:
                    str5 = "NOTE_STORIES_PRODUCTION_POG_MIDCARD";
                    if (strA0i.equals(str5)) {
                        return EnumC4240MHp.MIDCARD_FROM_POG;
                    }
                    break;
                case 971272396:
                    str4 = "STORIESNOTESBUBBLEKCOMPONENT";
                    if (strA0i.equals(str4)) {
                        return EnumC4240MHp.FB_PROFILE;
                    }
                    break;
                case 1350486771:
                    if (strA0i.equals("MESSENGER")) {
                        return EnumC4240MHp.INBOX_TRAY;
                    }
                    break;
                case 1366556099:
                    if (strA0i.equals("PHOTOS_APP_SHARE")) {
                        return EnumC4240MHp.PHOTOS_APP_SHARE;
                    }
                    break;
                case 1778041614:
                    str4 = "CONTEXTUAL_PROFILE_NOTES_BUBBLE";
                    if (strA0i.equals(str4)) {
                        return EnumC4240MHp.FB_PROFILE;
                    }
                    break;
                case 1781587602:
                    str3 = "MIMICRY";
                    if (strA0i.equals(str3)) {
                        return EnumC4240MHp.MIMICRY;
                    }
                    break;
                case 2116722051:
                    str2 = "STORY_FLOATING_MIMICRY";
                    if (strA0i.equals(str2)) {
                        return EnumC4240MHp.FLOATING_MIMICRY;
                    }
                    break;
            }
        }
        return null;
    }

    public static final MHS A04(Integer num) {
        MS8 ms8 = MS8.$redex_init_class;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return MHS.CHARACTER_LIMIT;
        }
        if (iIntValue == 1) {
            return MHS.AFTER_ELEMENT_ADD;
        }
        if (iIntValue == 2) {
            return MHS.AFTER_FINISHING_TYPING;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C1783LEv A05(StatusElementModel statusElementModel) throws 0Up {
        C1783LEv c1783LEv;
        String strA0p;
        String strA00;
        if (statusElementModel instanceof StatusElementModel.StatusActivityElementModel) {
            c1783LEv = new C1783LEv();
            c1783LEv.A01(EnumC4228MHd.TEXT, "element_type");
            StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) statusElementModel;
            String str = statusActivityElementModel.A07;
            if (str != null) {
                c1783LEv.A03("has_text_body", Boolean.valueOf(002.A0p(str.length())));
            }
            strA0p = statusActivityElementModel.A05;
            if (strA0p != null) {
                String str2 = statusActivityElementModel.A03;
                if (str2 != null) {
                    strA0p = AbstractC1600L6t.A11(str2, strA0p);
                }
                strA00 = "activity_label";
                c1783LEv.A07(strA00, strA0p);
            }
        } else {
            if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                c1783LEv = new C1783LEv();
                c1783LEv.A01(EnumC4228MHd.MUSIC, "element_type");
                Long l = ((StatusElementModel.StatusMusicElementModel) statusElementModel).A04;
                if (l != null) {
                    strA0p = 18l.A0p(l);
                    strA00 = 4HV.A00(730);
                }
            } else if (statusElementModel instanceof StatusElementModel.StatusLocationElementModel) {
                c1783LEv = new C1783LEv();
                c1783LEv.A01(EnumC4228MHd.LOCATION, "element_type");
                strA0p = ((StatusElementModel.StatusLocationElementModel) statusElementModel).A03;
                strA00 = fv3.A00(26);
            } else if (statusElementModel instanceof StatusElementModel.StatusPhotoElementModel) {
                c1783LEv = new C1783LEv();
                c1783LEv.A01(EnumC4228MHd.PHOTO, "element_type");
                strA0p = ((StatusElementModel.StatusPhotoElementModel) statusElementModel).A04;
                strA00 = "photo_id";
            } else {
                if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                    if (statusElementModel instanceof StatusElementModel.StatusEmojiElementModel) {
                        C1783LEv c1783LEv2 = new C1783LEv();
                        c1783LEv2.A01(EnumC4228MHd.EMOJI, "element_type");
                        return c1783LEv2;
                    }
                    if (statusElementModel instanceof StatusElementModel$StatusAudioElementModel) {
                        return null;
                    }
                    throw 18k.A1A();
                }
                c1783LEv = new C1783LEv();
                c1783LEv.A01(EnumC4228MHd.GIF, "element_type");
                strA0p = ((StatusElementModel.StatusGifElementModel) statusElementModel).A04;
                strA00 = "gif_id";
            }
            c1783LEv.A07(strA00, strA0p);
        }
        return c1783LEv;
    }

    public static final List A06(List list) {
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iA03 = 18m.A03(it);
            arrayListA02.add(String.format("%08X", Dhh.A1b(Integer.valueOf(((iA03 >>> 24) & 255) | ((16777215 & iA03) << 8)), 1)));
        }
        return arrayListA02;
    }

    public static void A07(07b r3, C5332Mmc c5332Mmc) {
        String str = c5332Mmc.A02;
        if (str != null) {
            0K2 r1 = 1Nf.A00(c5332Mmc.A01).A5Z("status_creation");
            if (r1.isSampled()) {
                r1.A9w("creation_session_id", str);
                r1.A7o(r3, "action");
                r1.EAs();
            }
        }
    }

    public final void A08() {
        EnumC4243MHs enumC4243MHs = EnumC4243MHs.A02;
        MH8 mh8 = MH8.ELEMENT_TRAY;
        String str = this.A02;
        if (str != null) {
            0K2 r1 = A01(this);
            if (r1.isSampled()) {
                AbstractC1602L6v.A1F(enumC4243MHs, r1, str);
                r1.A7o(mh8, "text_bubble_source");
                r1.EAs();
            }
        }
    }

    public final void A09(MsgrNoteEntryPoint msgrNoteEntryPoint, NotesAudienceControlType notesAudienceControlType, String str, String str2, String str3, List list) {
        0K2 r2 = A01(this);
        if (r2.isSampled()) {
            ANR.A1B(r2, str);
            r2.A7o(EnumC4243MHs.A06, "action");
            EnumC4240MHp enumC4240MHpA03 = A03(str2);
            if (enumC4240MHpA03 != null || (enumC4240MHpA03 = A02(msgrNoteEntryPoint)) != null) {
                Fv3.A1J(enumC4240MHpA03, r2);
            }
            if (!list.isEmpty()) {
                r2.AAF("emoji_ghost_charm_glyphs", list);
            }
            if (str3 != null) {
                r2.A9w("creation_placeholder_prompt", str3);
            }
            if (notesAudienceControlType != null) {
                r2.A9w("audience_type", notesAudienceControlType.name());
            }
            r2.EAs();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A0A(InterfaceC6667NQm interfaceC6667NQm) throws 0Up {
        long j;
        csz.A0q(interfaceC6667NQm, 0);
        String str = this.A02;
        if (str != null) {
            0K2 r2 = A00(this);
            if (r2.isSampled()) {
                AbstractC1602L6v.A1E(EnumC4238MHn.CF_PILL_TAP, r2);
                Fv3.A1J(EnumC4231MHg.PILL_TAP, r2);
                ANR.A1B(r2, str);
                if (!(interfaceC6667NQm instanceof C2542LeQ)) {
                    if (interfaceC6667NQm instanceof C2543LeR) {
                        r2.A7P("is_create", false);
                        int i = ((C2543LeR) interfaceC6667NQm).A00;
                        j = i >= 0 ? i : 0L;
                    } else if (!interfaceC6667NQm.equals(C5828MwC.A00) && !interfaceC6667NQm.equals(C5829MwD.A00)) {
                        throw 18k.A1A();
                    }
                    r2.EAs();
                }
                r2.A7P("is_create", 001.A0M());
                r2.A8Y("num_of_close_friends", Long.valueOf(j));
                r2.EAs();
            }
        }
    }

    public final void A0B(String str, List list, int i) {
        C1783LEv c1783LEvA05;
        EnumC4243MHs enumC4243MHs = EnumC4243MHs.A04;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StatusElementModel statusElementModelA0X = AbstractC1600L6t.A0X(it);
            if (!(statusElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) && (c1783LEvA05 = A05(statusElementModelA0X)) != null) {
                arrayListA0z.add(c1783LEvA05);
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        String str2 = this.A02;
        if (str2 != null) {
            0K2 r2 = A01(this);
            if (r2.isSampled()) {
                AbstractC1602L6v.A1F(enumC4243MHs, r2, str2);
                r2.AAF("status_elements", arrayListA0z);
                r2.A8Y("emoji_count", 18m.A0d(numValueOf));
                r2.A9w("exit_reason", str);
                r2.EAs();
            }
        }
    }

    public final void A0C(List list) {
        EnumC4243MHs enumC4243MHs = EnumC4243MHs.A0F;
        Integer numValueOf = Integer.valueOf(list != null ? list.size() : 0);
        List listA06 = null;
        if (list != null && !list.isEmpty()) {
            listA06 = A06(list);
        }
        String str = this.A02;
        if (str != null) {
            0K2 r2 = A01(this);
            if (r2.isSampled()) {
                AbstractC1602L6v.A1F(enumC4243MHs, r2, str);
                r2.A9w("exit_reason", "color_picker");
                r2.A8Y("color_count", 18m.A0d(numValueOf));
                if (listA06 != null && !listA06.isEmpty()) {
                    r2.AAF("committed_colors", listA06);
                }
                r2.EAs();
            }
        }
    }
}
