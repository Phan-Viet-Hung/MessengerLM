package X;

import androidx.fragment.app.Fragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.NAf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6304NAf implements Runnable {
    public static final String __redex_internal_original_name = "SelfStatusViewerDelegate$changeListener$1$1";
    public final /* synthetic */ C5843MwR A00;
    public final /* synthetic */ List A01;

    public RunnableC6304NAf(C5843MwR c5843MwR, List list) {
        this.A01 = list;
        this.A00 = c5843MwR;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        Object next;
        Note note;
        long j;
        User user;
        List list = this.A01;
        if (list != null) {
            C5843MwR c5843MwR = this.A00;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                j = ((NoteWithUserInfo) next).A00.A06;
                user = c5843MwR.A0I;
                if (user == null) {
                    csz.A0x("user");
                }
                throw 0S4.createAndThrow();
            } while (j != 7Bs.A07(user));
            NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) next;
            if (noteWithUserInfo == null || (note = noteWithUserInfo.A00) == null || note.A0X) {
                return;
            }
            c5843MwR.A07 = Note.A01(note, (String) null, (List) null, -33, 127, note.A04 - 5000, false);
            GraphQLNotesRepository graphQLNotesRepository = c5843MwR.A08;
            if (graphQLNotesRepository != null) {
                graphQLNotesRepository.G23(c5843MwR.A0B);
            }
            c5843MwR.A08 = null;
            StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = c5843MwR.A0F;
            if (statusViewerBottomSheetFragment == null || ((Fragment) statusViewerBottomSheetFragment).mViewLifecycleOwnerLiveData.getValue() == null) {
                return;
            }
            Note note2 = c5843MwR.A07;
            if (note2 == null) {
                AbstractC1600L6t.A19();
                throw 0S4.createAndThrow();
            }
            C5843MwR.A07(c5843MwR, statusViewerBottomSheetFragment, note2.A05);
            C5843MwR.A05(c5843MwR);
        }
    }
}
