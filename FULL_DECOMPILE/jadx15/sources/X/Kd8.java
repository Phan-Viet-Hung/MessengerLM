package X;

import android.util.Base64;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.threading.model.MetaAiThreadingChat;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd8 implements Comparator {
    public final int $t;
    public final Object A00;

    public Kd8(int i, Comparator comparator) {
        this.$t = i;
        this.A00 = comparator;
    }

    public static int A00(Kd8 kd8, Object obj, Object obj2) {
        return ((Comparator) kd8.A00).compare(obj, obj2);
    }

    public static final Long A01(String str) {
        csz.A0q(str, 0);
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            csz.A0a(bArrDecode);
            List listA14 = QJX.A14(new String(bArrDecode, 1Hf.A05), new char[]{':'}, 0);
            if ((listA14.size() == 4 || (listA14.size() == 5 && csz.areEqual(listA14.get(4), listA14.get(3)))) && csz.areEqual(listA14.get(0), "S")) {
                String strA0y = 18k.A0y(listA14, 1);
                csz.A0q(strA0y, 0);
                if (strA0y.startsWith("_I") && A02(18k.A0y(listA14, 1).substring(2)) != null && csz.areEqual(listA14.get(2), "VK")) {
                    return A02(18k.A0y(listA14, 3));
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    public static final Long A02(String str) {
        int length = str.length();
        if (length > 0) {
            int i = 0;
            do {
                char cCharAt = str.charAt(i);
                if ('0' <= cCharAt && cCharAt < ':') {
                    i++;
                }
            } while (i < length);
            Long lA1S = Skh.A1S(str);
            if (lA1S != null && lA1S.longValue() > 0) {
                return lA1S;
            }
        }
        return null;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                int iA00 = A00(this, obj, obj2);
                if (iA00 != 0) {
                    return iA00;
                }
                String str = ((E0E) obj).A06;
                if (str == null) {
                    str = "";
                }
                String str2 = ((E0E) obj2).A06;
                return str.compareTo(str2 != null ? str2 : "");
            case TonePalette.NEUTRAL /* 1 */:
                int iA01 = A00(this, obj, obj2);
                return iA01 == 0 ? 1E0.A00(((IpP) obj).A02, ((IpP) obj2).A02) : iA01;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iA02 = A00(this, obj, obj2);
                return iA02 == 0 ? 1E0.A00(((JLh) obj).A01.A05, ((JLh) obj2).A01.A05) : iA02;
            case 3:
                int iA03 = A00(this, obj, obj2);
                return iA03 == 0 ? 1E0.A00(((JLh) obj).A01.A02, ((JLh) obj2).A01.A02) : iA03;
            case 4:
                int iA04 = A00(this, obj, obj2);
                return iA04 == 0 ? Long.valueOf(((JLh) obj2).A01.A00).compareTo(Long.valueOf(((JLh) obj).A01.A00)) : iA04;
            case 5:
                int iA05 = A00(this, obj, obj2);
                return iA05 == 0 ? Long.valueOf(((MetaAiThreadingChat.MetaAiThreadingChatItem) obj2).A00).compareTo(Long.valueOf(((MetaAiThreadingChat.MetaAiThreadingChatItem) obj).A00)) : iA05;
            case 6:
                int iA06 = A00(this, obj, obj2);
                return iA06 == 0 ? Integer.valueOf(((JQD) obj).A00).compareTo(Integer.valueOf(((JQD) obj2).A00)) : iA06;
            case 7:
                int iA07 = A00(this, obj, obj2);
                return iA07 == 0 ? Boolean.valueOf(((JQD) obj2).A03).compareTo(Boolean.valueOf(((JQD) obj).A03)) : iA07;
            case 8:
                int iA08 = A00(this, obj, obj2);
                return iA08 == 0 ? Long.valueOf(((Inq) obj).A01).compareTo(Long.valueOf(((Inq) obj2).A01)) : iA08;
            case 9:
                int iA09 = A00(this, obj, obj2);
                return iA09 == 0 ? 1E0.A00(A01(((MsgrQuicksnapArchive) obj2).A07), A01(((MsgrQuicksnapArchive) obj).A07)) : iA09;
            default:
                int iA010 = A00(this, obj, obj2);
                return iA010 == 0 ? Integer.valueOf(((1xS) obj).A00).compareTo(Integer.valueOf(((1xS) obj2).A00)) : iA010;
        }
    }
}
