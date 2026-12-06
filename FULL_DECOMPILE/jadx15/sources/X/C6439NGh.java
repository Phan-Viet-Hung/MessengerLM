package X;

import android.app.Application;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.notify.opener.NoteNotificationOpener;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.presence.status.data.common.repository.StatusRepositoryImpl;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NGh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6439NGh extends Vuz implements Function1 {
    public final int $t;
    public int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6439NGh(Object obj, Object obj2, 5Bx r4, int i, long j) {
        super(1, r4);
        this.$t = i;
        this.A03 = obj2;
        this.A02 = obj;
        this.A01 = j;
    }

    public final 5Bx create(5Bx r8) {
        Object obj;
        long j;
        int i;
        int i2 = this.$t;
        Object obj2 = this.A03;
        switch (i2) {
            case 0:
                obj = this.A02;
                j = this.A01;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj = this.A02;
                j = this.A01;
                i = 1;
                break;
            default:
                j = this.A01;
                obj = this.A02;
                i = 2;
                break;
        }
        return new C6439NGh(obj, obj2, r8, i, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:24:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        NotesRepository notesRepository;
        long j;
        Object objApB;
        int i = this.$t;
        1HI r4 = 1HI.A02;
        int i2 = this.A00;
        switch (i) {
            case 0:
                if (i2 == 0) {
                    04M.A01(obj);
                    notesRepository = (NotesRepository) this.A03;
                    j = this.A01;
                    this.A00 = 1;
                    objApB = notesRepository.ApB(this, j);
                    if (objApB == r4) {
                        return r4;
                    }
                    return objApB;
                }
                04M.A01(obj);
                return obj;
            case TonePalette.NEUTRAL /* 1 */:
                if (i2 == 0) {
                    04M.A01(obj);
                    notesRepository = (NotesRepository) 19I.A0F(((NoteNotificationOpener) this.A03).A0D);
                    j = this.A01;
                    this.A00 = 1;
                    objApB = notesRepository.ApB(this, j);
                    if (objApB == r4) {
                        return r4;
                    }
                    return objApB;
                }
                04M.A01(obj);
                return obj;
            default:
                if (i2 != 0) {
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    StatusViewerViewModel statusViewerViewModel = (StatusViewerViewModel) this.A03;
                    StatusRepositoryImpl statusRepositoryImpl = statusViewerViewModel.A04;
                    if (statusRepositoryImpl == null) {
                        csz.A0x("statusRepository");
                        throw 0S4.createAndThrow();
                    }
                    long j2 = this.A01;
                    C5034Mfl c5034Mfl = (C5034Mfl) 19I.A0F(statusRepositoryImpl.A03);
                    FbUserSession fbUserSession = statusRepositoryImpl.A00;
                    Application applicationA00 = 0ZN.A00();
                    String strA0f = 18l.A0f();
                    csz.A0n(fbUserSession);
                    QOh qOh = new QOh(NIB.A02(statusRepositoryImpl, null, 80), C5034Mfl.A00(applicationA00, fbUserSession, c5034Mfl, strA0f, j2, true), 3);
                    C6358NCh c6358NCh = new C6358NCh(this.A02, statusViewerViewModel, 8);
                    this.A00 = 1;
                    if (qOh.collect(c6358NCh, this) == r4) {
                        return r4;
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
