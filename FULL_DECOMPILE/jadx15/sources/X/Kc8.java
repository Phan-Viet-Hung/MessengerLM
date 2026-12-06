package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.loader.NotesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.repository.NotesRepository;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc8 implements Runnable {
    public static final String __redex_internal_original_name = "NotesLoader$fetchNotesOnDemand$runnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 2O9 A01;
    public final /* synthetic */ NotesRepository A02;

    public Kc8(FbUserSession fbUserSession, 2O9 r2, NotesRepository notesRepository) {
        this.A01 = r2;
        this.A00 = fbUserSession;
        this.A02 = notesRepository;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1 notesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1 = new NotesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this.A00);
        2O9 r4 = this.A01;
        2O9.A02(r4, new HqR(this.A02, r4, (5Bx) null, 77), notesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1);
    }
}
