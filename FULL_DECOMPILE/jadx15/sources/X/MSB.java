package X;

import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSB {
    public static final List A00(List list) {
        StatusElementModel.StatusEmojiElementModel statusEmojiElementModel;
        String str;
        csz.A0n(list);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StatusElementModel.StatusEmojiElementModel statusEmojiElementModelA0X = AbstractC1600L6t.A0X(it);
            if ((statusEmojiElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) && (statusEmojiElementModel = statusEmojiElementModelA0X) != null && (str = statusEmojiElementModel.A01) != null) {
                arrayListA0z.add(str);
            }
        }
        return arrayListA0z;
    }
}
