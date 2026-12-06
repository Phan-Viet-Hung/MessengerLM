package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Laz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2376Laz extends DataClassSuper {
    public Integer A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2376Laz) {
                C2376Laz c2376Laz = (C2376Laz) obj;
                if (this.A00 != c2376Laz.A00 || !csz.areEqual(this.A01, c2376Laz.A01)) {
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
                str = "INSTAGRAM";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "THREADS";
                break;
            default:
                str = "FACEBOOK";
                break;
        }
        return 4HW.A08(this.A01, Dhk.A08(str, iIntValue));
    }
}
