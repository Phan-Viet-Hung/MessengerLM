package com.facebook.presence.status.data.model;

import X.001;
import X.002;
import X.0Rv;
import X.0Uz;
import X.0V3;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.7Bq;
import X.Dhl;
import X.Dhw;
import X.L7B;
import X.csz;
import X.ctM;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.List;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public final class StatusCreationModel extends DataClassSuper {
    public static final 0V3[] A0G;
    public static final Companion Companion = new Companion();
    public long A00;
    public MsgrNoteEntryPoint A01;
    public NotesAudienceControlType A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;
    public List A0C;
    public List A0D;
    public List A0E;
    public boolean A0F;

    static {
        Integer num = 0Rv.A01;
        A0G = new 0V3[]{null, L7B.A05(num, 81), L7B.A05(num, 82), null, null, 0Uz.A00(num, new ctM(42)), 0Uz.A00(num, new Dhw(127)), null, 0Uz.A00(num, new Dhw(128)), 0Uz.A00(num, new Dhw(129)), null, null, null, null, null, null};
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StatusCreationModel) {
                StatusCreationModel statusCreationModel = (StatusCreationModel) obj;
                if (!csz.areEqual(this.A0A, statusCreationModel.A0A) || this.A02 != statusCreationModel.A02 || this.A01 != statusCreationModel.A01 || !csz.areEqual(this.A05, statusCreationModel.A05) || this.A00 != statusCreationModel.A00 || !csz.areEqual(this.A0E, statusCreationModel.A0E) || !csz.areEqual(this.A0C, statusCreationModel.A0C) || !csz.areEqual(this.A03, statusCreationModel.A03) || !csz.areEqual(this.A0B, statusCreationModel.A0B) || !csz.areEqual(this.A0D, statusCreationModel.A0D) || !csz.areEqual(this.A08, statusCreationModel.A08) || !csz.areEqual(this.A06, statusCreationModel.A06) || !csz.areEqual(this.A07, statusCreationModel.A07) || this.A0F != statusCreationModel.A0F || !csz.areEqual(this.A04, statusCreationModel.A04) || !csz.areEqual(this.A09, statusCreationModel.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A0F, (((((((((((002.A05(this.A0C, 002.A05(this.A0E, Dhl.A03(this.A00, 002.A06(this.A05, 002.A05(this.A01, 002.A05(this.A02, 18o.A03(this.A0A) * 31)))))) + 002.A04(this.A03)) * 31) + 002.A04(this.A0B)) * 31) + 002.A04(this.A0D)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A04)) * 31) + 4HW.A07(this.A09);
    }

    public String toString() {
        String str = this.A0A;
        NotesAudienceControlType notesAudienceControlType = this.A02;
        MsgrNoteEntryPoint msgrNoteEntryPoint = this.A01;
        String str2 = this.A05;
        long j = this.A00;
        List list = this.A0E;
        List list2 = this.A0C;
        Integer num = this.A03;
        List list3 = this.A0B;
        List list4 = this.A0D;
        String str3 = this.A08;
        String str4 = this.A06;
        String str5 = this.A07;
        boolean z = this.A0F;
        Long l = this.A04;
        String str6 = this.A09;
        StringBuilder sbA0w = 001.A0w("StatusCreationModel(sessionId=", str);
        sbA0w.append(", selectedAudience=");
        sbA0w.append(notesAudienceControlType);
        sbA0w.append(", entrypoint=");
        sbA0w.append(msgrNoteEntryPoint);
        sbA0w.append(", clientMutationId=");
        sbA0w.append(str2);
        sbA0w.append(", expirationTimestampMs=");
        sbA0w.append(j);
        sbA0w.append(7Bq.A00(663));
        sbA0w.append(list);
        sbA0w.append(7Bq.A00(644));
        sbA0w.append(list2);
        sbA0w.append(", audienceListType=");
        sbA0w.append(num);
        sbA0w.append(", customAudienceIds=");
        sbA0w.append(list3);
        sbA0w.append(", shareWithAudienceMemberIds=");
        sbA0w.append(list4);
        sbA0w.append(", quicksnapAudienceId=");
        sbA0w.append(str3);
        sbA0w.append(", creationEntryPoint=");
        sbA0w.append(str4);
        sbA0w.append(", creationPlaceholderPrompt=");
        sbA0w.append(str5);
        sbA0w.append(", isMultipleStatusCreation=");
        sbA0w.append(z);
        sbA0w.append(", clientCreationTimeMs=");
        sbA0w.append(l);
        return 4HX.A0l(", serverStatusId=", str6, sbA0w);
    }
}
