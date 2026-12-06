package com.facebook.presence.note.graphql.mutator;

import X.000;
import X.001;
import X.04M;
import X.04P;
import X.072;
import X.0I6;
import X.0MK;
import X.0SF;
import X.0Up;
import X.0ry;
import X.18j;
import X.18k;
import X.18l;
import X.18m;
import X.18n;
import X.18r;
import X.190;
import X.1CJ;
import X.1HI;
import X.1UN;
import X.1Zw;
import X.1bk;
import X.1cj;
import X.1cl;
import X.1dx;
import X.23E;
import X.2DB;
import X.2OW;
import X.34p;
import X.39B;
import X.4li;
import X.5BA;
import X.5Bx;
import X.5Rh;
import X.63B;
import X.7Bq;
import X.7Br;
import X.7I8;
import X.8dX;
import X.8dc;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.C2186LVb;
import X.C2461LcT;
import X.C2492Ld0;
import X.C6491NJq;
import X.C6493NJs;
import X.C6496NJv;
import X.EnumC4144MDn;
import X.FXz;
import X.HqB;
import X.HqC;
import X.HqE;
import X.LIC;
import X.LID;
import X.LIE;
import X.LVN;
import X.LVQ;
import X.M0P;
import X.M0Q;
import X.M0R;
import X.M0S;
import X.NGW;
import X.NGX;
import X.NV9;
import X.NVA;
import X.NVB;
import X.NVD;
import X.NVE;
import X.NVK;
import X.NVL;
import X.Nc0;
import X.QJb;
import X.RlY;
import X.Rmz;
import X.Skh;
import X.Yor;
import X.css;
import X.csz;
import X.fv3;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class GraphQLNotesMutator {
    public FbUserSession A00;
    public 0MK A01;
    public 0MK A02;
    public 0MK A03;
    public 0MK A04;
    public 2DB A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    public final Object A00(MsgrNoteEntryPoint msgrNoteEntryPoint, C2492Ld0 c2492Ld0, NotesAudienceControlType notesAudienceControlType, String str, String str2, 5Bx r62) throws 0Up {
        NGX ngx;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        ArrayList arrayListA02;
        1bk r4;
        String str7;
        String str8;
        String str9;
        String strA00;
        GraphQLError graphQLError;
        NVA nvaDbQ;
        NV9 nv9CQt;
        C2492Ld0 c2492Ld1 = c2492Ld0;
        String str10 = str2;
        if (r62 instanceof NGX) {
            ngx = (NGX) r62;
            if (ngx.$t == 0) {
                int i = ngx.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngx.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngx = new NGX(this, r62, 0);
                }
            } else {
                ngx = new NGX(this, r62, 0);
            }
        } else {
            ngx = new NGX(this, r62, 0);
        }
        Object objA00 = ngx.A06;
        1HI r18 = 1HI.A02;
        int i2 = ngx.A00;
        NoteWithUserInfo noteWithUserInfoA00 = null;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                this.A05.A03("GraphQLNotesMutator", 18n.A0V("setNote(", c2492Ld1), new Object[0]);
                int iA02 = HqC.A02(c2492Ld1, notesAudienceControlType, 0);
                csz.A0q(msgrNoteEntryPoint, 3);
                int iA0E = (int) 18k.A0E(c2492Ld1.A00);
                switch (c2492Ld1.A02.ordinal()) {
                    case 0:
                        str3 = "TEXT_NOTE";
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        str3 = "MUSIC_NOTE_WITH_TEXT";
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        str3 = "MUSIC_NOTE_MUSIC_ONLY";
                        break;
                    case 3:
                        str3 = "POLL_NOTE";
                        break;
                    case 4:
                        str3 = "GIF_NOTE";
                        break;
                    case 5:
                        str3 = "MOODS_NOTE";
                        break;
                    case 6:
                        str3 = "STATUS";
                        break;
                    default:
                        throw 18k.A1A();
                }
                switch (notesAudienceControlType.ordinal()) {
                    case 0:
                        str4 = "FRIENDS";
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        str4 = "CONTACTS";
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        str4 = "CUSTOM";
                        break;
                    case 3:
                        str4 = "META_INTERNAL";
                        break;
                    case 4:
                        str4 = "PUBLIC";
                        break;
                    case 5:
                        str4 = "CLOSE_FRIENDS";
                        break;
                    default:
                        throw 18k.A1A();
                }
                1bk r0 = new 1bk((LIC) null, (LID) null, (1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, str3, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, iA0E, 67108856, 145);
                r0.A0F("text", c2492Ld1.A0J);
                if (str2 == null) {
                    switch (msgrNoteEntryPoint.ordinal()) {
                        case 0:
                            str10 = "INBOX_TRAY";
                            break;
                        case TonePalette.NEUTRAL /* 1 */:
                        case 3:
                        case 4:
                        case 5:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        default:
                            str10 = "MESSENGER";
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        case 17:
                            str10 = "THREAD_SETTINGS_PROFILE_PICTURE";
                            break;
                        case 6:
                        case 13:
                            str10 = "MSGR_NOTIF";
                            break;
                        case 7:
                        case 11:
                            str10 = "MSGR_MIMICRY";
                            break;
                        case 15:
                            str10 = "TREP";
                            break;
                        case 16:
                            str10 = "THREAD_VIEW_HEADER";
                            break;
                        case 18:
                            str10 = "THREAD_LIST_STATUS_POG";
                            break;
                        case 19:
                            str10 = "SOCIAL_MESSENGER_CREATION";
                            break;
                    }
                }
                r0.A0F(Nc0.A00(33), str10);
                Integer num = c2492Ld1.A07;
                NotesAudienceListType[] notesAudienceListTypeArrValues = NotesAudienceListType.values();
                int length = notesAudienceListTypeArrValues.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        NotesAudienceListType notesAudienceListType = notesAudienceListTypeArrValues[i3];
                        int i4 = notesAudienceListType.value;
                        if (num == null || i4 != num.intValue()) {
                            i3++;
                        } else {
                            int iOrdinal = notesAudienceListType.ordinal();
                            if (iOrdinal == 0) {
                                str5 = "ALLOWLIST";
                            } else if (iOrdinal == 1) {
                                str5 = "BLOCKLIST";
                            }
                        }
                    }
                    str5 = null;
                }
                r0.A0F(Yor.A00(26), str5);
                String str11 = c2492Ld1.A0E;
                if (str11 != null) {
                    r0.A0F(18j.A00(3066), str11);
                }
                r0.A0F(18j.A00(93), c2492Ld1.A0C);
                Long l = c2492Ld1.A08;
                if (l != null) {
                    r0.A0F(7Bq.A00(50), 18l.A0p(l));
                }
                Long l2 = c2492Ld1.A0A;
                if (l2 != null) {
                    r0.A0E(18j.A00(3169), Integer.valueOf((int) l2.longValue()));
                }
                r0.A0C(18j.A00(3290), Boolean.valueOf(c2492Ld1.A0Q));
                r0.A0F(fv3.A00(22), c2492Ld1.A0B);
                r0.A0C(18j.A00(2270), c2492Ld1.A06);
                GIFMetadata gIFMetadata = c2492Ld1.A01;
                if (gIFMetadata != null) {
                    072 r5 = 7Br.A0K(GraphQlCallInput.A02, 18k.A0w(gIFMetadata.A02), "gif_url");
                    AbstractC1600L6t.A1R(r5, 18j.A00(387), gIFMetadata.A01);
                    AbstractC1600L6t.A1R(r5, 18j.A00(386), gIFMetadata.A00);
                    AbstractC1601L6u.A1P(r5, r0, "gif_metadata");
                }
                List<MentionData> list = c2492Ld1.A0L;
                if (list != null) {
                    ArrayList arrayListA03 = 39B.A02(list);
                    for (MentionData mentionData : list) {
                        arrayListA03.add(new 1bk((int) mentionData.A01, mentionData.A00, mentionData.A04));
                    }
                    r0.A0G("mentions", arrayListA03);
                }
                1CJ r6 = Capabilities.A01;
                Long lA1S = Skh.A1S(18r.A08("", "", 1CJ.A03(c2492Ld1.A05)));
                if (lA1S != null) {
                    r0.A0E(18j.A00(2363), Integer.valueOf((int) lA1S.longValue()));
                }
                Long l3 = c2492Ld1.A09;
                if (l3 != null) {
                    r0.A0F(18j.A00(2042), 18l.A0p(l3));
                }
                NotePresentation notePresentation = c2492Ld1.A03;
                if (notePresentation != null) {
                    1bk r7 = new 1bk((List) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null, 149);
                    NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
                    Integer num2 = noteBubbleStyle.A01;
                    if (num2 != null) {
                        r7.A0F(18j.A00(1043), 8dX.A01(num2.intValue()));
                    }
                    Integer num3 = noteBubbleStyle.A00;
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        if (iIntValue == 0) {
                            strA00 = 7Bq.A00(178);
                        } else if (iIntValue == 1) {
                            strA00 = 7Bq.A00(177);
                        } else if (iIntValue == iA02) {
                            strA00 = 7Bq.A00(162);
                        } else {
                            if (iIntValue != 3) {
                                throw 18k.A1A();
                            }
                            strA00 = 7Bq.A00(169);
                        }
                        r7.A0F(css.A00(60), strA00);
                    }
                    List list2 = noteBubbleStyle.A02;
                    if (!list2.isEmpty()) {
                        ArrayList arrayListA04 = 39B.A02(list2);
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayListA04.add(8dX.A01(18m.A03(it)));
                        }
                        r7.A0G("bg_colors", arrayListA04);
                    }
                    List listA1L = QJb.A1L(Arrays.asList(notePresentation.A02, notePresentation.A03));
                    ArrayList arrayListA05 = 39B.A02(listA1L);
                    Iterator it2 = listA1L.iterator();
                    while (true) {
                        String str12 = null;
                        Double dValueOf = null;
                        if (it2.hasNext()) {
                            NotePresentationDecoration notePresentationDecoration = (NotePresentationDecoration) it2.next();
                            int iOrdinal2 = notePresentationDecoration.A03.ordinal();
                            if (iOrdinal2 == 0) {
                                str8 = "ANIMATION";
                            } else if (iOrdinal2 == 1) {
                                str8 = "EMOJI";
                            } else {
                                if (iOrdinal2 != iA02) {
                                    throw 18k.A1A();
                                }
                                str8 = "IMAGE";
                            }
                            int iOrdinal3 = notePresentationDecoration.A04.ordinal();
                            if (iOrdinal3 == 0) {
                                str9 = "DECORATION_SMALL";
                            } else if (iOrdinal3 == 1) {
                                str9 = "DECORATION_STANDARD";
                            } else if (iOrdinal3 == iA02) {
                                str9 = "STORY_VIEWER_BACKGROUND";
                            } else {
                                if (iOrdinal3 != 3) {
                                    throw 18k.A1A();
                                }
                                str9 = "TOP_OF_HOME_BACKGROUND";
                            }
                            1bk r10 = new 1bk((Double) null, (Double) null, (Double) null, (Double) null, (Double) null, (Double) null, (Double) null, (Integer) null, str8, str9, (String) null, (DefaultConstructorMarker) null, 2044, 148);
                            r10.A0D("offsetX", Double.valueOf(notePresentationDecoration.A00));
                            r10.A0D("offsetY", Double.valueOf(notePresentationDecoration.A01));
                            Float f = notePresentationDecoration.A05;
                            r10.A0D("height", f != null ? Double.valueOf(f.floatValue()) : null);
                            Float f2 = notePresentationDecoration.A06;
                            if (f2 != null) {
                                dValueOf = Double.valueOf(f2.floatValue());
                            }
                            r10.A0D("width", dValueOf);
                            r10.A0D("rotation", Double.valueOf(notePresentationDecoration.A02));
                            r10.A0E(css.A00(135), notePresentationDecoration.A07);
                            arrayListA05.add(r10);
                        } else {
                            1bk r11 = new 1bk((1bk) null, (String) null, (List) null, (List) null, (DefaultConstructorMarker) null, 15, 147);
                            r11.A0H(r7, "bubble_style");
                            r11.A0G("assets", arrayListA05);
                            8dc r8 = notePresentation.A01;
                            if (r8 != null) {
                                int iOrdinal4 = r8.ordinal();
                                if (iOrdinal4 == 1) {
                                    str12 = "ALBUM_ART_COLOR";
                                } else {
                                    if (iOrdinal4 != 0) {
                                        throw 18k.A1A();
                                    }
                                    str12 = "EASTER_EGG";
                                }
                            }
                            r11.A0F(18j.A00(34), str12);
                            r0.A0H(r11, "presentation");
                        }
                    }
                }
                04P r24 = GraphQlCallInput.A02;
                072 r9 = 7Br.A0K(r24, (Object) null, "idempotence_token");
                072.A00(r9, (Object) null, "msgr_entrypoint");
                072.A00(r9, (Object) null, "session_id");
                072.A00(r9, str, "session_id");
                String strA0f = c2492Ld1.A0D;
                if (strA0f == null) {
                    strA0f = 18l.A0f();
                }
                072.A00(r9, strA0f, "idempotence_token");
                switch (msgrNoteEntryPoint.ordinal()) {
                    case 0:
                        str6 = "AN_TRAY";
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        str6 = "ME_SETTINGS";
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        str6 = "THREAD_DETAILS";
                        break;
                    case 3:
                        str6 = "QP";
                        break;
                    case 4:
                        str6 = "DEPRECATED";
                        break;
                    case 5:
                        str6 = "HIGHLIGHTS_TAB";
                        break;
                    case 6:
                        str6 = "NOTE_UPDATE_NOTIFICATION";
                        break;
                    case 7:
                        str6 = "NOTE_CONSUMPTION_MIMICRY";
                        break;
                    case 8:
                        str6 = "SHARED_VIEW_MIMICRY";
                        break;
                    case 9:
                        str6 = "AN_TRAY_SHARED_VIEWER";
                        break;
                    case 10:
                        str6 = "NOTE_MENTION_XMA";
                        break;
                    case 11:
                        str6 = "RESHARE";
                        break;
                    case 12:
                        str6 = "CHAINED_VIEWER";
                        break;
                    case 13:
                        str6 = "NOTE_EXPIRED_JEWEL_NOTIFICATION";
                        break;
                    case 14:
                        str6 = "PEOPLE_TAB";
                        break;
                    case 15:
                        str6 = "OMNIPICKER";
                        break;
                    case 16:
                        str6 = "THREAD_VIEW_HEADER";
                        break;
                    case 17:
                        str6 = "THREAD_SETTINGS_PROFILE_PICTURE";
                        break;
                    case 18:
                        str6 = "THREAD_LIST_STATUS_POG";
                        break;
                    case 19:
                        str6 = "SOCIAL_MESSENGER_CREATION";
                        break;
                    default:
                        throw 18k.A1A();
                }
                072.A00(r9, str6, "msgr_entrypoint");
                AbstractC1601L6u.A1P(r9, r0, 18j.A00(15));
                List list3 = c2492Ld1.A0N;
                List list4 = c2492Ld1.A0M;
                if (list4 != null) {
                    r0.A0G(18j.A00(2733), list4);
                }
                if (list3 != null) {
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        StatusElementModel.StatusEmojiElementModel statusEmojiElementModelA0X = AbstractC1600L6t.A0X(it3);
                        if ((statusEmojiElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) && (str7 = statusEmojiElementModelA0X.A01) != null) {
                            arrayListA0z.add(str7);
                        }
                    }
                    if (!arrayListA0z.isEmpty()) {
                        r0.A0G("emoji_moods", arrayListA0z);
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        StatusElementModel.StatusGifElementModel statusGifElementModelA0X = AbstractC1600L6t.A0X(it4);
                        if (statusGifElementModelA0X instanceof StatusElementModel.StatusActivityElementModel) {
                            StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) statusGifElementModelA0X;
                            04P r21 = null;
                            072 r12 = null;
                            String str13 = statusActivityElementModel.A05;
                            String str14 = "";
                            if (str13 == null) {
                                str13 = str14;
                            }
                            String str15 = statusActivityElementModel.A03;
                            str14 = str15 != null ? str15 : "";
                            String str16 = null;
                            if (str13.length() > 0 || str14.length() > 0) {
                                String str17 = statusActivityElementModel.A04;
                                z = true;
                                r21 = r24;
                                r12 = r24.A02();
                                072.A00(r12, str14, "activity_emoji");
                                072.A00(r12, str13, 000.A00(65));
                                072.A00(r12, str17, "activity_id");
                            } else {
                                z = false;
                            }
                            List<MentionData> list5 = statusActivityElementModel.A08;
                            if (list5 != null) {
                                arrayListA02 = 39B.A02(list5);
                                for (MentionData mentionData2 : list5) {
                                    arrayListA02.add(new 1bk((int) mentionData2.A01, mentionData2.A00, mentionData2.A04));
                                }
                            } else {
                                arrayListA02 = null;
                            }
                            String str18 = statusActivityElementModel.A07;
                            if (str18 != null && str18.length() > 0) {
                                str16 = str18;
                            }
                            String str19 = statusActivityElementModel.A06;
                            1bk r13 = new 1bk((LIE) null, (String) null, (List) null, (List) null, (DefaultConstructorMarker) null, 15, 199);
                            if (z) {
                                072 r14 = r13.A06();
                                if (r12 == null) {
                                    r12 = r21.A02();
                                }
                                r14.A0H(r12, "activity");
                            }
                            if (arrayListA02 != null) {
                                r13.A0G(18j.A00(2465), arrayListA02);
                            }
                            if (str16 != null) {
                                r13.A0F("message", str16);
                            }
                            r4 = new 1bk((1bk) null, (1bk) null, (1bk) null, (1bk) null, r13, str19, 29);
                        } else if (statusGifElementModelA0X instanceof StatusElementModel.StatusLocationElementModel) {
                            StatusElementModel.StatusLocationElementModel statusLocationElementModel = (StatusElementModel.StatusLocationElementModel) statusGifElementModelA0X;
                            r4 = new 1bk((1bk) null, new 1bk(statusLocationElementModel.A00, statusLocationElementModel.A01, statusLocationElementModel.A03, statusLocationElementModel.A04), (1bk) null, (1bk) null, (1bk) null, statusLocationElementModel.A02, 57);
                        } else if (statusGifElementModelA0X instanceof StatusElementModel.StatusMusicElementModel) {
                            StatusElementModel.StatusMusicElementModel statusMusicElementModel = (StatusElementModel.StatusMusicElementModel) statusGifElementModelA0X;
                            r4 = new 1bk((1bk) null, (1bk) null, (1bk) null, new 1bk(statusMusicElementModel.A01, Integer.valueOf((int) statusMusicElementModel.A00), String.valueOf(statusMusicElementModel.A04), statusMusicElementModel.A06, statusMusicElementModel.A08), (1bk) null, statusMusicElementModel.A0A, 45);
                        } else if (statusGifElementModelA0X instanceof StatusElementModel.StatusPhotoElementModel) {
                            StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = (StatusElementModel.StatusPhotoElementModel) statusGifElementModelA0X;
                            r4 = new 1bk((1bk) null, (1bk) null, new 1bk((1bk) null, statusPhotoElementModel.A04, (DefaultConstructorMarker) null, 1, 197), (1bk) null, (1bk) null, statusPhotoElementModel.A03, 53);
                        } else if (statusGifElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) statusGifElementModelA0X;
                            String str20 = statusElementModel$StatusAudioElementModel.A01;
                            if (str20 == null) {
                                throw 001.A0O(0SF.A0o("Audio element ", statusElementModel$StatusAudioElementModel.A02, " has no uploaded asset"));
                            }
                            String str21 = statusElementModel$StatusAudioElementModel.A02;
                            List listA1S = QJb.A1S(statusElementModel$StatusAudioElementModel.A05, 1000);
                            ArrayList arrayListA06 = 39B.A02(listA1S);
                            Iterator it5 = listA1S.iterator();
                            while (it5.hasNext()) {
                                float fA02 = 18k.A02(it5.next());
                                arrayListA06.add(Double.valueOf(Math.abs(fA02) <= Float.MAX_VALUE ? 1Zw.A02(fA02) : 0.0d));
                            }
                            r4 = new 1bk(new 1bk(str20, arrayListA06, 193), (1bk) null, (1bk) null, (1bk) null, (1bk) null, str21, 60);
                        } else if (statusGifElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) {
                            continue;
                        } else {
                            if (!(statusGifElementModelA0X instanceof StatusElementModel.StatusGifElementModel)) {
                                throw 18k.A1A();
                            }
                            StatusElementModel.StatusGifElementModel statusGifElementModel = statusGifElementModelA0X;
                            String str22 = statusGifElementModel.A03;
                            String str23 = statusGifElementModel.A05;
                            Integer num4 = statusGifElementModel.A02;
                            int iIntValue2 = num4 != null ? num4.intValue() : 0;
                            Integer num5 = statusGifElementModel.A01;
                            r4 = new 1bk((1bk) null, (1bk) null, new 1bk(new 1bk(num5 != null ? num5.intValue() : 0, str23, iIntValue2), (String) null, (DefaultConstructorMarker) null, iA02, 197), (1bk) null, (1bk) null, str22, 53);
                        }
                        arrayListA0z2.add(r4);
                    }
                    if (!arrayListA0z2.isEmpty()) {
                        r0.A0G("status_elements", arrayListA0z2);
                    }
                }
                if (c2492Ld1.A0O) {
                    r0.A0C("is_multiple_status_creation", true);
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A01(r0, "data");
                23E r1 = (23E) 18k.A0n(this.A02);
                FbUserSession fbUserSession = this.A00;
                graphQlQueryParamSetA0Q.A04(18j.A00(368), Boolean.valueOf(r1.A08(fbUserSession)));
                graphQlQueryParamSetA0Q.A04(18j.A00(369), Boolean.valueOf(((23E) 18k.A0n(this.A02)).A09(fbUserSession)));
                graphQlQueryParamSetA0Q.A04("enable_status_consumption", Boolean.valueOf(((2OW) 18k.A0n(this.A04)).A08(fbUserSession)));
                graphQlQueryParamSetA0Q.A04(18j.A00(57), Boolean.valueOf(((2OW) 18k.A0n(this.A04)).A0O((0ry) 18k.A0n(this.A03))));
                graphQlQueryParamSetA0Q.A04(18j.A00(370), Boolean.valueOf(((2OW) 18k.A0n(this.A04)).A0A(fbUserSession)));
                graphQlQueryParamSetA0Q.A06("status_music_product", "MSGR_STATUS");
                1dx r15 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(LVN.class, "MessengerNotesCreateNoteMutation", (String) null, (String) null, "fbandroid", C6491NJq.A00, -224048696, 0, 4071761883L, 4071761883L, false));
                5Rh r2 = 1UN.A01(fbUserSession);
                csz.A0a(r2);
                csz.A0n(r2);
                SettableFuture settableFutureA00 = 34p.A00(r2, r15);
                ngx.A01 = c2492Ld1;
                ngx.A02 = null;
                ngx.A03 = null;
                ngx.A04 = null;
                ngx.A05 = null;
                ngx.A00 = 1;
                objA00 = 4li.A00(settableFutureA00, ngx);
                if (objA00 == r18) {
                    return r18;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                c2492Ld1 = (C2492Ld0) ngx.A01;
                04M.A01(objA00);
            }
            GraphQLResult graphQLResult = (GraphQLResult) objA00;
            NVB nvb = (NVB) ((5BA) graphQLResult).A03;
            if (nvb != null && (nvaDbQ = nvb.DbQ()) != null && (nv9CQt = nvaDbQ.CQt()) != null) {
                noteWithUserInfoA00 = 7I8.A00(this.A00, nv9CQt.AFW());
            }
            2DB r16 = this.A05;
            if (noteWithUserInfoA00 == null) {
                r16.A04("GraphQLNotesMutator", "Failed to create note: no note in response", new Object[0]);
                List list6 = graphQLResult.A04;
                return new M0S(null, c2492Ld1, null, (list6 == null || (graphQLError = (GraphQLError) QJb.A0y(list6)) == null) ? "No note in response" : 0SF.A0b(graphQLError.summary, graphQLError.description), false);
            }
            r16.A03("GraphQLNotesMutator", 0SF.A0W("Successfully created note with ID: ", noteWithUserInfoA00.A00.A05), new Object[0]);
            M0R m0r = new M0R();
            m0r.A00 = noteWithUserInfoA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m0r;
        } catch (Exception e) {
            C2461LcT c2461LcTA00 = C2461LcT.A00(e);
            190.A03(131452);
            boolean zA00 = RlY.A00(e);
            this.A05.A02("GraphQLNotesMutator", "Exception occurred while creating note", e);
            return new M0S(c2461LcTA00, c2492Ld1, e, e.getMessage(), zA00);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    public final Object A01(FbUserSession fbUserSession, 5Bx r26, long j) {
        NGW ngw;
        NVD nvdDbS;
        long j2 = j;
        if (r26 instanceof NGW) {
            ngw = (NGW) r26;
            if (ngw.$t == 2) {
                int i = ngw.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngw.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngw = new NGW(this, r26, 2);
                }
            } else {
                ngw = new NGW(this, r26, 2);
            }
        } else {
            ngw = new NGW(this, r26, 2);
        }
        Object objA00 = ngw.A06;
        1HI r8 = 1HI.A02;
        int i2 = ngw.A00;
        String strBVF = null;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                this.A05.A03("GraphQLNotesMutator", 0SF.A0Y("deleteNote(", j2, ")"), new Object[0]);
                if (j <= 0) {
                    0I6 r2 = ((Rmz) 18k.A0n(this.A01)).A01("note_delete_invalid_id", "GraphQLNotesMutator", (String) null, (String) null);
                    if (r2 != null) {
                        r2.report();
                    }
                    return new M0Q(null, j2);
                }
                072 r11 = 7Br.A0K(GraphQlCallInput.A02, String.valueOf(j2), "note_id");
                072.A00(r11, (Object) null, "idempotence_token");
                072.A00(r11, (Object) null, "session_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r11, 18l.A0f(), "idempotence_token");
                GraphQlQueryParamSet.A00(r11, graphQlQueryParamSetA0A, "data");
                SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(fbUserSession, 1), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LVQ.class, "MessengerNotesDeleteNoteMutation", (String) null, (String) null, "fbandroid", C6493NJs.A00, 1806210098, 0, 1241247081L, 1241247081L, false)));
                ngw.A02 = null;
                ngw.A03 = null;
                ngw.A04 = null;
                ngw.A05 = null;
                ngw.A01 = j2;
                ngw.A00 = 1;
                objA00 = 4li.A00(settableFutureA00, ngw);
                if (objA00 == r8) {
                    return r8;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                j2 = ngw.A01;
                04M.A01(objA00);
            }
            NVE nve = (NVE) ((63B) objA00).Cue();
            if (nve != null && (nvdDbS = nve.DbS()) != null) {
                strBVF = nvdDbS.BVF();
            }
            2DB r5 = this.A05;
            if (strBVF == null) {
                r5.A04("GraphQLNotesMutator", "Failed to delete note: no deleted_note_id in response", new Object[0]);
                return new M0Q(null, j2);
            }
            r5.A03("GraphQLNotesMutator", 0SF.A0b("Successfully deleted note with ID: ", strBVF), new Object[0]);
            M0P m0p = new M0P();
            m0p.A00 = j2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m0p;
        } catch (Exception e) {
            C2461LcT c2461LcTA00 = C2461LcT.A00(e);
            this.A05.A02("GraphQLNotesMutator", "Exception occurred while deleting note", e);
            return new M0Q(c2461LcTA00, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x012e  */
    public final Object A02(EnumC4144MDn enumC4144MDn, 5Bx r25, long j) {
        FXz fXz;
        NVK nvkDfn;
        if (r25 instanceof FXz) {
            fXz = (FXz) r25;
            if (fXz.$t == 1) {
                int i = fXz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    fXz.A00 = i - Integer.MIN_VALUE;
                } else {
                    fXz = new FXz(this, r25, 1);
                }
            } else {
                fXz = new FXz(this, r25, 1);
            }
        } else {
            fXz = new FXz(this, r25, 1);
        }
        Object objA00 = fXz.A05;
        1HI r3 = 1HI.A02;
        int i2 = fXz.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            csz.A0q(enumC4144MDn, 0);
            String str = enumC4144MDn.stringValue;
            if (str == null) {
                str = "NA";
            }
            String strValueOf = String.valueOf(j);
            csz.A0q(str, 0);
            072 r9 = 7Br.A0K(GraphQlCallInput.A02, str, "interaction_type");
            GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r9, strValueOf, "note_id");
            GraphQlQueryParamSet.A00(r9, graphQlQueryParamSetA0A, "params");
            23E r10 = (23E) 18k.A0n(this.A02);
            FbUserSession fbUserSession = this.A00;
            graphQlQueryParamSetA0A.A04(18j.A00(368), Boolean.valueOf(r10.A08(fbUserSession)));
            graphQlQueryParamSetA0A.A04(18j.A00(369), Boolean.valueOf(((23E) 18k.A0n(this.A02)).A09(fbUserSession)));
            graphQlQueryParamSetA0A.A04("enable_status_consumption", Boolean.valueOf(((2OW) 18k.A0n(this.A04)).A08(fbUserSession)));
            graphQlQueryParamSetA0A.A04(18j.A00(57), Boolean.valueOf(((2OW) 18k.A0n(this.A04)).A0O((0ry) 18k.A0n(this.A03))));
            graphQlQueryParamSetA0A.A04(18j.A00(370), Boolean.valueOf(((2OW) 18k.A0n(this.A04)).A0A(fbUserSession)));
            SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(fbUserSession, 1), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(C2186LVb.class, "MessengerNotesInteractMutation", (String) null, (String) null, "fbandroid", C6496NJv.A00, -1137176885, 0, 551855955L, 551855955L, false)));
            fXz.A02 = null;
            fXz.A03 = null;
            fXz.A04 = null;
            fXz.A01 = j;
            fXz.A00 = 1;
            objA00 = 4li.A00(settableFutureA00, fXz);
            if (objA00 == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        NVL nvl = (NVL) ((63B) objA00).Cue();
        if (nvl == null || (nvkDfn = nvl.Dfn()) == null) {
            return null;
        }
        return 7I8.A00(this.A00, nvkDfn.AFW());
    }
}
