package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: renamed from: X.MNw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4395MNw {
    public Integer A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4395MNw) {
                C4395MNw c4395MNw = (C4395MNw) obj;
                if (this.A00 != c4395MNw.A00 || !csz.areEqual(this.A01, c4395MNw.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "WEBSITES";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "HEALTH_DATA";
                break;
            default:
                str = "POSTS";
                break;
        }
        return 18k.A08(this.A01, Dhk.A08(str, iIntValue));
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        List list = this.A01;
        StringBuilder sbA0v = 001.A0v("Section(type=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "WEBSITES";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "HEALTH_DATA";
                    break;
                default:
                    str = "POSTS";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0v.append(str);
        return 18n.A0U(list, ", sources=", sbA0v);
    }
}
