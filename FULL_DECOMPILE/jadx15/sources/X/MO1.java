package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO1 {
    public Uri A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO1) {
                MO1 mo1 = (MO1) obj;
                if (!csz.areEqual(this.A00, mo1.A00) || this.A01 != mo1.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA07 = 18k.A07(this.A00);
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "UPLOADED";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "FAILED";
                break;
            default:
                str = "UPLOADING";
                break;
        }
        return 4HW.A09(str, iIntValue, iA07);
    }

    public String toString() {
        String str;
        Uri uri = this.A00;
        Integer num = this.A01;
        StringBuilder sbA0t = 001.A0t(uri, "VoiceCardAttachmentUpload(uri=");
        sbA0t.append(", status=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "UPLOADED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "FAILED";
                    break;
                default:
                    str = "UPLOADING";
                    break;
            }
        } else {
            str = "null";
        }
        return AbstractC1602L6v.A16(str, sbA0t);
    }
}
