package com.facebook.presence.note.ui.creation;

import X.0S4;
import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.AbstractC1600L6t;
import X.C2422Lbj;
import X.C2524Lds;
import android.content.Context;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesCreationFragment$getNoteSettingsAndUpdateComponent$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ NotesCreationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesCreationFragment$getNoteSettingsAndUpdateComponent$$inlined$CoroutineExceptionHandler$1(7Ce r1, NotesCreationFragment notesCreationFragment) {
        super(r1);
        this.this$0 = notesCreationFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void handleException(4sK r5, Throwable th) throws 0S4 {
        0sS.A0H("NotesCreationFragment", "Failed getting note settings", th);
        NotesCreationFragment notesCreationFragment = this.this$0;
        NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
        if (notesSettingsCreationController == null) {
            AbstractC1600L6t.A17();
        } else {
            Context context = notesCreationFragment.A00;
            if (context == null) {
                AbstractC1600L6t.A1A();
            } else {
                C2422Lbj c2422LbjA04 = notesSettingsCreationController.A04(context, false);
                NotesCreationFragment notesCreationFragment2 = this.this$0;
                C2524Lds c2524Lds = notesCreationFragment2.A0D;
                if (c2524Lds != null) {
                    NotesCreationFragment.A0J(NotesCreationFragment.A04(c2524Lds, c2422LbjA04, null, notesCreationFragment2), notesCreationFragment2);
                    return;
                }
                AbstractC1600L6t.A1E();
            }
        }
        throw 0S4.createAndThrow();
    }
}
