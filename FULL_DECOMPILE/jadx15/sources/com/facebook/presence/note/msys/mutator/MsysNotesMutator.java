package com.facebook.presence.note.msys.mutator;

import X.001;
import X.02y;
import X.04M;
import X.0SF;
import X.18k;
import X.18m;
import X.18n;
import X.18r;
import X.19I;
import X.1CJ;
import X.1HI;
import X.2DB;
import X.39B;
import X.4OV;
import X.4OW;
import X.4ae;
import X.4lh;
import X.5Bx;
import X.5He;
import X.7Br;
import X.8dX;
import X.8dc;
import X.8dp;
import X.990;
import X.ANT;
import X.C2492Ld0;
import X.C5798Mvi;
import X.E4n;
import X.FMQ;
import X.M0P;
import X.M0Q;
import X.M0R;
import X.M0S;
import X.QJa;
import X.Skh;
import X.Tuu;
import X.VF3;
import X.VFC;
import X.cAX;
import X.cAf;
import X.css;
import X.dLO;
import X.dzS;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NoteBubbleStyleSerialized;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.presentation.models.NotePresentationSerialized;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsysNotesMutator {
    public 19I A00;
    public 19I A01;
    public 19I A02;

    /* JADX WARN: Code duplicated, block: B:90:0x02a3  */
    public final Object A00(MsgrNoteEntryPoint msgrNoteEntryPoint, C2492Ld0 c2492Ld0, NotesAudienceControlType notesAudienceControlType, String str, 5Bx r54) {
        cAf caf;
        ArrayList arrayListA02;
        String strA01;
        E4n e4n;
        C2492Ld0 c2492Ld1 = c2492Ld0;
        if (r54 instanceof cAf) {
            caf = (cAf) r54;
            if (caf.$t == 31) {
                int i = caf.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    caf.A00 = i - Integer.MIN_VALUE;
                } else {
                    caf = new cAf(this, r54, 31);
                }
            } else {
                caf = new cAf(this, r54, 31);
            }
        } else {
            caf = new cAf(this, r54, 31);
        }
        Object objA01 = caf.A05;
        1HI r18 = 1HI.A02;
        int i2 = caf.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            ((2DB) 19I.A0F(this.A01)).A03("MsysNotesMutator", 18n.A0V("setNote(", c2492Ld1), new Object[0]);
            Tuu tuu = (Tuu) 19I.A0F(this.A02);
            String str2 = c2492Ld1.A0J;
            long jA0E = 18k.A0E(c2492Ld1.A00);
            Long lA0w = 7Br.A0w(-1L);
            int i3 = notesAudienceControlType.value;
            int i4 = c2492Ld1.A02.value;
            Long l = c2492Ld1.A08;
            String str3 = c2492Ld1.A0I;
            String str4 = c2492Ld1.A0F;
            Long l2 = c2492Ld1.A0A;
            String str5 = c2492Ld1.A0H;
            String str6 = c2492Ld1.A0G;
            String str7 = c2492Ld1.A0C;
            Integer num = c2492Ld1.A07;
            boolean z = c2492Ld1.A0Q;
            List<MentionData> list = c2492Ld1.A0L;
            if (list != null) {
                arrayListA02 = 39B.A02(list);
                for (MentionData mentionData : list) {
                    arrayListA02.add(ANT.A0q("length", Long.valueOf(mentionData.A01), 02y.A00("user_id", Long.valueOf(mentionData.A02)), 02y.A00(css.A00(86), Long.valueOf(mentionData.A00))));
                }
            } else {
                arrayListA02 = QJa.A00;
            }
            Integer numA0v = 7Br.A0v((int) msgrNoteEntryPoint.mValue);
            GIFMetadata gIFMetadata = c2492Ld1.A01;
            String strA02 = null;
            Map mapA00 = gIFMetadata != null ? gIFMetadata.A00() : null;
            QJa qJa = c2492Ld1.A0K;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            1CJ r0 = Capabilities.A01;
            Long lA1S = Skh.A1S(18r.A08("", "", 1CJ.A03(c2492Ld1.A05)));
            String str8 = c2492Ld1.A0B;
            Boolean bool = c2492Ld1.A06;
            Long l3 = c2492Ld1.A09;
            NotePresentation notePresentation = c2492Ld1.A03;
            if (notePresentation != null) {
                try {
                    NotePresentationDecoration notePresentationDecoration = notePresentation.A02;
                    dLO dloA00 = notePresentationDecoration != null ? notePresentationDecoration.A00() : null;
                    NotePresentationDecoration notePresentationDecoration2 = notePresentation.A03;
                    List listA0L = 18r.A0L(new dLO[]{dloA00, notePresentationDecoration2 != null ? notePresentationDecoration2.A00() : null});
                    4OW r14 = 4OV.A03;
                    NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
                    Integer num2 = noteBubbleStyle.A01;
                    if (num2 == null || (strA01 = 8dX.A01(num2.intValue())) == null) {
                        strA01 = "";
                    }
                    List list2 = noteBubbleStyle.A02;
                    ArrayList arrayListA03 = 39B.A02(list2);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayListA03.add(8dX.A01(18m.A03(it)));
                    }
                    Integer num3 = noteBubbleStyle.A00;
                    Integer num4 = num3 != null ? num3 : null;
                    NoteBubbleStyleSerialized noteBubbleStyleSerialized = new NoteBubbleStyleSerialized();
                    noteBubbleStyleSerialized.A01 = strA01;
                    noteBubbleStyleSerialized.A02 = arrayListA03;
                    noteBubbleStyleSerialized.A00 = num4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj : listA0L) {
                        8dp r1 = ((dLO) obj).A00;
                        if (r1 == 8dp.A04 || r1 == 8dp.A02) {
                            arrayListA0z.add(obj);
                        }
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    for (Object obj2 : listA0L) {
                        if (((dLO) obj2).A00 == 8dp.A03) {
                            arrayListA0z2.add(obj2);
                        }
                    }
                    NoteUserProfileStyle noteUserProfileStyle = notePresentation.A04;
                    if (noteUserProfileStyle != null) {
                        List list3 = noteUserProfileStyle.A00;
                        ArrayList arrayListA04 = 39B.A02(list3);
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayListA04.add(8dX.A01(18m.A03(it2)));
                        }
                        e4n = new E4n();
                        e4n.A00 = arrayListA04;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        e4n = null;
                    }
                    8dc r2 = notePresentation.A01;
                    String strName = r2 != null ? r2.name() : null;
                    String str9 = notePresentation.A05;
                    NotePresentationSerialized notePresentationSerialized = new NotePresentationSerialized();
                    notePresentationSerialized.A00 = noteBubbleStyleSerialized;
                    notePresentationSerialized.A04 = arrayListA0z;
                    notePresentationSerialized.A05 = arrayListA0z2;
                    notePresentationSerialized.A01 = e4n;
                    notePresentationSerialized.A03 = strName;
                    notePresentationSerialized.A02 = str9;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    strA02 = r14.A02(notePresentationSerialized, FMQ.A00);
                } catch (dzS unused) {
                }
            }
            5He r6 = ((MailboxFeature) tuu).mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r6);
            MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(r6);
            if (!r6.Faj(new VF3(mailboxFutureImpl2, mailboxFutureImpl, tuu, false, bool, lA0w, l, l2, num, numA0v, lA1S, l3, str2, str, str3, str4, str5, str6, str7, str8, strA02, arrayListA02, qJa, mapA00, i3, i4, jA0E, z))) {
                mailboxFutureImpl.cancel(false);
                mailboxFutureImpl2.cancel(false);
            }
            caf.A01 = c2492Ld1;
            caf.A02 = null;
            caf.A03 = null;
            caf.A04 = null;
            caf.A00 = 1;
            objA01 = 4lh.A01(mailboxFutureImpl2, caf);
            if (objA01 == r18) {
                return r18;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            c2492Ld1 = (C2492Ld0) caf.A01;
            04M.A01(objA01);
        }
        int i5 = ((990) objA01).A00;
        ((2DB) 19I.A0F(this.A01)).A03("MsysNotesMutator", 18n.A0X(") worked? ", 001.A0t(c2492Ld1, "setStatus("), i5), new Object[0]);
        if (i5 != 0) {
            return new M0S(null, c2492Ld1, null, null, false);
        }
        M0R m0r = new M0R();
        m0r.A00 = c2492Ld1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m0r;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
    public final Object A01(5Bx r14, long j) {
        cAX cax;
        long j2 = j;
        if (r14 instanceof cAX) {
            cax = (cAX) r14;
            if (cax.$t == 6) {
                int i = cax.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cax.A00 = i - Integer.MIN_VALUE;
                } else {
                    cax = new cAX(this, r14, 6);
                }
            } else {
                cax = new cAX(this, r14, 6);
            }
        } else {
            cax = new cAX(this, r14, 6);
        }
        Object objA01 = cax.A04;
        1HI r3 = 1HI.A02;
        int i2 = cax.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            ((2DB) 19I.A0F(this.A01)).A03("MsysNotesMutator", 0SF.A0Y("deleteNote(", j2, ")"), new Object[0]);
            Tuu tuu = (Tuu) 19I.A0F(this.A02);
            C5798Mvi c5798Mvi = new C5798Mvi(this, 7);
            5He r0 = ((MailboxFeature) tuu).mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r0);
            MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(r0);
            mailboxFutureImpl.FnP(c5798Mvi);
            if (!r0.Faj(new VFC(mailboxFutureImpl2, mailboxFutureImpl, tuu, 7, j2))) {
                mailboxFutureImpl.cancel(false);
                mailboxFutureImpl2.cancel(false);
            }
            cax.A02 = null;
            cax.A03 = null;
            cax.A01 = j;
            cax.A00 = 1;
            objA01 = 4lh.A01(mailboxFutureImpl2, cax);
            if (objA01 == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            j2 = cax.A01;
            04M.A01(objA01);
        }
        4ae.A00((4ae) 19I.A0F(this.A00)).markerPoint(913377048, "deletion_task_completed");
        if (((990) objA01).A00 != 0) {
            return new M0Q(null, j2);
        }
        M0P m0p = new M0P();
        m0p.A00 = j2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m0p;
    }
}
