package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;

/* JADX INFO: renamed from: X.Mhk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5145Mhk {
    public final ImagineGeneratedMedia A00;
    public final ImagineGeneratedMedia A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final List A05;
    public final boolean A06;

    public C5145Mhk(ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, Integer num, String str, String str2, List list, boolean z) {
        this.A00 = imagineGeneratedMedia;
        this.A01 = imagineGeneratedMedia2;
        this.A02 = num;
        this.A06 = z;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5145Mhk) {
                C5145Mhk c5145Mhk = (C5145Mhk) obj;
                if (!csz.areEqual(this.A00, c5145Mhk.A00) || !csz.areEqual(this.A01, c5145Mhk.A01) || this.A02 != c5145Mhk.A02 || this.A06 != c5145Mhk.A06 || !csz.areEqual(this.A03, c5145Mhk.A03) || !csz.areEqual(this.A04, c5145Mhk.A04) || !csz.areEqual(this.A05, c5145Mhk.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        int iA04 = ((002.A04(this.A00) * 31) + 002.A04(this.A01)) * 31;
        Integer num = this.A02;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "ADD_ME";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "RESTYLE";
                    break;
                default:
                    str = "FACE_SWAP";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue);
        }
        return ((((2n6.A03(this.A06, (iA04 + iA08) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31) + 18l.A04(this.A05);
    }

    public String toString() {
        String str;
        ImagineGeneratedMedia imagineGeneratedMedia = this.A00;
        ImagineGeneratedMedia imagineGeneratedMedia2 = this.A01;
        Integer num = this.A02;
        boolean z = this.A06;
        String str2 = this.A03;
        String str3 = this.A04;
        List list = this.A05;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "UnifiedEditHistoryEntry(media=");
        sbA0t.append(", parentMedia=");
        sbA0t.append(imagineGeneratedMedia2);
        sbA0t.append(", editType=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "ADD_ME";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "RESTYLE";
                    break;
                default:
                    str = "FACE_SWAP";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0t.append(str);
        AbstractC1604L6x.A1F(", isEdited=", str2, sbA0t, z);
        sbA0t.append(", effectType=");
        sbA0t.append(str3);
        return 18n.A0U(list, ", promptPieceEntIds=", sbA0t);
    }

    public C5145Mhk() {
        this(null, null, null, null, null, null, false);
    }
}
