package X;

import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.data.model.StatusCreationModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSC {
    public static final C2492Ld0 A00(StatusCreationModel statusCreationModel) {
        csz.A0q(statusCreationModel, 0);
        NoteTypeEnum noteTypeEnum = NoteTypeEnum.A07;
        190.A03(247537);
        Capabilities capabilities = Capabilities.A02;
        long j = statusCreationModel.A00;
        Integer num = statusCreationModel.A03;
        QJa qJa = QJa.A00;
        List list = statusCreationModel.A0B;
        List list2 = statusCreationModel.A0E;
        List list3 = statusCreationModel.A0C;
        NotesAudienceControlType notesAudienceControlType = statusCreationModel.A02;
        boolean z = statusCreationModel.A0F;
        String str = statusCreationModel.A08;
        String str2 = statusCreationModel.A05;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            str2 = null;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof StatusElementModel$StatusAudioElementModel) {
                }
            }
            str2 = null;
        }
        return new C2492Ld0(null, noteTypeEnum, null, notesAudienceControlType, capabilities, null, num, null, null, null, null, null, null, null, null, null, null, str, str2, qJa, list, list2, list3, j, false, false, z);
    }
}
