package com.facebook.presence.status.creation.composer.viewmodel;

import X.001;
import X.04M;
import X.0S4;
import X.0ZN;
import X.18k;
import X.190;
import X.1EX;
import X.1G9;
import X.1HI;
import X.5Bx;
import X.5Oq;
import X.C2425Lbm;
import X.C5332Mmc;
import X.C5784MvU;
import X.C5785MvV;
import X.HqC;
import X.InterfaceC6657NQc;
import X.MX1;
import X.MZW;
import X.RfF;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.status.creation.mutator.StatusCreationMutationUseCase$createStatus$2;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel$createStatus$1", f = "StatusComposerViewModel.kt", l = {2842, 2866}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusComposerViewModel$createStatus$1 extends Vuz implements fum {
    public final /* synthetic */ C2425Lbm $audiencePublishConfig;
    public final /* synthetic */ String $creationEntryPoint;
    public final /* synthetic */ MsgrNoteEntryPoint $entrypoint;
    public final /* synthetic */ long $expirationHours;
    public final /* synthetic */ boolean $isShareWithAudiencePickerEnabled;
    public final /* synthetic */ AudienceType $snapshotAudienceType;
    public final /* synthetic */ String $snapshotCreationPlaceholderPrompt;
    public final /* synthetic */ String $snapshotEntryPointString;
    public final /* synthetic */ List $snapshotMoodHaloColors;
    public final /* synthetic */ List $snapshotPickedMemberIds;
    public final /* synthetic */ String $snapshotQuicksnapAudienceId;
    public final /* synthetic */ 5Oq $snapshotRestore;
    public final /* synthetic */ String $snapshotSessionId;
    public final /* synthetic */ List $snapshotStatusElements;
    public final /* synthetic */ C5332Mmc $statusCreationLogger;
    public final /* synthetic */ MZW $statusCreationQPLLogger;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ StatusComposerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusComposerViewModel$createStatus$1(MsgrNoteEntryPoint msgrNoteEntryPoint, AudienceType audienceType, StatusComposerViewModel statusComposerViewModel, C5332Mmc c5332Mmc, C2425Lbm c2425Lbm, MZW mzw, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, 5Bx r17, 5Oq r18, long j, boolean z) {
        super(2, r17);
        this.$snapshotRestore = r18;
        this.$snapshotAudienceType = audienceType;
        this.$snapshotQuicksnapAudienceId = str;
        this.this$0 = statusComposerViewModel;
        this.$snapshotStatusElements = list;
        this.$snapshotPickedMemberIds = list2;
        this.$expirationHours = j;
        this.$statusCreationLogger = c5332Mmc;
        this.$statusCreationQPLLogger = mzw;
        this.$audiencePublishConfig = c2425Lbm;
        this.$entrypoint = msgrNoteEntryPoint;
        this.$creationEntryPoint = str2;
        this.$snapshotMoodHaloColors = list3;
        this.$snapshotCreationPlaceholderPrompt = str3;
        this.$snapshotSessionId = str4;
        this.$snapshotEntryPointString = str5;
        this.$isShareWithAudiencePickerEnabled = z;
    }

    public final 5Bx create(Object obj, 5Bx r38) {
        5Oq r1 = this.$snapshotRestore;
        AudienceType audienceType = this.$snapshotAudienceType;
        String str = this.$snapshotQuicksnapAudienceId;
        StatusComposerViewModel statusComposerViewModel = this.this$0;
        List list = this.$snapshotStatusElements;
        List list2 = this.$snapshotPickedMemberIds;
        long j = this.$expirationHours;
        C5332Mmc c5332Mmc = this.$statusCreationLogger;
        MZW mzw = this.$statusCreationQPLLogger;
        C2425Lbm c2425Lbm = this.$audiencePublishConfig;
        return new StatusComposerViewModel$createStatus$1(this.$entrypoint, audienceType, statusComposerViewModel, c5332Mmc, c2425Lbm, mzw, str, this.$creationEntryPoint, this.$snapshotCreationPlaceholderPrompt, this.$snapshotSessionId, this.$snapshotEntryPointString, list, list2, this.$snapshotMoodHaloColors, r38, r1, j, this.$isShareWithAudiencePickerEnabled);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7 A[LOOP:1: B:44:0x00a1->B:46:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        InterfaceC6657NQc interfaceC6657NQc;
        ?? A0z;
        AudienceSelection audienceSelection;
        List list;
        Iterator it;
        MX1 mx1;
        FbUserSession fbUserSession;
        Object objA00;
        Object objAQi = obj;
        1HI r12 = 1HI.A02;
        int i = this.label;
        ?? r29 = 0;
        r29 = 0;
        r29 = 0;
        r29 = 0;
        if (i != 0) {
            if (i == 1) {
                04M.A01(objAQi);
            } else {
                if (i != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objAQi);
            }
            return Unit.INSTANCE;
        }
        04M.A01(objAQi);
        5Oq r1 = this.$snapshotRestore;
        if (r1 != null) {
            this.label = 1;
            objAQi = r1.AQi(this);
            if (objAQi == r12) {
                return r12;
            }
        } else {
            interfaceC6657NQc = null;
        }
        if (this.$snapshotAudienceType == AudienceType.A04 || !(this.$snapshotQuicksnapAudienceId == null || (interfaceC6657NQc instanceof C5785MvV))) {
            A0z = this.$snapshotPickedMemberIds;
            if (!this.$isShareWithAudiencePickerEnabled && A0z != 0) {
                r29 = A0z;
            } else if (interfaceC6657NQc != null && (interfaceC6657NQc instanceof C5784MvU) && (audienceSelection = ((C5784MvU) interfaceC6657NQc).A00) != null && (list = audienceSelection.A05) != null) {
                A0z = 001.A0z();
                it = list.iterator();
                while (it.hasNext()) {
                    HqC.A1W(001.A0n(it), (AbstractCollection) A0z);
                }
                r29 = A0z;
            }
            mx1 = (MX1) this.this$0.A0p.getValue();
            fbUserSession = this.this$0.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            long j = this.$expirationHours;
            C5332Mmc c5332Mmc = this.$statusCreationLogger;
            MZW mzw = this.$statusCreationQPLLogger;
            C2425Lbm c2425Lbm = this.$audiencePublishConfig;
            MsgrNoteEntryPoint msgrNoteEntryPoint = this.$entrypoint;
            String str = this.$creationEntryPoint;
            List list2 = this.$snapshotStatusElements;
            List list3 = this.$snapshotMoodHaloColors;
            String str2 = this.$snapshotCreationPlaceholderPrompt;
            String str3 = this.$snapshotSessionId;
            String str4 = this.$snapshotEntryPointString;
            AudienceType audienceType = this.$snapshotAudienceType;
            String str5 = this.$snapshotQuicksnapAudienceId;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            objA00 = 1G9.A00(this, 1EX.A00(), new StatusCreationMutationUseCase$createStatus$2(msgrNoteEntryPoint, fbUserSession, audienceType, c5332Mmc, mx1, c2425Lbm, mzw, str3, str5, str, str2, str4, list2, list3, r29, null, j));
            if (objA00 != r12) {
                objA00 = Unit.INSTANCE;
            }
            if (objA00 == r12) {
                return r12;
            }
        } else {
            StatusComposerViewModel statusComposerViewModel = this.this$0;
            if (statusComposerViewModel.A0M == this.$snapshotRestore) {
                statusComposerViewModel.A0a();
            }
            List list4 = this.$snapshotStatusElements;
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj2 : list4) {
                if (obj2 instanceof StatusElementModel$StatusAudioElementModel) {
                    arrayListA0z.add(obj2);
                }
            }
            StatusComposerViewModel.A0G(arrayListA0z);
            190.A03(213720);
            RfF.A00(0ZN.A00(), 0ZN.A00().getString(2132038389));
        }
        return Unit.INSTANCE;
        interfaceC6657NQc = (InterfaceC6657NQc) objAQi;
        if (this.$snapshotAudienceType == AudienceType.A04) {
            A0z = this.$snapshotPickedMemberIds;
            if (!this.$isShareWithAudiencePickerEnabled) {
                if (interfaceC6657NQc != null) {
                    A0z = 001.A0z();
                    it = list.iterator();
                    while (it.hasNext()) {
                        HqC.A1W(001.A0n(it), (AbstractCollection) A0z);
                    }
                    r29 = A0z;
                }
            } else if (interfaceC6657NQc != null) {
                A0z = 001.A0z();
                it = list.iterator();
                while (it.hasNext()) {
                    HqC.A1W(001.A0n(it), (AbstractCollection) A0z);
                }
                r29 = A0z;
            }
            mx1 = (MX1) this.this$0.A0p.getValue();
            fbUserSession = this.this$0.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            long j2 = this.$expirationHours;
            C5332Mmc c5332Mmc2 = this.$statusCreationLogger;
            MZW mzw2 = this.$statusCreationQPLLogger;
            C2425Lbm c2425Lbm2 = this.$audiencePublishConfig;
            MsgrNoteEntryPoint msgrNoteEntryPoint2 = this.$entrypoint;
            String str6 = this.$creationEntryPoint;
            List list5 = this.$snapshotStatusElements;
            List list6 = this.$snapshotMoodHaloColors;
            String str7 = this.$snapshotCreationPlaceholderPrompt;
            String str8 = this.$snapshotSessionId;
            String str9 = this.$snapshotEntryPointString;
            AudienceType audienceType2 = this.$snapshotAudienceType;
            String str10 = this.$snapshotQuicksnapAudienceId;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            objA00 = 1G9.A00(this, 1EX.A00(), new StatusCreationMutationUseCase$createStatus$2(msgrNoteEntryPoint2, fbUserSession, audienceType2, c5332Mmc2, mx1, c2425Lbm2, mzw2, str8, str10, str6, str7, str9, list5, list6, r29, null, j2));
            if (objA00 != r12) {
                objA00 = Unit.INSTANCE;
            }
            if (objA00 == r12) {
                return r12;
            }
        } else {
            A0z = this.$snapshotPickedMemberIds;
            if (!this.$isShareWithAudiencePickerEnabled) {
                if (interfaceC6657NQc != null) {
                    A0z = 001.A0z();
                    it = list.iterator();
                    while (it.hasNext()) {
                        HqC.A1W(001.A0n(it), (AbstractCollection) A0z);
                    }
                    r29 = A0z;
                }
            } else if (interfaceC6657NQc != null) {
                A0z = 001.A0z();
                it = list.iterator();
                while (it.hasNext()) {
                    HqC.A1W(001.A0n(it), (AbstractCollection) A0z);
                }
                r29 = A0z;
            }
            mx1 = (MX1) this.this$0.A0p.getValue();
            fbUserSession = this.this$0.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            long j3 = this.$expirationHours;
            C5332Mmc c5332Mmc3 = this.$statusCreationLogger;
            MZW mzw3 = this.$statusCreationQPLLogger;
            C2425Lbm c2425Lbm3 = this.$audiencePublishConfig;
            MsgrNoteEntryPoint msgrNoteEntryPoint3 = this.$entrypoint;
            String str11 = this.$creationEntryPoint;
            List list7 = this.$snapshotStatusElements;
            List list8 = this.$snapshotMoodHaloColors;
            String str12 = this.$snapshotCreationPlaceholderPrompt;
            String str13 = this.$snapshotSessionId;
            String str14 = this.$snapshotEntryPointString;
            AudienceType audienceType3 = this.$snapshotAudienceType;
            String str15 = this.$snapshotQuicksnapAudienceId;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            objA00 = 1G9.A00(this, 1EX.A00(), new StatusCreationMutationUseCase$createStatus$2(msgrNoteEntryPoint3, fbUserSession, audienceType3, c5332Mmc3, mx1, c2425Lbm3, mzw3, str13, str15, str11, str12, str14, list7, list8, r29, null, j3));
            if (objA00 != r12) {
                objA00 = Unit.INSTANCE;
            }
            if (objA00 == r12) {
                return r12;
            }
        }
        return Unit.INSTANCE;
    }
}
