package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KpV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0780KpV {
    void E8I(View view, 2lG r2, 8eU r3, MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession);

    void E8J(Fragment fragment, 2lG r2, 8eU r3, MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession, Note note, Function0 function0, Function0 function1);

    void E8K(View view, 8eU r2, MsgrNoteEntryPoint msgrNoteEntryPoint, FbUserSession fbUserSession, 5KX r5, Integer num, String str);
}
