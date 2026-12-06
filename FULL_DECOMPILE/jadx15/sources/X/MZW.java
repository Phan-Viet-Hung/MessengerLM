package X;

import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZW {
    public final 0MK A00 = AbstractC1601L6u.A0O();

    public final void A00(List list) {
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1603L6w.A1V(arrayListA02, it);
        }
        int i = 0;
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "element_types", 39B.A01(",", QJb.A1N(QJb.A1K(arrayListA02))));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "element_count", list.size());
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (Object obj : list) {
            if (obj instanceof StatusElementModel.StatusActivityElementModel) {
                i3++;
            } else if (obj instanceof StatusElementModel.StatusMusicElementModel) {
                i5++;
            } else if (obj instanceof StatusElementModel.StatusLocationElementModel) {
                i++;
            } else if (obj instanceof StatusElementModel.StatusPhotoElementModel) {
                i4++;
            } else if (obj instanceof StatusElementModel.StatusEmojiElementModel) {
                i2++;
            } else if (obj instanceof StatusElementModel.StatusGifElementModel) {
                i6++;
            } else {
                if (!(obj instanceof StatusElementModel$StatusAudioElementModel)) {
                    throw 18k.A1A();
                }
                i7++;
            }
        }
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_emoji", 002.A0p(i2));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_photo", 002.A0p(i4));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_music", 002.A0p(i5));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_text", 002.A0p(i3));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_location", 002.A0p(i));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_gif", 002.A0p(i6));
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "has_audio", i7 > 0);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_audio_count", i7);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_activity_count", i3);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_music_count", i5);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_location_count", i);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_photo_count", i4);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_emoji_count", i2);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_gif_count", i6);
        AbstractC1602L6v.A0n(this.A00).markerAnnotate(971374593, "status_total_element_count", list.size());
    }
}
