package com.facebook.presence.status.data.common.repository;

import X.001;
import X.04M;
import X.0Up;
import X.0ry;
import X.0sS;
import X.18k;
import X.19I;
import X.1DJ;
import X.1HI;
import X.2OW;
import X.39B;
import X.5Bx;
import X.5h8;
import X.7Bs;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C2492Ld0;
import X.C6437NGf;
import X.Dhg;
import X.Dhq;
import X.M0R;
import X.M0S;
import X.MIP;
import X.MSC;
import X.QJa;
import X.QJb;
import X.Qt3;
import X.csz;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.data.model.StatusCreationModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusRepositoryImpl {
    public FbUserSession A00;
    public 19I A01;
    public 19I A02;
    public 19I A03;
    public 19I A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123 A[SYNTHETIC] */
    public Object A00(StatusCreationModel statusCreationModel, 5Bx r23) throws 0Up {
        C6437NGf c6437NGfA00;
        19I r2;
        ArrayList arrayListA02;
        Iterator it;
        StatusElementModel.StatusActivityElementModel statusActivityElementModelA0X;
        StatusCreationModel statusCreationModel2 = statusCreationModel;
        if (r23 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r23;
            if (c6437NGfA00.$t == 5) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r23, 5);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r23, 5);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r23, 5);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r4 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            FbUserSession fbUserSession = this.A00;
            GraphQLNotesMutator graphQLNotesMutator = (GraphQLNotesMutator) 1DJ.A06(fbUserSession, 131453);
            r2 = 1DJ.A01(fbUserSession, 114832);
            C2492Ld0 c2492Ld0A00 = MSC.A00(statusCreationModel2);
            String str = statusCreationModel2.A0A;
            NotesAudienceControlType notesAudienceControlType = statusCreationModel2.A02;
            MsgrNoteEntryPoint msgrNoteEntryPoint = statusCreationModel2.A01;
            String str2 = statusCreationModel2.A06;
            c6437NGfA00.A01 = statusCreationModel2;
            c6437NGfA00.A02 = null;
            c6437NGfA00.A03 = r2;
            c6437NGfA00.A00 = 1;
            objA00 = graphQLNotesMutator.A00(msgrNoteEntryPoint, c2492Ld0A00, notesAudienceControlType, str, str2, c6437NGfA00);
            if (objA00 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            r2 = (19I) c6437NGfA00.A03;
            statusCreationModel2 = (StatusCreationModel) c6437NGfA00.A01;
            04M.A01(objA00);
        }
        MIP mip = (MIP) objA00;
        if (!(mip instanceof M0R)) {
            if (!(mip instanceof M0S)) {
                throw 18k.A1A();
            }
            M0S m0s = (M0S) mip;
            Throwable thA0Q = m0s.A01;
            if (thA0Q == null) {
                String str3 = m0s.A02;
                if (str3 == null) {
                    str3 = "Failed to create status";
                }
                thA0Q = 001.A0Q(str3);
            }
            return new 5h8(statusCreationModel2, thA0Q);
        }
        if (!statusCreationModel2.A0F || !((2OW) 19I.A0F(this.A04)).A0H(this.A00, (0ry) 19I.A0F(this.A01))) {
            ((GraphQLNotesRepository) 19I.A0F(r2)).AdT((NoteWithUserInfo) ((M0R) mip).A00);
        }
        Note note = ((NoteWithUserInfo) ((M0R) mip).A00).A00;
        List list = note.A0R;
        if (list != null) {
            ArrayList<StatusElementModel.StatusActivityElementModel> arrayListA0z = 001.A0z();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC1602L6v.A1U(arrayListA0z, it2);
            }
            LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(arrayListA0z));
            for (StatusElementModel.StatusActivityElementModel statusActivityElementModel : arrayListA0z) {
                String str4 = statusActivityElementModel.A06;
                QJa qJa = statusActivityElementModel.A08;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                linkedHashMapA0m.put(str4, qJa);
            }
            List list2 = statusCreationModel2.A0E;
            ArrayList arrayListA0z2 = 001.A0z();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                AbstractC1602L6v.A1U(arrayListA0z2, it3);
            }
            if ((arrayListA0z2 instanceof Collection) && arrayListA0z2.isEmpty()) {
                arrayListA02 = 39B.A02(list2);
                it = list2.iterator();
                while (it.hasNext()) {
                    statusActivityElementModelA0X = AbstractC1600L6t.A0X(it);
                    if (statusActivityElementModelA0X instanceof StatusElementModel.StatusActivityElementModel) {
                        StatusElementModel.StatusActivityElementModel statusActivityElementModel2 = statusActivityElementModelA0X;
                        statusActivityElementModelA0X = AbstractC1603L6w.A0V(statusActivityElementModel2, (List) linkedHashMapA0m.get(statusActivityElementModel2.A06));
                    }
                    arrayListA02.add(statusActivityElementModelA0X);
                }
            } else {
                Iterator it4 = arrayListA0z2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        arrayListA02 = 39B.A02(list2);
                        it = list2.iterator();
                        while (it.hasNext()) {
                            statusActivityElementModelA0X = AbstractC1600L6t.A0X(it);
                            if (statusActivityElementModelA0X instanceof StatusElementModel.StatusActivityElementModel) {
                                StatusElementModel.StatusActivityElementModel statusActivityElementModel3 = statusActivityElementModelA0X;
                                statusActivityElementModelA0X = AbstractC1603L6w.A0V(statusActivityElementModel3, (List) linkedHashMapA0m.get(statusActivityElementModel3.A06));
                            }
                            arrayListA02.add(statusActivityElementModelA0X);
                        }
                    } else if (!linkedHashMapA0m.containsKey(((StatusElementModel.StatusActivityElementModel) it4.next()).A06)) {
                        0sS.A0F("StatusRepositoryImpl", "No element ID matches found, falling back to position-based matching");
                        ArrayList arrayListA03 = 39B.A02(arrayListA0z);
                        Iterator it5 = arrayListA0z.iterator();
                        while (it5.hasNext()) {
                            QJa qJa2 = ((StatusElementModel.StatusActivityElementModel) it5.next()).A08;
                            if (qJa2 == null) {
                                qJa2 = QJa.A00;
                            }
                            arrayListA03.add(qJa2);
                        }
                        List list3 = statusCreationModel2.A0E;
                        arrayListA02 = 39B.A02(list3);
                        Iterator it6 = list3.iterator();
                        int i3 = 0;
                        while (it6.hasNext()) {
                            StatusElementModel.StatusActivityElementModel statusActivityElementModelA0X2 = AbstractC1600L6t.A0X(it6);
                            if (statusActivityElementModelA0X2 instanceof StatusElementModel.StatusActivityElementModel) {
                                List list4 = (List) QJb.A13(arrayListA03, i3);
                                i3++;
                                statusActivityElementModelA0X2 = AbstractC1603L6w.A0V(statusActivityElementModelA0X2, list4);
                            }
                            arrayListA02.add(statusActivityElementModelA0X2);
                        }
                    }
                }
            }
            String str5 = statusCreationModel2.A0A;
            NotesAudienceControlType notesAudienceControlType2 = statusCreationModel2.A02;
            MsgrNoteEntryPoint msgrNoteEntryPoint2 = statusCreationModel2.A01;
            String str6 = statusCreationModel2.A05;
            long j = statusCreationModel2.A00;
            List list5 = statusCreationModel2.A0C;
            Integer num = statusCreationModel2.A03;
            List list6 = statusCreationModel2.A0B;
            List list7 = statusCreationModel2.A0D;
            String str7 = statusCreationModel2.A08;
            String str8 = statusCreationModel2.A06;
            String str9 = statusCreationModel2.A07;
            boolean z = statusCreationModel2.A0F;
            Long l = statusCreationModel2.A04;
            String str10 = statusCreationModel2.A09;
            7Bs.A17(1, notesAudienceControlType2, msgrNoteEntryPoint2, str6);
            csz.A0j(list5);
            statusCreationModel2 = new StatusCreationModel();
            statusCreationModel2.A0A = str5;
            statusCreationModel2.A02 = notesAudienceControlType2;
            statusCreationModel2.A01 = msgrNoteEntryPoint2;
            statusCreationModel2.A05 = str6;
            statusCreationModel2.A00 = j;
            statusCreationModel2.A0E = arrayListA02;
            statusCreationModel2.A0C = list5;
            statusCreationModel2.A03 = num;
            statusCreationModel2.A0B = list6;
            statusCreationModel2.A0D = list7;
            statusCreationModel2.A08 = str7;
            statusCreationModel2.A06 = str8;
            statusCreationModel2.A07 = str9;
            statusCreationModel2.A0F = z;
            statusCreationModel2.A04 = l;
            statusCreationModel2.A09 = str10;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        String strA10 = AbstractC1600L6t.A10(note);
        String str11 = statusCreationModel2.A0A;
        NotesAudienceControlType notesAudienceControlType3 = statusCreationModel2.A02;
        MsgrNoteEntryPoint msgrNoteEntryPoint3 = statusCreationModel2.A01;
        String str12 = statusCreationModel2.A05;
        long j2 = statusCreationModel2.A00;
        List list8 = statusCreationModel2.A0E;
        List list9 = statusCreationModel2.A0C;
        Integer num2 = statusCreationModel2.A03;
        List list10 = statusCreationModel2.A0B;
        List list11 = statusCreationModel2.A0D;
        String str13 = statusCreationModel2.A08;
        String str14 = statusCreationModel2.A06;
        String str15 = statusCreationModel2.A07;
        boolean z2 = statusCreationModel2.A0F;
        Long l2 = statusCreationModel2.A04;
        7Bs.A17(1, notesAudienceControlType3, msgrNoteEntryPoint3, str12);
        csz.A0i(list8);
        csz.A0j(list9);
        StatusCreationModel statusCreationModel3 = new StatusCreationModel();
        statusCreationModel3.A0A = str11;
        statusCreationModel3.A02 = notesAudienceControlType3;
        statusCreationModel3.A01 = msgrNoteEntryPoint3;
        statusCreationModel3.A05 = str12;
        statusCreationModel3.A00 = j2;
        statusCreationModel3.A0E = list8;
        statusCreationModel3.A0C = list9;
        statusCreationModel3.A03 = num2;
        statusCreationModel3.A0B = list10;
        statusCreationModel3.A0D = list11;
        statusCreationModel3.A08 = str13;
        statusCreationModel3.A06 = str14;
        statusCreationModel3.A07 = str15;
        statusCreationModel3.A0F = z2;
        statusCreationModel3.A04 = l2;
        statusCreationModel3.A09 = strA10;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new Qt3(statusCreationModel3);
    }
}
