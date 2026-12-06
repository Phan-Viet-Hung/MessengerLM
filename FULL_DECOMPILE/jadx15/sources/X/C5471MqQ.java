package X;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import java.io.File;
import java.util.Collections;

/* JADX INFO: renamed from: X.MqQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5471MqQ implements 0JA {
    public final int $t;
    public final Object A00;

    public C5471MqQ(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void EMS(Object obj) {
        ImagineVideoResponse.Success success;
        ImagineVideoResponse.Success success2;
        switch (this.$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                M8L m8l = (M8L) this.A00;
                csz.A0p(bool);
                boolean zBooleanValue = bool.booleanValue();
                String str = m8l.A01;
                m8l.A01 = null;
                if (str != null) {
                    if (!zBooleanValue) {
                        new File(str).delete();
                    } else {
                        Uri uriFromFile = Uri.fromFile(new File(str));
                        csz.A0a(uriFromFile);
                        C4807Mbz c4807Mbz = new C4807Mbz(uriFromFile, 0Rv.A00, null, null, 18k.A0w(uriFromFile), null);
                        if (!m8l.isResumed()) {
                            m8l.A00 = c4807Mbz;
                        } else if (18m.A05(m8l.A06) != 1) {
                            m8l.A05.add(c4807Mbz);
                            M8L.A03(m8l);
                        } else {
                            M8L.A04(m8l, Collections.singletonList(c4807Mbz));
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Intent intent = ((ActivityResult) obj).A01;
                if (intent != null) {
                    Object objA01 = XZ3.A01(intent, ImagineVideoResponse.class, "ImagineVideoResponse");
                    if ((objA01 instanceof ImagineVideoResponse.Success) && (success = (ImagineVideoResponse.Success) objA01) != null) {
                        C4008M8f c4008M8f = (C4008M8f) this.A00;
                        C4008M8f.A03(c4008M8f, success, null, null, c4008M8f.A06);
                        break;
                    }
                }
                break;
            default:
                Intent intent2 = ((ActivityResult) obj).A01;
                if (intent2 != null) {
                    Object objA02 = XZ3.A01(intent2, ImagineVideoResponse.class, "ImagineVideoResponse");
                    if ((objA02 instanceof ImagineVideoResponse.Success) && (success2 = (ImagineVideoResponse.Success) objA02) != null) {
                        C4009M8g c4009M8g = (C4009M8g) this.A00;
                        C4009M8g.A03(c4009M8g, success2, null, null, c4009M8g.A05);
                        break;
                    }
                }
                break;
        }
    }
}
