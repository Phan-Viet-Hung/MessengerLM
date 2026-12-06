package com.facebook.presence.note.ui.creation;

import X.04M;
import X.0S4;
import X.0Up;
import X.18k;
import X.1EX;
import X.1Ef;
import X.1F2;
import X.1G9;
import X.1HI;
import X.4aA;
import X.4ax;
import X.5Bx;
import X.5Oq;
import X.7Br;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C2492Ld0;
import X.C5785MvV;
import X.C5818Mw2;
import X.C5819Mw3;
import X.InterfaceC6664NQj;
import X.L8I;
import X.M0R;
import X.M0S;
import X.MIP;
import X.NIB;
import X.Vuz;
import X.csz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.mentions.NotesMentionsController$sendMentionMessagesToThread$1;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.note.ui.creation.NotesCreationFragment$createNote$2", f = "NotesCreationFragment.kt", l = {2400, 2402, 2423}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class NotesCreationFragment$createNote$2 extends Vuz implements fum {
    public final /* synthetic */ NotesAudienceControlType $audienceControlType;
    public final /* synthetic */ String $carriedAudienceId;
    public final /* synthetic */ List $mentions;
    public final /* synthetic */ C2492Ld0 $noteMutatorModel;
    public final /* synthetic */ String $noteTextForMentionMessage;
    public final /* synthetic */ NoteTypeEnum $noteType;
    public final /* synthetic */ String $pickedListAtTap;
    public final /* synthetic */ 5Oq $restoreAtTap;
    public final /* synthetic */ String $sessionId;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ NotesCreationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesCreationFragment$createNote$2(NoteTypeEnum noteTypeEnum, C2492Ld0 c2492Ld0, NotesAudienceControlType notesAudienceControlType, NotesCreationFragment notesCreationFragment, String str, String str2, String str3, String str4, List list, 5Bx r11, 5Oq r12) {
        super(2, r11);
        this.this$0 = notesCreationFragment;
        this.$pickedListAtTap = str;
        this.$restoreAtTap = r12;
        this.$carriedAudienceId = str2;
        this.$noteMutatorModel = c2492Ld0;
        this.$sessionId = str3;
        this.$audienceControlType = notesAudienceControlType;
        this.$noteType = noteTypeEnum;
        this.$mentions = list;
        this.$noteTextForMentionMessage = str4;
    }

    public final 5Bx create(Object obj, 5Bx r14) {
        NotesCreationFragment notesCreationFragment = this.this$0;
        String str = this.$pickedListAtTap;
        5Oq r11 = this.$restoreAtTap;
        String str2 = this.$carriedAudienceId;
        C2492Ld0 c2492Ld0 = this.$noteMutatorModel;
        String str3 = this.$sessionId;
        NotesAudienceControlType notesAudienceControlType = this.$audienceControlType;
        return new NotesCreationFragment$createNote$2(this.$noteType, c2492Ld0, notesAudienceControlType, notesCreationFragment, str, str2, str3, this.$noteTextForMentionMessage, this.$mentions, r14, r11);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x0136  */
    /* JADX WARN: Code duplicated, block: B:41:0x013e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0162  */
    /* JADX WARN: Code duplicated, block: B:53:0x0194  */
    /* JADX WARN: Code duplicated, block: B:55:0x019f  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x0215  */
    public final Object invokeSuspend(Object obj) throws 0S4, 0Up {
        Object activity;
        int i;
        Object obj2;
        boolean z;
        C2492Ld0 c2492Ld0;
        NotesRepository notesRepository;
        String str;
        NotesAudienceControlType notesAudienceControlType;
        MsgrNoteEntryPoint msgrNoteEntryPoint;
        1F2 r4;
        fum fumVarA0R;
        MIP mip;
        fum nib;
        4aA r8;
        String str2;
        MsgrNoteEntryPoint msgrNoteEntryPoint2;
        Object obj3;
        Long lA0w;
        NotesCreationFragment notesCreationFragment;
        NotesMentionsController notesMentionsController;
        Context context;
        String str3;
        NoteWithUserInfo noteWithUserInfo;
        Note note;
        Object objAQi = obj;
        1HI r13 = 1HI.A02;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                activity = this.L$0;
                04M.A01(objAQi);
            } else {
                if (i2 == 2) {
                    i = this.I$0;
                    activity = this.L$0;
                    04M.A01(objAQi);
                    obj2 = (InterfaceC6664NQj) objAQi;
                    if (obj2 instanceof C5819Mw3) {
                        r4 = 1Ef.A01(1EX.A06(false));
                        fumVarA0R = L8I.A0R(activity, null, 66);
                    } else {
                        z = obj2 instanceof C5818Mw2;
                        c2492Ld0 = this.$noteMutatorModel;
                        if (z) {
                            List list = ((C5818Mw2) obj2).A00;
                            String str4 = c2492Ld0.A0J;
                            long j = c2492Ld0.A00;
                            NoteTypeEnum noteTypeEnum = c2492Ld0.A02;
                            Long l = c2492Ld0.A08;
                            String str5 = c2492Ld0.A0B;
                            Boolean bool = c2492Ld0.A06;
                            String str6 = c2492Ld0.A0I;
                            String str7 = c2492Ld0.A0F;
                            String str8 = c2492Ld0.A0H;
                            String str9 = c2492Ld0.A0G;
                            Long l2 = c2492Ld0.A0A;
                            String str10 = c2492Ld0.A0C;
                            Integer num = c2492Ld0.A07;
                            boolean z2 = c2492Ld0.A0Q;
                            List list2 = c2492Ld0.A0L;
                            GIFMetadata gIFMetadata = c2492Ld0.A01;
                            Long l3 = c2492Ld0.A09;
                            NotePresentation notePresentation = c2492Ld0.A03;
                            Capabilities capabilities = c2492Ld0.A05;
                            boolean z3 = c2492Ld0.A0P;
                            List list3 = c2492Ld0.A0N;
                            List list4 = c2492Ld0.A0M;
                            NotesAudienceControlType notesAudienceControlType2 = c2492Ld0.A04;
                            String str11 = c2492Ld0.A0E;
                            boolean z4 = c2492Ld0.A0O;
                            String str12 = c2492Ld0.A0D;
                            csz.A0q(noteTypeEnum, 2);
                            csz.A0q(capabilities, 19);
                            c2492Ld0 = new C2492Ld0(gIFMetadata, noteTypeEnum, notePresentation, notesAudienceControlType2, capabilities, bool, num, l, l2, l3, str4, str5, str6, str7, str8, str9, str10, str11, str12, list2, list, list3, list4, j, z2, z3, z4);
                        }
                        notesRepository = (NotesRepository) this.this$0.A1E.getValue();
                        str = this.$sessionId;
                        notesAudienceControlType = this.$audienceControlType;
                        msgrNoteEntryPoint = this.this$0.A05;
                        if (msgrNoteEntryPoint == null) {
                            csz.A0x("entrypoint");
                            throw 0S4.createAndThrow();
                        }
                        this.L$0 = activity;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.I$0 = i;
                        this.label = 3;
                        objAQi = notesRepository.Fkq(msgrNoteEntryPoint, c2492Ld0, notesAudienceControlType, str, this);
                        if (objAQi == r13) {
                            return r13;
                        }
                    }
                    1G9.A07(fumVarA0R, r4);
                    return Unit.INSTANCE;
                }
                if (i2 != 3) {
                    throw 18k.A0i();
                }
                activity = this.L$0;
                04M.A01(objAQi);
            }
            mip = (MIP) objAQi;
            if (mip instanceof M0R) {
                r8 = AbstractC1601L6u.A0e(this.this$0);
                str2 = this.$sessionId;
                msgrNoteEntryPoint2 = this.this$0.A05;
                if (msgrNoteEntryPoint2 == null) {
                    csz.A0x("entrypoint");
                    throw 0S4.createAndThrow();
                }
                obj3 = ((M0R) mip).A00;
                if ((obj3 instanceof NoteWithUserInfo) || (noteWithUserInfo = (NoteWithUserInfo) obj3) == null || (note = noteWithUserInfo.A00) == null) {
                    lA0w = null;
                } else {
                    lA0w = 7Br.A0w(note.A05);
                }
                NoteTypeEnum noteTypeEnum2 = this.$noteType;
                csz.A0q(noteTypeEnum2, 3);
                4ax.A08(msgrNoteEntryPoint2, noteTypeEnum2, 4aA.A00(r8), false, (Long) null, lA0w, str2, 4, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                notesCreationFragment = this.this$0;
                notesMentionsController = notesCreationFragment.A0C;
                if (notesMentionsController == null) {
                    csz.A0x("mentionsController");
                    throw 0S4.createAndThrow();
                }
                context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                }
                List list5 = this.$mentions;
                str3 = this.$noteTextForMentionMessage;
                if (str3 == null) {
                    str3 = "";
                }
                NoteTypeEnum noteTypeEnum3 = this.$noteType;
                long jA01 = NotesCreationFragment.A01(notesCreationFragment);
                NotesAudienceControlType notesAudienceControlType3 = this.$audienceControlType;
                AbstractC1602L6v.A19(1, 3, list5, noteTypeEnum3, notesAudienceControlType3);
                1G9.A07(new NotesMentionsController$sendMentionMessagesToThread$1(context, noteTypeEnum3, notesMentionsController, notesAudienceControlType3, str3, list5, null, jA01), 1EX.A08());
                r4 = 1Ef.A01(1EX.A06(false));
                nib = L8I.A0R(this.this$0, null, 67);
            } else {
                if (!(mip instanceof M0S)) {
                    throw 18k.A1A();
                }
                4aA.A00(AbstractC1601L6u.A0e(this.this$0)).A0E();
                r4 = 1Ef.A01(1EX.A06(false));
                nib = new NIB(activity, mip, (5Bx) null, 63);
            }
            fumVarA0R = nib;
            1G9.A07(fumVarA0R, r4);
            return Unit.INSTANCE;
        }
        04M.A01(objAQi);
        activity = this.this$0.getActivity();
        if (this.$pickedListAtTap != null) {
            5Oq r5 = this.$restoreAtTap;
            if (r5 != null) {
                this.L$0 = activity;
                this.label = 1;
                objAQi = r5.AQi(this);
                if (objAQi == r13) {
                    return r13;
                }
            } else {
                objAQi = null;
            }
        }
        i = 0;
        NotesCreationFragment notesCreationFragment2 = this.this$0;
        String str13 = this.$carriedAudienceId;
        this.L$0 = activity;
        this.I$0 = 0;
        this.label = 2;
        objAQi = NotesCreationFragment.A06(notesCreationFragment2, str13, this);
        if (objAQi == r13) {
            return r13;
        }
        obj2 = (InterfaceC6664NQj) objAQi;
        if (obj2 instanceof C5819Mw3) {
            r4 = 1Ef.A01(1EX.A06(false));
            fumVarA0R = L8I.A0R(activity, null, 66);
        } else {
            z = obj2 instanceof C5818Mw2;
            c2492Ld0 = this.$noteMutatorModel;
            if (z) {
                List list6 = ((C5818Mw2) obj2).A00;
                String str14 = c2492Ld0.A0J;
                long j2 = c2492Ld0.A00;
                NoteTypeEnum noteTypeEnum4 = c2492Ld0.A02;
                Long l4 = c2492Ld0.A08;
                String str15 = c2492Ld0.A0B;
                Boolean bool2 = c2492Ld0.A06;
                String str16 = c2492Ld0.A0I;
                String str17 = c2492Ld0.A0F;
                String str18 = c2492Ld0.A0H;
                String str19 = c2492Ld0.A0G;
                Long l5 = c2492Ld0.A0A;
                String str110 = c2492Ld0.A0C;
                Integer num2 = c2492Ld0.A07;
                boolean z5 = c2492Ld0.A0Q;
                List list7 = c2492Ld0.A0L;
                GIFMetadata gIFMetadata2 = c2492Ld0.A01;
                Long l6 = c2492Ld0.A09;
                NotePresentation notePresentation2 = c2492Ld0.A03;
                Capabilities capabilities2 = c2492Ld0.A05;
                boolean z6 = c2492Ld0.A0P;
                List list8 = c2492Ld0.A0N;
                List list9 = c2492Ld0.A0M;
                NotesAudienceControlType notesAudienceControlType4 = c2492Ld0.A04;
                String str111 = c2492Ld0.A0E;
                boolean z7 = c2492Ld0.A0O;
                String str112 = c2492Ld0.A0D;
                csz.A0q(noteTypeEnum4, 2);
                csz.A0q(capabilities2, 19);
                c2492Ld0 = new C2492Ld0(gIFMetadata2, noteTypeEnum4, notePresentation2, notesAudienceControlType4, capabilities2, bool2, num2, l4, l5, l6, str14, str15, str16, str17, str18, str19, str110, str111, str112, list7, list6, list8, list9, j2, z5, z6, z7);
            }
            notesRepository = (NotesRepository) this.this$0.A1E.getValue();
            str = this.$sessionId;
            notesAudienceControlType = this.$audienceControlType;
            msgrNoteEntryPoint = this.this$0.A05;
            if (msgrNoteEntryPoint == null) {
                csz.A0x("entrypoint");
                throw 0S4.createAndThrow();
            }
            this.L$0 = activity;
            this.L$1 = null;
            this.L$2 = null;
            this.I$0 = i;
            this.label = 3;
            objAQi = notesRepository.Fkq(msgrNoteEntryPoint, c2492Ld0, notesAudienceControlType, str, this);
            if (objAQi == r13) {
                return r13;
            }
            mip = (MIP) objAQi;
            if (mip instanceof M0R) {
                r8 = AbstractC1601L6u.A0e(this.this$0);
                str2 = this.$sessionId;
                msgrNoteEntryPoint2 = this.this$0.A05;
                if (msgrNoteEntryPoint2 == null) {
                    csz.A0x("entrypoint");
                    throw 0S4.createAndThrow();
                }
                obj3 = ((M0R) mip).A00;
                if (obj3 instanceof NoteWithUserInfo) {
                    lA0w = null;
                } else {
                    lA0w = null;
                }
                NoteTypeEnum noteTypeEnum5 = this.$noteType;
                csz.A0q(noteTypeEnum5, 3);
                4ax.A08(msgrNoteEntryPoint2, noteTypeEnum5, 4aA.A00(r8), false, (Long) null, lA0w, str2, 4, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                notesCreationFragment = this.this$0;
                notesMentionsController = notesCreationFragment.A0C;
                if (notesMentionsController == null) {
                    csz.A0x("mentionsController");
                    throw 0S4.createAndThrow();
                }
                context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                }
                List list10 = this.$mentions;
                str3 = this.$noteTextForMentionMessage;
                if (str3 == null) {
                    str3 = "";
                }
                NoteTypeEnum noteTypeEnum6 = this.$noteType;
                long jA02 = NotesCreationFragment.A01(notesCreationFragment);
                NotesAudienceControlType notesAudienceControlType5 = this.$audienceControlType;
                AbstractC1602L6v.A19(1, 3, list10, noteTypeEnum6, notesAudienceControlType5);
                1G9.A07(new NotesMentionsController$sendMentionMessagesToThread$1(context, noteTypeEnum6, notesMentionsController, notesAudienceControlType5, str3, list10, null, jA02), 1EX.A08());
                r4 = 1Ef.A01(1EX.A06(false));
                nib = L8I.A0R(this.this$0, null, 67);
            } else {
                if (!(mip instanceof M0S)) {
                    throw 18k.A1A();
                }
                4aA.A00(AbstractC1601L6u.A0e(this.this$0)).A0E();
                r4 = 1Ef.A01(1EX.A06(false));
                nib = new NIB(activity, mip, (5Bx) null, 63);
            }
            fumVarA0R = nib;
        }
        1G9.A07(fumVarA0R, r4);
        return Unit.INSTANCE;
        if (objAQi instanceof C5785MvV) {
            i = 1;
            obj2 = C5819Mw3.A00;
        } else {
            i = 0;
            NotesCreationFragment notesCreationFragment3 = this.this$0;
            String str113 = this.$carriedAudienceId;
            this.L$0 = activity;
            this.I$0 = 0;
            this.label = 2;
            objAQi = NotesCreationFragment.A06(notesCreationFragment3, str113, this);
            if (objAQi == r13) {
                return r13;
            }
            obj2 = (InterfaceC6664NQj) objAQi;
        }
        if (obj2 instanceof C5819Mw3) {
            r4 = 1Ef.A01(1EX.A06(false));
            fumVarA0R = L8I.A0R(activity, null, 66);
        } else {
            z = obj2 instanceof C5818Mw2;
            c2492Ld0 = this.$noteMutatorModel;
            if (z) {
                List list11 = ((C5818Mw2) obj2).A00;
                String str114 = c2492Ld0.A0J;
                long j3 = c2492Ld0.A00;
                NoteTypeEnum noteTypeEnum7 = c2492Ld0.A02;
                Long l7 = c2492Ld0.A08;
                String str115 = c2492Ld0.A0B;
                Boolean bool3 = c2492Ld0.A06;
                String str116 = c2492Ld0.A0I;
                String str117 = c2492Ld0.A0F;
                String str118 = c2492Ld0.A0H;
                String str119 = c2492Ld0.A0G;
                Long l8 = c2492Ld0.A0A;
                String str1110 = c2492Ld0.A0C;
                Integer num3 = c2492Ld0.A07;
                boolean z8 = c2492Ld0.A0Q;
                List list12 = c2492Ld0.A0L;
                GIFMetadata gIFMetadata3 = c2492Ld0.A01;
                Long l9 = c2492Ld0.A09;
                NotePresentation notePresentation3 = c2492Ld0.A03;
                Capabilities capabilities3 = c2492Ld0.A05;
                boolean z9 = c2492Ld0.A0P;
                List list13 = c2492Ld0.A0N;
                List list14 = c2492Ld0.A0M;
                NotesAudienceControlType notesAudienceControlType6 = c2492Ld0.A04;
                String str1111 = c2492Ld0.A0E;
                boolean z10 = c2492Ld0.A0O;
                String str1112 = c2492Ld0.A0D;
                csz.A0q(noteTypeEnum7, 2);
                csz.A0q(capabilities3, 19);
                c2492Ld0 = new C2492Ld0(gIFMetadata3, noteTypeEnum7, notePresentation3, notesAudienceControlType6, capabilities3, bool3, num3, l7, l8, l9, str114, str115, str116, str117, str118, str119, str1110, str1111, str1112, list12, list11, list13, list14, j3, z8, z9, z10);
            }
            notesRepository = (NotesRepository) this.this$0.A1E.getValue();
            str = this.$sessionId;
            notesAudienceControlType = this.$audienceControlType;
            msgrNoteEntryPoint = this.this$0.A05;
            if (msgrNoteEntryPoint == null) {
                csz.A0x("entrypoint");
                throw 0S4.createAndThrow();
            }
            this.L$0 = activity;
            this.L$1 = null;
            this.L$2 = null;
            this.I$0 = i;
            this.label = 3;
            objAQi = notesRepository.Fkq(msgrNoteEntryPoint, c2492Ld0, notesAudienceControlType, str, this);
            if (objAQi == r13) {
                return r13;
            }
            mip = (MIP) objAQi;
            if (mip instanceof M0R) {
                r8 = AbstractC1601L6u.A0e(this.this$0);
                str2 = this.$sessionId;
                msgrNoteEntryPoint2 = this.this$0.A05;
                if (msgrNoteEntryPoint2 == null) {
                    csz.A0x("entrypoint");
                    throw 0S4.createAndThrow();
                }
                obj3 = ((M0R) mip).A00;
                if (obj3 instanceof NoteWithUserInfo) {
                    lA0w = null;
                } else {
                    lA0w = null;
                }
                NoteTypeEnum noteTypeEnum8 = this.$noteType;
                csz.A0q(noteTypeEnum8, 3);
                4ax.A08(msgrNoteEntryPoint2, noteTypeEnum8, 4aA.A00(r8), false, (Long) null, lA0w, str2, 4, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                notesCreationFragment = this.this$0;
                notesMentionsController = notesCreationFragment.A0C;
                if (notesMentionsController == null) {
                    csz.A0x("mentionsController");
                    throw 0S4.createAndThrow();
                }
                context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                }
                List list15 = this.$mentions;
                str3 = this.$noteTextForMentionMessage;
                if (str3 == null) {
                    str3 = "";
                }
                NoteTypeEnum noteTypeEnum9 = this.$noteType;
                long jA03 = NotesCreationFragment.A01(notesCreationFragment);
                NotesAudienceControlType notesAudienceControlType7 = this.$audienceControlType;
                AbstractC1602L6v.A19(1, 3, list15, noteTypeEnum9, notesAudienceControlType7);
                1G9.A07(new NotesMentionsController$sendMentionMessagesToThread$1(context, noteTypeEnum9, notesMentionsController, notesAudienceControlType7, str3, list15, null, jA03), 1EX.A08());
                r4 = 1Ef.A01(1EX.A06(false));
                nib = L8I.A0R(this.this$0, null, 67);
            } else {
                if (!(mip instanceof M0S)) {
                    throw 18k.A1A();
                }
                4aA.A00(AbstractC1601L6u.A0e(this.this$0)).A0E();
                r4 = 1Ef.A01(1EX.A06(false));
                nib = new NIB(activity, mip, (5Bx) null, 63);
            }
            fumVarA0R = nib;
        }
        1G9.A07(fumVarA0R, r4);
        return Unit.INSTANCE;
    }
}
