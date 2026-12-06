package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.notify.opener.NoteNotificationTapResolver;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.presence.note.ui.consumption.common.NotesFeedbackFetcher;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Keo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0422Keo extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final long A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422Keo(Object obj, Object obj2, 5Bx r4, int i, long j) {
        super(2, r4);
        this.$t = i;
        this.A02 = j;
        this.A01 = obj2;
        this.A03 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        long j;
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        long j2;
        int i2;
        switch (this.$t) {
            case 0:
                C0422Keo c0422Keo = new C0422Keo(this.A03, r9, 0, this.A02);
                c0422Keo.A01 = obj;
                return c0422Keo;
            case TonePalette.NEUTRAL /* 1 */:
                obj4 = this.A03;
                j2 = this.A02;
                i2 = 1;
                return new C0422Keo(obj4, r9, i2, j2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A03;
                j = this.A02;
                obj2 = this.A01;
                i = 2;
                break;
            case 3:
                j = this.A02;
                obj2 = this.A01;
                obj3 = this.A03;
                i = 3;
                break;
            default:
                obj4 = this.A03;
                j2 = this.A02;
                i2 = 4;
                return new C0422Keo(obj4, r9, i2, j2);
        }
        return new C0422Keo(obj3, obj2, r9, i, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    public final Object invokeSuspend(Object obj) {
        IsB isA;
        NotePromptResponse notePromptResponse;
        switch (this.$t) {
            case 0:
                Sen sen = (Sen) this.A01;
                1HI r4 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                this.A01 = sen;
                this.A00 = 1;
                if (sen.emit((Object) null, this) == r4) {
                    return r4;
                }
                Object obj2 = this.A03;
                Scg scgA00 = 1wc.A00(0Rv.A00, 2Cx.A00(new Kf7(obj2, null, 22)), -1);
                VXn vXn = new VXn(0, this.A02, obj2, sen);
                this.A01 = null;
                this.A00 = 2;
                if (scgA00.collect(vXn, this) == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r5 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(obj);
                    NotesRepository notesRepository = (NotesRepository) 4HW.A0u(((b8B) this.A03).A01, 1, 98896);
                    long j = this.A02;
                    this.A01 = null;
                    this.A00 = 1;
                    obj = notesRepository.ApC(this, j);
                    if (obj == r5) {
                        return r5;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                Note note = (Note) obj;
                b8B b8b = (b8B) this.A03;
                if (b8b.A05.get()) {
                    b8b.A03.EsX(note);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r6 = 1HI.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                    }
                    notePromptResponse = (NotePromptResponse) obj;
                    if (notePromptResponse != null) {
                        return C0205KVe.A00;
                    }
                    isA = new IsB();
                    isA.A00 = notePromptResponse;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return isA;
                }
                04M.A01(obj);
                fum fumVar = ((NoteNotificationTapResolver) this.A03).A00;
                Long lA0w = 7Br.A0w(this.A02);
                this.A00 = 1;
                obj = fumVar.invoke(lA0w, this);
                if (obj == r6) {
                    return r6;
                }
                Note note2 = (Note) obj;
                if (note2 != null) {
                    isA = new IsA();
                    ((IsA) isA).A00 = note2;
                } else {
                    ((1G5) this.A01).element = JDw.A03;
                    fum fumVar2 = ((NoteNotificationTapResolver) this.A03).A01;
                    String strValueOf = String.valueOf(this.A02);
                    this.A00 = 2;
                    obj = fumVar2.invoke(strValueOf, this);
                    if (obj == r6) {
                        return r6;
                    }
                    notePromptResponse = (NotePromptResponse) obj;
                    if (notePromptResponse != null) {
                        return C0205KVe.A00;
                    }
                    isA = new IsB();
                    isA.A00 = notePromptResponse;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return isA;
            case 3:
                1HI r7 = 1HI.A02;
                int i4 = this.A00;
                try {
                    if (i4 == 0) {
                        04M.A01(obj);
                        NotesFeedbackFetcher notesFeedbackFetcher = (NotesFeedbackFetcher) ANS.A0j(this.A03);
                        long j2 = this.A02;
                        this.A00 = 1;
                        obj = notesFeedbackFetcher.A01(this, j2);
                        if (obj == r7) {
                            return r7;
                        }
                    } else {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                    }
                    Fv3.A1Y(this.A01, (List) obj);
                    break;
                } catch (Exception unused) {
                    ((2Vu) this.A01).A02(QJa.A00);
                }
                return Unit.INSTANCE;
            default:
                1HI r2 = 1HI.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    StatusViewerViewModel statusViewerViewModel = (StatusViewerViewModel) this.A03;
                    ((C5326MmW) 19I.A0F(statusViewerViewModel.A0E)).A0C(AbstractC1599L6s.A00(438));
                    1G5 r8 = 7Br.A1D();
                    HqV hqV = new HqV(r8, 56);
                    C6439NGh c6439NGh = new C6439NGh(r8, statusViewerViewModel, null, 2, this.A02);
                    this.A01 = null;
                    this.A00 = 1;
                    if (StatusViewerViewModel.A00(statusViewerViewModel, this, hqV, c6439NGh) == r2) {
                        return r2;
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422Keo(Object obj, 5Bx r3, int i, long j) {
        super(2, r3);
        this.$t = i;
        this.A03 = obj;
        this.A02 = j;
    }
}
