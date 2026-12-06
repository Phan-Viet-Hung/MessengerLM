package X;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.lifecycle.ViewModelKt;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.ui.consumption.prompts.NotePromptResponseSelfConsumptionController$deletePromptResponse$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.consumption.self.SelfStatusViewerBottomSheet;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.Mna, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5390Mna implements DialogInterface.OnClickListener {
    public final int $t;
    public final Object A00;

    public DialogInterfaceOnClickListenerC5390Mna(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static void A00(Vv3 vv3, Object obj, int i, int i2) {
        vv3.A0G(new DialogInterfaceOnClickListenerC5390Mna(obj, i), i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:134:0x0341 A[PHI: r8
      0x0341: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:132:0x033e, B:125:0x0324] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws 0S4 {
        Object value;
        C5344Mmo c5344Mmo;
        String str;
        String str2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Function1 function1;
        Object m6g;
        4aA r3;
        int i2;
        int i3;
        switch (this.$t) {
            case 3:
                C6608NOf.A02((2Vu) this.A00, 101);
                return;
            case 4:
                C1789LFg c1789LFg = (C1789LFg) this.A00;
                int i4 = C1789LFg.A0K;
                NotesAudienceControlType notesAudienceControlType = c1789LFg.A09;
                if (notesAudienceControlType == null) {
                    csz.A0x("selectedOptionTag");
                    throw 0S4.createAndThrow();
                }
                NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.CUSTOM;
                r3 = c1789LFg.A06;
                if (notesAudienceControlType == notesAudienceControlType2) {
                    if (r3 == null) {
                        csz.A0x("notesCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    i2 = 11;
                } else {
                    if (r3 == null) {
                        csz.A0x("notesCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    i2 = 17;
                }
                r3.A07(i2);
                dialogInterface.dismiss();
                return;
            case 5:
                C1789LFg c1789LFg2 = (C1789LFg) this.A00;
                int i5 = C1789LFg.A0K;
                NotesAudienceControlType notesAudienceControlType3 = c1789LFg2.A09;
                if (notesAudienceControlType3 == null) {
                    csz.A0x("selectedOptionTag");
                    throw 0S4.createAndThrow();
                }
                NotesAudienceControlType notesAudienceControlType4 = NotesAudienceControlType.CUSTOM;
                4aA r1 = c1789LFg2.A06;
                if (notesAudienceControlType3 == notesAudienceControlType4) {
                    if (r1 == null) {
                        csz.A0x("notesCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    i3 = 12;
                } else {
                    if (r1 == null) {
                        csz.A0x("notesCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    i3 = 18;
                }
                r1.A07(i3);
                C1789LFg.A02(c1789LFg2);
                return;
            case 6:
                r3 = ((C1790LFh) this.A00).A07;
                if (r3 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i2 = 9;
                r3.A07(i2);
                dialogInterface.dismiss();
                return;
            case 7:
                C1790LFh c1790LFh = (C1790LFh) this.A00;
                4aA r2 = c1790LFh.A07;
                if (r2 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r2.A07(10);
                4aA r4 = c1790LFh.A07;
                if (r4 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                if (c1790LFh.A06 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                r4.A08((MHY) null, 2lG.A0U, c1790LFh.A04, (JH0) null, c1790LFh.A05, c1790LFh.A0D);
                C1790LFh.A01(c1790LFh);
                return;
            case 8:
                C4703MaF c4703MaF = (C4703MaF) this.A00;
                ((Dialog) c4703MaF.A0E.getValue()).show();
                1G9.A04(new NotePromptResponseSelfConsumptionController$deletePromptResponse$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, c4703MaF), L8I.A0R(c4703MaF, null, 65), c4703MaF.A02).DtN(L8W.A03(c4703MaF, 141));
                return;
            case 9:
                SelfStatusViewerBottomSheet.A03((SelfStatusViewerBottomSheet) this.A00);
                return;
            case 10:
                4ax.A0B(4aA.A00(AbstractC1601L6u.A0e((NotesCreationFragment) this.A00)), 2);
                dialogInterface.dismiss();
                return;
            case 11:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                0V3 r5 = notesCreationFragment.A1A;
                4aA r6 = (4aA) r5.getValue();
                8iT r7 = (8iT) 18k.A0n(r6.A00);
                1Dn r8 = 8iT.A02;
                NotesAudienceControlType notesAudienceControlTypeA03 = r7.A03(false, true);
                4aA.A00(r6);
                4ax.A08((MsgrNoteEntryPoint) null, (NoteTypeEnum) null, 4aA.A00(r6), false, (Long) null, (Long) null, (String) null, 3, 0, 4ax.A00(notesAudienceControlTypeA03), Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                AbstractC1602L6v.A0n(((C4621MWv) notesCreationFragment.A1B.getValue()).A00).markerEnd(91363306, (short) 4);
                4aA r10 = (4aA) r5.getValue();
                2bM r9 = 2bM.A0t;
                8eU r11 = notesCreationFragment.A04;
                2lG r12 = 2lG.A0U;
                FbUserSessionImpl fbUserSessionImpl = notesCreationFragment.A06;
                if (fbUserSessionImpl == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                Long lA0Z = 18l.A0Z(fbUserSessionImpl.A00);
                MusicData musicData = notesCreationFragment.A0G;
                4aA.A05(r12, notesCreationFragment.A03, r11, r9, r10, lA0Z, (Long) null, musicData != null ? Long.valueOf(musicData.A01) : null, (Long) null);
                NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                return;
            case 12:
                C1791LFi c1791LFi = (C1791LFi) this.A00;
                CallerContext callerContext = C1791LFi.A0x;
                AbstractC1601L6u.A0f(c1791LFi).A0B("discard_confirmed", C1791LFi.A06(c1791LFi).A0U(), AbstractC1602L6v.A0i(c1791LFi).A08.size());
                ((MZW) 19I.A0F(c1791LFi.A0i)).A00(C1791LFi.A06(c1791LFi).A0U());
                C1791LFi.A0b(c1791LFi, "discard_confirmed");
                C1791LFi.A0O(c1791LFi);
                return;
            case 13:
            default:
                4HW.A1R(this.A00);
                return;
            case 14:
                C5283MlA.A01((C5283MlA) this.A00, "login_error_dialog_shown");
                return;
            case 15:
            case 16:
                function1 = ((C5079Mgc) this.A00).A02;
                m6g = M6M.A00;
                function1.invoke(m6g);
                return;
            case 17:
                function1 = ((C5079Mgc) this.A00).A02;
                m6g = M6P.A00;
                function1.invoke(m6g);
                return;
            case 18:
                C5079Mgc c5079Mgc = (C5079Mgc) this.A00;
                c5079Mgc.A02.invoke(M6R.A00);
                Mm8.A01(EnumC4244MHt.A0J, EnumC4221MGw.CANCEL, null, null, c5079Mgc.A01, null);
                return;
            case 19:
                function1 = (Function1) this.A00;
                m6g = new M6G(true, QJa.A00);
                function1.invoke(m6g);
                return;
            case 20:
                C5318MmN c5318MmN = AbstractC1601L6u.A0s((M8M) this.A00).A04;
                if (c5318MmN != null) {
                    C5318MmN.A01(c5318MmN);
                    C5318MmN.A04(c5318MmN, "discard_dialog_keep_editing");
                }
                dialogInterface.dismiss();
                return;
            case 21:
                M8M m8m = (M8M) this.A00;
                0V3 r13 = m8m.A04;
                C5318MmN c5318MmN2 = ((C1743LCt) r13.getValue()).A04;
                if (c5318MmN2 != null) {
                    C5318MmN.A01(c5318MmN2);
                    C5318MmN.A04(c5318MmN2, "discard_dialog_discard");
                }
                if (M8M.A07(m8m)) {
                    C3969M6n.A01(m8m).A0Q();
                    return;
                }
                C1743LCt c1743LCt = (C1743LCt) r13.getValue();
                C5330Mma c5330Mma = c1743LCt.A0C;
                5Jf r0 = c5330Mma.A0E;
                if (r0 != null) {
                    r0.AUe((CancellationException) null);
                }
                c5330Mma.A0E = null;
                C5084Mgi c5084Mgi = c1743LCt.A0A;
                5Jf r14 = c5084Mgi.A0H;
                if (r14 != null) {
                    r14.AUe((CancellationException) null);
                }
                c5084Mgi.A0H = null;
                MZ0 mz0 = c1743LCt.A09;
                5Jf r15 = mz0.A0B;
                if (r15 != null) {
                    r15.AUe((CancellationException) null);
                }
                mz0.A0B = null;
                c5084Mgi.A0B = null;
                c5084Mgi.A01 = null;
                c5084Mgi.A0C.clear();
                mz0.A07 = null;
                MOI moi = c1743LCt.A0D;
                List list = moi.A02;
                int size = list.size();
                int i6 = moi.A00;
                if (i6 >= 0 && i6 < size && moi.A01 > i6) {
                    list.subList(i6 + 1, list.size()).clear();
                    moi.A01 = moi.A00;
                }
                C5145Mhk c5145Mhk = (C5145Mhk) QJb.A13(list, moi.A01);
                Yoq yoq = c1743LCt.A0L;
                do {
                    value = yoq.getValue();
                    c5344Mmo = (C5344Mmo) value;
                    if (c5145Mhk == null || (imagineGeneratedMedia = c5145Mhk.A00) == null) {
                        str = c1743LCt.A0G;
                        if (c5145Mhk == null) {
                            str2 = null;
                        }
                    } else {
                        str = imagineGeneratedMedia.A0G;
                    }
                    ImagineGeneratedMedia imagineGeneratedMedia2 = c5145Mhk.A00;
                    if (imagineGeneratedMedia2 != null) {
                        str2 = imagineGeneratedMedia2.A08;
                    } else {
                        str2 = null;
                    }
                } while (!yoq.AYl(value, C5344Mmo.A00(null, C3928M4t.A00, null, null, null, null, c5344Mmo, null, null, str, str2, null, null, null, null, null, null, null, null, 0, 0, -413142020, 15, false, false, false, true, false, false, false, false, false, false, false, false)));
                c1743LCt.A05();
                return;
            case 22:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A00;
                NTH nth = imagineVideoViewModel.A0D;
                Integer num = 0Rv.A02;
                ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                String str3 = imagineVideoParams.A09;
                nth.EBT(num, 0Rv.A0Y, str3, null, str3, null, null, "ImagineVideoViewModel", MTU.A00(imagineVideoParams), imagineVideoParams.A0C, ImagineVideoViewModel.A02(imagineVideoViewModel, null), false, true);
                return;
            case 23:
                LDC ldc = ((M46) this.A00).A03;
                if (ldc == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                String str4 = ldc.A03;
                if (str4 != null) {
                    String strA01 = C5290Mle.A01(ldc);
                    C5227Mk6.A01(ldc.A00, null, str4, strA01, "DELETE", 128, 0);
                    1G9.A07(new NHe(new C4856Mcn(), ldc, strA01, str4, null, 9), ViewModelKt.getViewModelScope(ldc));
                    return;
                }
                return;
        }
    }
}
