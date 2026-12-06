package X;

import android.os.Bundle;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAE implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onNotePromptItemClicked$1";
    public final /* synthetic */ 2lT A00;
    public final /* synthetic */ 3Oy A01;

    public NAE(2lT r1, 3Oy r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2lT r6 = this.A00;
        8eU r24 = 2lT.A00(MsgrNoteEntryPoint.A01);
        1zm r27 = 1zm.A0V;
        3Oy r4 = this.A01;
        FbUserSession fbUserSession = r6.A03;
        String str = ((62T) r4).A00.A03;
        csz.A0a(str);
        NoteViewerDataModel noteViewerDataModel = new NoteViewerDataModel(null, r24, null, AjP.A00(r4, 5zX.A2B, 3n2.A02((NoteTypeEnum) null, (Capabilities) null, false, (Double) null, Integer.valueOf(r4.C7E().A02), Integer.valueOf(r4.C7E().A00), (Integer) null, (Long) null, (Long) null, (Long) null, (Long) null, (String) null, str, (String) null, (String) null, (String) null, (Set) null)), r27, r4.C7E().A02, false);
        5KX r7 = r6.A04;
        NotePrompt notePrompt = r4.A01;
        csz.A0q(notePrompt, 0);
        LFU lfu = new LFU();
        Bundle bundleA06 = 001.A06();
        0Da.A02(bundleA06, notePrompt, "note_prompt_metadata");
        0Da.A02(bundleA06, noteViewerDataModel, "note_viewer_data_model");
        lfu.setArguments(bundleA06);
        Integer num = 0Rv.A0j;
        r7.FtW(lfu, num, "PromptConsumptionFragment");
        if (notePrompt.A00 == 0) {
            r7.FtW(C1786LFd.A01(notePrompt, noteViewerDataModel, Fv5.A1b(fbUserSession, notePrompt.A06.A18)), num, "PromptResponseCreationFragment");
        }
    }
}
