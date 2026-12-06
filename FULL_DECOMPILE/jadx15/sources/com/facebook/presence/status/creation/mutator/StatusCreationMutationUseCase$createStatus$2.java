package com.facebook.presence.status.creation.mutator;

import X.001;
import X.002;
import X.04M;
import X.0Up;
import X.0V3;
import X.0ry;
import X.18k;
import X.18l;
import X.190;
import X.195;
import X.19I;
import X.1B2;
import X.1D6;
import X.1HI;
import X.2OW;
import X.39B;
import X.4OY;
import X.4g6;
import X.5Bx;
import X.7Bq;
import X.7Br;
import X.7zw;
import X.7zx;
import X.9Jz;
import X.9ef;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C2425Lbm;
import X.C5286MlD;
import X.C5332Mmc;
import X.Dhi;
import X.Dhk;
import X.EnumC4240MHp;
import X.MX1;
import X.MZW;
import X.QJa;
import X.QJb;
import X.S2a;
import X.Vuz;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.muteng.common.MutationEngine;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.status.data.model.StatusCreationModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.status.creation.mutator.StatusCreationMutationUseCase$createStatus$2", f = "StatusCreationMutationUseCase.kt", l = {111, 120}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusCreationMutationUseCase$createStatus$2 extends Vuz implements fum {
    public final /* synthetic */ C2425Lbm $audiencePublishConfig;
    public final /* synthetic */ String $creationEntryPoint;
    public final /* synthetic */ String $creationPlaceholderPrompt;
    public final /* synthetic */ MsgrNoteEntryPoint $entrypoint;
    public final /* synthetic */ long $expirationHours;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ List $moodHaloColors;
    public final /* synthetic */ String $quicksnapAudienceId;
    public final /* synthetic */ List $shareWithAudienceMemberIds;
    public final /* synthetic */ AudienceType $shareWithAudienceType;
    public final /* synthetic */ String $snapshotEntryPointString;
    public final /* synthetic */ String $snapshotSessionId;
    public final /* synthetic */ C5332Mmc $statusCreationLogger;
    public final /* synthetic */ MZW $statusCreationQPLLogger;
    public final /* synthetic */ List $statusElements;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public final /* synthetic */ MX1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusCreationMutationUseCase$createStatus$2(MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession, AudienceType audienceType, C5332Mmc c5332Mmc, MX1 mx1, C2425Lbm c2425Lbm, MZW mzw, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, 5Bx r18, long j) {
        super(2, r18);
        this.$fbUserSession = fbUserSession;
        this.$snapshotSessionId = str;
        this.$statusCreationLogger = c5332Mmc;
        this.this$0 = mx1;
        this.$audiencePublishConfig = c2425Lbm;
        this.$entrypoint = msgrNoteEntryPoint;
        this.$expirationHours = j;
        this.$statusElements = list;
        this.$moodHaloColors = list2;
        this.$shareWithAudienceMemberIds = list3;
        this.$quicksnapAudienceId = str2;
        this.$creationEntryPoint = str3;
        this.$creationPlaceholderPrompt = str4;
        this.$snapshotEntryPointString = str5;
        this.$statusCreationQPLLogger = mzw;
        this.$shareWithAudienceType = audienceType;
    }

    public final 5Bx create(Object obj, 5Bx r37) {
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$snapshotSessionId;
        C5332Mmc c5332Mmc = this.$statusCreationLogger;
        MX1 mx1 = this.this$0;
        C2425Lbm c2425Lbm = this.$audiencePublishConfig;
        MsgrNoteEntryPoint msgrNoteEntryPoint = this.$entrypoint;
        long j = this.$expirationHours;
        List list = this.$statusElements;
        List list2 = this.$moodHaloColors;
        List list3 = this.$shareWithAudienceMemberIds;
        String str2 = this.$quicksnapAudienceId;
        String str3 = this.$creationEntryPoint;
        String str4 = this.$creationPlaceholderPrompt;
        String str5 = this.$snapshotEntryPointString;
        return new StatusCreationMutationUseCase$createStatus$2(msgrNoteEntryPoint, fbUserSession, this.$shareWithAudienceType, c5332Mmc, mx1, c2425Lbm, this.$statusCreationQPLLogger, str, str2, str3, str4, str5, list, list2, list3, r37, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:122:0x03d1 A[Catch: all -> 0x042e, CancellationException -> 0x0455, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0455, all -> 0x042e, blocks: (B:116:0x03af, B:120:0x03c3, B:122:0x03d1, B:127:0x042a, B:128:0x042d, B:124:0x0402, B:126:0x0410, B:97:0x0299, B:98:0x029c, B:99:0x033b, B:101:0x0341, B:102:0x0345, B:104:0x0363, B:106:0x0369, B:107:0x0370, B:108:0x0374, B:110:0x037a, B:18:0x0053, B:20:0x0062, B:21:0x0064, B:23:0x0082, B:24:0x008f, B:26:0x00a6, B:27:0x00ac, B:33:0x00c3, B:36:0x00cb, B:39:0x0113, B:47:0x0126, B:48:0x013f, B:50:0x0145, B:52:0x014d, B:53:0x0150, B:55:0x0154, B:56:0x0157, B:58:0x015b, B:59:0x015e, B:61:0x0162, B:62:0x0165, B:64:0x0169, B:65:0x016c, B:67:0x0170, B:68:0x0173, B:70:0x0177, B:71:0x017a, B:72:0x0180, B:74:0x018d, B:75:0x0193, B:76:0x019b, B:78:0x01a1, B:79:0x01a5, B:81:0x01bd, B:83:0x01cb, B:85:0x01d9, B:87:0x01e7, B:89:0x01f5, B:91:0x0203, B:94:0x0211, B:42:0x011a, B:44:0x0120, B:31:0x00bc), top: B:142:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0410 A[Catch: all -> 0x042e, CancellationException -> 0x0455, TryCatch #4 {CancellationException -> 0x0455, all -> 0x042e, blocks: (B:116:0x03af, B:120:0x03c3, B:122:0x03d1, B:127:0x042a, B:128:0x042d, B:124:0x0402, B:126:0x0410, B:97:0x0299, B:98:0x029c, B:99:0x033b, B:101:0x0341, B:102:0x0345, B:104:0x0363, B:106:0x0369, B:107:0x0370, B:108:0x0374, B:110:0x037a, B:18:0x0053, B:20:0x0062, B:21:0x0064, B:23:0x0082, B:24:0x008f, B:26:0x00a6, B:27:0x00ac, B:33:0x00c3, B:36:0x00cb, B:39:0x0113, B:47:0x0126, B:48:0x013f, B:50:0x0145, B:52:0x014d, B:53:0x0150, B:55:0x0154, B:56:0x0157, B:58:0x015b, B:59:0x015e, B:61:0x0162, B:62:0x0165, B:64:0x0169, B:65:0x016c, B:67:0x0170, B:68:0x0173, B:70:0x0177, B:71:0x017a, B:72:0x0180, B:74:0x018d, B:75:0x0193, B:76:0x019b, B:78:0x01a1, B:79:0x01a5, B:81:0x01bd, B:83:0x01cb, B:85:0x01d9, B:87:0x01e7, B:89:0x01f5, B:91:0x0203, B:94:0x0211, B:42:0x011a, B:44:0x0120, B:31:0x00bc), top: B:142:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        boolean zA1Y;
        long jA00;
        boolean zA1Y2;
        String str;
        String str2;
        Map mapA06;
        7zw r7;
        7zx r8;
        Object obj2;
        9ef r5;
        MutationEngine mutationEngine;
        C5286MlD c5286MlD;
        Integer num;
        int iIntValue;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA0n;
        short s;
        Integer num2;
        Object objA02 = obj;
        1HI r24 = 1HI.A02;
        int i2 = this.label;
        try {
            try {
                if (i2 == 0) {
                    04M.A01(objA02);
                    zA1Y = 18k.A1Y(1B2.A06(), 72342522173336955L);
                    String str3 = zA1Y ? this.$snapshotSessionId : this.$statusCreationLogger.A02;
                    String strA0f = 18l.A0f();
                    jA00 = 19I.A00(this.this$0.A00);
                    190.A03(98874);
                    csz.A0q(this.$fbUserSession, 0);
                    zA1Y2 = 2OW.A02() ? 18k.A1Y(1B2.A06(), 72342522181266879L) : false;
                    C2425Lbm c2425Lbm = this.$audiencePublishConfig;
                    NotesAudienceControlType notesAudienceControlType = c2425Lbm.A00;
                    MsgrNoteEntryPoint msgrNoteEntryPoint = this.$entrypoint;
                    long j = this.$expirationHours * 3600000;
                    List list = this.$statusElements;
                    List list2 = this.$moodHaloColors;
                    NotesAudienceListType notesAudienceListType = c2425Lbm.A01;
                    Integer numA0v = notesAudienceListType != null ? 7Br.A0v(notesAudienceListType.value) : null;
                    List list3 = c2425Lbm.A03;
                    List list4 = this.$shareWithAudienceMemberIds;
                    AudienceType audienceType = this.$shareWithAudienceType;
                    AudienceType audienceType2 = AudienceType.A04;
                    List list5 = audienceType == audienceType2 ? list4 : null;
                    String str4 = audienceType == audienceType2 ? this.$quicksnapAudienceId : null;
                    String str5 = this.$creationEntryPoint;
                    String str6 = this.$creationPlaceholderPrompt;
                    Long lA0w = 7Br.A0w(jA00);
                    0V3[] r0 = StatusCreationModel.A0G;
                    AbstractC1602L6v.A19(1, 2, notesAudienceControlType, msgrNoteEntryPoint, list);
                    csz.A0j(list2);
                    StatusCreationModel statusCreationModel = new StatusCreationModel();
                    statusCreationModel.A0A = str3;
                    statusCreationModel.A02 = notesAudienceControlType;
                    statusCreationModel.A01 = msgrNoteEntryPoint;
                    statusCreationModel.A05 = strA0f;
                    statusCreationModel.A00 = j;
                    statusCreationModel.A0E = list;
                    statusCreationModel.A0C = list2;
                    statusCreationModel.A03 = numA0v;
                    statusCreationModel.A0B = list3;
                    statusCreationModel.A0D = list5;
                    statusCreationModel.A08 = str4;
                    statusCreationModel.A06 = str5;
                    statusCreationModel.A07 = str6;
                    statusCreationModel.A0F = zA1Y2;
                    statusCreationModel.A04 = lA0w;
                    statusCreationModel.A09 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    str = strA0f;
                    if (zA1Y) {
                        str2 = this.$snapshotEntryPointString;
                        if (str2 == null) {
                            str2 = "";
                        }
                    } else {
                        EnumC4240MHp enumC4240MHp = this.$statusCreationLogger.A00;
                        if (enumC4240MHp == null || (str2 = enumC4240MHp.mValue) == null) {
                            str2 = "";
                        }
                    }
                    List list6 = this.$statusElements;
                    csz.A0n(list6);
                    csz.A0q(str2, 1);
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = 0;
                    for (Object obj3 : list6) {
                        if (obj3 instanceof StatusElementModel.StatusActivityElementModel) {
                            i3++;
                        } else if (obj3 instanceof StatusElementModel.StatusMusicElementModel) {
                            i4++;
                        } else if (obj3 instanceof StatusElementModel.StatusLocationElementModel) {
                            i6++;
                        } else if (obj3 instanceof StatusElementModel.StatusPhotoElementModel) {
                            i7++;
                        } else if (obj3 instanceof StatusElementModel.StatusEmojiElementModel) {
                            i5++;
                        } else if (obj3 instanceof StatusElementModel.StatusGifElementModel) {
                            i8++;
                        } else {
                            if (!(obj3 instanceof StatusElementModel$StatusAudioElementModel)) {
                                throw 18k.A1A();
                            }
                            i9++;
                        }
                    }
                    1D6 r1 = new 1D6();
                    r1.put("entry_point", str2);
                    if (str3 != null) {
                        r1.put("session_id", str3);
                    }
                    ArrayList arrayListA02 = 39B.A02(list6);
                    Iterator it = list6.iterator();
                    while (it.hasNext()) {
                        AbstractC1603L6w.A1V(arrayListA02, it);
                    }
                    r1.put("element_types", 39B.A01(",", QJb.A1N(QJb.A1K(arrayListA02))));
                    r1.put("has_emoji", String.valueOf(002.A0p(i5)));
                    r1.put("has_photo", String.valueOf(002.A0p(i7)));
                    r1.put("has_music", String.valueOf(002.A0p(i4)));
                    r1.put("has_text", String.valueOf(002.A0p(i3)));
                    r1.put("has_location", String.valueOf(002.A0p(i6)));
                    r1.put("has_gif", String.valueOf(002.A0p(i8)));
                    r1.put("has_audio", String.valueOf(i9 > 0));
                    Dhk.A1C("status_activity_count", r1, i3);
                    Dhk.A1C("status_music_count", r1, i4);
                    Dhk.A1C("status_location_count", r1, i6);
                    Dhk.A1C("status_photo_count", r1, i7);
                    Dhk.A1C("status_emoji_count", r1, i5);
                    Dhk.A1C("status_gif_count", r1, i8);
                    Dhk.A1C("status_audio_count", r1, i9);
                    r1.put("status_total_element_count", String.valueOf(list6.size()));
                    mapA06 = r1.A06();
                    S2a s2a = new S2a();
                    r7 = 7zw.A03;
                    r8 = 7zx.A06;
                    this.L$0 = null;
                    this.L$1 = strA0f;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = str2;
                    this.L$5 = mapA06;
                    this.L$6 = null;
                    this.L$7 = strA0f;
                    this.L$8 = r7;
                    this.L$9 = r8;
                    this.Z$0 = zA1Y;
                    this.J$0 = jA00;
                    this.Z$1 = zA1Y2;
                    this.label = 1;
                    objA02 = s2a.A00.A02(statusCreationModel, 9Jz.A03(4g6.A01(StatusCreationModel.class), 4OY.A00));
                    obj2 = strA0f;
                    if (objA02 == r24) {
                        return r24;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw 18k.A0i();
                        }
                        c5286MlD = (C5286MlD) this.L$9;
                        obj2 = this.L$1;
                        try {
                            04M.A01(objA02);
                            AbstractC1602L6v.A0n(this.$statusCreationQPLLogger.A00).markerEnd(971374593, (short) 2);
                            return Unit.INSTANCE;
                        } catch (CancellationException e) {
                            e = e;
                            csz.A0q(obj2, 0);
                            num2 = (Integer) c5286MlD.A02.remove(obj2);
                            if (num2 != null) {
                                throw e;
                            }
                            iIntValue = num2.intValue();
                            i = 971386079;
                            AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIntValue, "retry_count", 0);
                            quickPerformanceLoggerA0n = AbstractC1602L6v.A0n(c5286MlD.A01);
                            s = 4;
                            quickPerformanceLoggerA0n.markerEnd(i, iIntValue, s);
                            throw e;
                        } catch (Throwable th) {
                            e = th;
                            csz.A0q(obj2, 0);
                            num = (Integer) c5286MlD.A02.remove(obj2);
                            if (num != null) {
                                throw e;
                            }
                            iIntValue = num.intValue();
                            i = 971386079;
                            AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIntValue, 7Bq.A00(1350), "enqueue");
                            C5286MlD.A01(c5286MlD, e, iIntValue);
                            AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIntValue, "retry_count", 0);
                            quickPerformanceLoggerA0n = AbstractC1602L6v.A0n(c5286MlD.A01);
                            s = 3;
                            quickPerformanceLoggerA0n.markerEnd(i, iIntValue, s);
                            throw e;
                        }
                    }
                    zA1Y2 = this.Z$1;
                    jA00 = this.J$0;
                    zA1Y = this.Z$0;
                    r8 = (7zx) this.L$9;
                    r7 = (7zw) this.L$8;
                    String str7 = (String) this.L$7;
                    mapA06 = (Map) this.L$5;
                    str2 = (String) this.L$4;
                    Object obj4 = this.L$1;
                    04M.A01(objA02);
                    obj2 = obj4;
                    str = str7;
                }
                this.L$0 = null;
                this.L$1 = obj2;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.L$9 = c5286MlD;
                this.Z$0 = zA1Y;
                this.J$0 = jA00;
                this.Z$1 = zA1Y2;
                this.label = 2;
                if (mutationEngine.FON(r5, this) == r24) {
                    return r24;
                }
                AbstractC1602L6v.A0n(this.$statusCreationQPLLogger.A00).markerEnd(971374593, (short) 2);
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                e = e2;
                csz.A0q(obj2, 0);
                num2 = (Integer) c5286MlD.A02.remove(obj2);
                if (num2 != null) {
                    throw e;
                }
                iIntValue = num2.intValue();
                i = 971386079;
                AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIntValue, "retry_count", 0);
                quickPerformanceLoggerA0n = AbstractC1602L6v.A0n(c5286MlD.A01);
                s = 4;
                quickPerformanceLoggerA0n.markerEnd(i, iIntValue, s);
                throw e;
            } catch (Throwable th2) {
                e = th2;
                csz.A0q(obj2, 0);
                num = (Integer) c5286MlD.A02.remove(obj2);
                if (num != null) {
                    throw e;
                }
                iIntValue = num.intValue();
                i = 971386079;
                AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIntValue, 7Bq.A00(1350), "enqueue");
                C5286MlD.A01(c5286MlD, e, iIntValue);
                AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIntValue, "retry_count", 0);
                quickPerformanceLoggerA0n = AbstractC1602L6v.A0n(c5286MlD.A01);
                s = 3;
                quickPerformanceLoggerA0n.markerEnd(i, iIntValue, s);
                throw e;
            }
            r5 = new 9ef(r7, r8, (Long) null, str, (String) objA02, QJa.A00, mapA06, 0, System.nanoTime(), System.nanoTime());
            mutationEngine = (MutationEngine) 195.A02(131118);
            AbstractC1602L6v.A0n(this.$statusCreationQPLLogger.A00).markerPoint(971374593, "mutation_engine_publish_start");
            c5286MlD = (C5286MlD) 195.A02(131420);
            List list7 = this.$statusElements;
            csz.A0q(obj2, 0);
            csz.A0q(list7, 1);
            csz.A0q(str2, 2);
            int iIncrementAndGet = c5286MlD.A03.incrementAndGet();
            001.A1H(obj2, c5286MlD.A02, iIncrementAndGet);
            boolean z = false;
            AbstractC1602L6v.A0n(c5286MlD.A01).markerStartWithCancelPolicy(971386079, false, iIncrementAndGet);
            AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIncrementAndGet, "app_family", Dhi.A0k((0ry) 18k.A0n(c5286MlD.A00)));
            AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, iIncrementAndGet, "entry_point", str2);
            QuickPerformanceLogger quickPerformanceLoggerA0n2 = AbstractC1602L6v.A0n(c5286MlD.A01);
            ArrayList arrayListA03 = 39B.A02(list7);
            Iterator it2 = list7.iterator();
            while (it2.hasNext()) {
                AbstractC1603L6w.A1V(arrayListA03, it2);
            }
            quickPerformanceLoggerA0n2.markerAnnotate(971386079, iIncrementAndGet, "element_types", 39B.A01(",", QJb.A1N(QJb.A1K(arrayListA03))));
            QuickPerformanceLogger quickPerformanceLoggerA0n3 = AbstractC1602L6v.A0n(c5286MlD.A01);
            if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                Iterator it3 = list7.iterator();
                while (it3.hasNext()) {
                    if (it3.next() instanceof StatusElementModel.StatusPhotoElementModel) {
                        z = true;
                        break;
                    }
                }
            }
            quickPerformanceLoggerA0n3.markerAnnotate(971386079, iIncrementAndGet, "has_photo", z);
        } catch (CancellationException e3) {
            int i10 = 971374593;
            QuickPerformanceLogger quickPerformanceLoggerA0n4 = AbstractC1602L6v.A0n(this.$statusCreationQPLLogger.A00);
            short s2 = 4;
            throw e3;
        } finally {
            MZW mzw = this.$statusCreationQPLLogger;
            int i11 = 971374593;
            QuickPerformanceLogger quickPerformanceLoggerA0n5 = AbstractC1602L6v.A0n(mzw.A00);
            String message = th.getMessage();
            if (message == null) {
                message = 001.A0d(th);
            }
            quickPerformanceLoggerA0n5.markerAnnotate(i11, "error_message", message);
            AbstractC1602L6v.A0n(mzw.A00).markerEnd(i11, (short) 3);
        }
    }
}
