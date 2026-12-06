package X;

import android.text.Spanned;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.NoteWithUserInfo;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCH implements Comparator {
    public final int $t;
    public final Object A00;

    public NCH(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Boolean boolValueOf;
        boolean zContains;
        int iCodePointAt;
        int iCodePointAt2;
        Integer numValueOf;
        int iA0A;
        Comparable comparable;
        Comparable comparable2;
        String str;
        switch (this.$t) {
            case 0:
                List list = (List) this.A00;
                int iIndexOf = list.indexOf(((NoteWithUserInfo) obj).A01.A18);
                iA0A = Integer.MAX_VALUE;
                if (iIndexOf < 0) {
                    iIndexOf = Integer.MAX_VALUE;
                }
                numValueOf = Integer.valueOf(iIndexOf);
                int iIndexOf2 = list.indexOf(((NoteWithUserInfo) obj2).A01.A18);
                if (iIndexOf2 >= 0) {
                    iA0A = iIndexOf2;
                }
                return numValueOf.compareTo(Integer.valueOf(iA0A));
            case TonePalette.NEUTRAL /* 1 */:
                return ((R6I) obj2).startDate.compareTo(((R6I) obj).startDate);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iCompare = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                numValueOf = AbstractC1601L6u.A0x((String) ((02y) obj2).first);
                str = (String) ((02y) obj).first;
                iA0A = str.length();
                return numValueOf.compareTo(Integer.valueOf(iA0A));
            case 3:
                Set set = (Set) this.A00;
                MKG mkg = eZ8.A10;
                boolValueOf = Boolean.valueOf(set.contains(enB.A05((String) obj2)));
                zContains = set.contains(enB.A05((String) obj));
                return boolValueOf.compareTo(Boolean.valueOf(zContains));
            case 4:
                String str2 = ((TbR) obj).A04;
                boolean z = false;
                if (str2.length() > 0 && 127462 <= (iCodePointAt2 = str2.codePointAt(0)) && iCodePointAt2 < 127488) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
                String str3 = ((TbR) obj2).A04;
                zContains = false;
                if (str3.length() > 0 && 127462 <= (iCodePointAt = str3.codePointAt(0)) && iCodePointAt < 127488) {
                    zContains = true;
                }
                return boolValueOf.compareTo(Boolean.valueOf(zContains));
            case 5:
                int iCompare2 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                numValueOf = AbstractC1601L6u.A0x(((C4823McF) ((02y) obj).second).A05);
                str = ((C4823McF) ((02y) obj2).second).A05;
                iA0A = str.length();
                return numValueOf.compareTo(Integer.valueOf(iA0A));
            case 6:
                int iCompare3 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                comparable = ((C4823McF) ((02y) obj).second).A05;
                comparable2 = ((C4823McF) ((02y) obj2).second).A05;
                return 1E0.A00(comparable, comparable2);
            case 7:
                int iCompare4 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                comparable = (Comparable) ((02y) obj).first;
                comparable2 = (Comparable) ((02y) obj2).first;
                return 1E0.A00(comparable, comparable2);
            case 8:
                int iCompare5 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                comparable = ((MQ7) obj).A06;
                comparable2 = ((MQ7) obj2).A06;
                return 1E0.A00(comparable, comparable2);
            case 9:
                int iA00 = 001.A00(obj2);
                List list2 = (List) this.A00;
                numValueOf = Integer.valueOf(7Bt.A0A(list2, iA00) % 100);
                iA0A = 7Bt.A0A(list2, 001.A00(obj)) % 100;
                return numValueOf.compareTo(Integer.valueOf(iA0A));
            default:
                Spanned spanned = (Spanned) ((CharSequence) this.A00);
                numValueOf = Integer.valueOf(spanned.getSpanStart(obj));
                iA0A = spanned.getSpanStart(obj2);
                return numValueOf.compareTo(Integer.valueOf(iA0A));
        }
    }
}
