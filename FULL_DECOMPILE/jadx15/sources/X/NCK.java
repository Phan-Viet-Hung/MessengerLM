package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchThread;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCK implements Comparator {
    public final int $t;

    public NCK(int i) {
        this.$t = i;
    }

    public static List A00(Iterable iterable, int i) {
        return QJb.A1V(iterable, new NCK(i));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf;
        long j;
        Integer numValueOf;
        int length;
        Comparable comparable;
        Comparable comparable2;
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.$t) {
            case 0:
                lValueOf = Long.valueOf(((C2745Lht) obj).A00);
                j = ((C2745Lht) obj2).A00;
                return lValueOf.compareTo(Long.valueOf(j));
            case TonePalette.NEUTRAL /* 1 */:
                String str = ((PsiSearchThread) obj).A01;
                Locale locale = Locale.ROOT;
                return str.toLowerCase(locale).compareTo(((PsiSearchThread) obj2).A01.toLowerCase(locale));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                numValueOf = Integer.valueOf(((C2401LbO) obj).A01);
                length = ((C2401LbO) obj2).A01;
                return numValueOf.compareTo(Integer.valueOf(length));
            case 4:
                comparable = (Long) ((java.util.Map.Entry) obj).getValue();
                comparable2 = (Long) ((java.util.Map.Entry) obj2).getValue();
                return 1E0.A00(comparable, comparable2);
            case 5:
                lValueOf = Long.valueOf(((C2444LcB) obj).A00);
                j = ((C2444LcB) obj2).A00;
                return lValueOf.compareTo(Long.valueOf(j));
            case 6:
                Vln vln = (Vln) obj;
                Vln vln2 = (Vln) obj2;
                boolean zA00 = AbstractC4976Mek.A00(vln);
                boolean zA01 = AbstractC4976Mek.A00(vln2);
                if (zA00) {
                    int iDAb = vln.DAb();
                    if (iDAb == 56) {
                        i4 = 114;
                    } else if (iDAb == 57) {
                        i4 = 104;
                    } else {
                        i = 0;
                    }
                    i = vln.getInt(i4, 0);
                } else {
                    i = 0;
                }
                if (zA01) {
                    int iDAb2 = vln2.DAb();
                    if (iDAb2 == 56) {
                        i3 = 114;
                    } else if (iDAb2 == 57) {
                        i3 = 104;
                    } else {
                        i2 = 0;
                    }
                    i2 = vln2.getInt(i3, 0);
                } else {
                    i2 = 0;
                }
                if (i < i2) {
                    return -1;
                }
                if (i > i2) {
                    return 1;
                }
                if (zA00) {
                    return !zA01 ? 1 : 0;
                }
                return zA01 ? -1 : 0;
            case 7:
                comparable = (Integer) ((0Li) obj).first;
                comparable2 = (Integer) ((0Li) obj2).first;
                return 1E0.A00(comparable, comparable2);
            case 8:
            case 9:
                numValueOf = Integer.valueOf(((MentionData) ((02y) obj2).first).A00);
                length = ((MentionData) ((02y) obj).first).A00;
                return numValueOf.compareTo(Integer.valueOf(length));
            case 10:
                CharSequence charSequence = (CharSequence) ((02y) obj2).first;
                int i5 = 0;
                for (int i6 = 0; i6 < charSequence.length(); i6++) {
                    if (charSequence.charAt(i6) == ' ') {
                        i5++;
                    }
                }
                numValueOf = Integer.valueOf(i5);
                CharSequence charSequence2 = (CharSequence) ((02y) obj).first;
                length = 0;
                for (int i7 = 0; i7 < charSequence2.length(); i7++) {
                    if (charSequence2.charAt(i7) == ' ') {
                        length++;
                    }
                }
                return numValueOf.compareTo(Integer.valueOf(length));
            case 11:
                numValueOf = AbstractC1601L6u.A0x((String) ((02y) obj2).second);
                length = ((String) ((02y) obj).second).length();
                return numValueOf.compareTo(Integer.valueOf(length));
            case 12:
                numValueOf = AbstractC1601L6u.A0x((String) ((1xS) obj2).A01);
                length = ((String) ((1xS) obj).A01).length();
                return numValueOf.compareTo(Integer.valueOf(length));
            case 13:
                comparable = (Float) ((java.util.Map.Entry) obj2).getValue();
                comparable2 = (Float) ((java.util.Map.Entry) obj).getValue();
                return 1E0.A00(comparable, comparable2);
            case 14:
                return ((TreeJNI) obj).getIntValue(-1019779949) - ((TreeJNI) obj2).getIntValue(-1019779949);
            case 15:
                lValueOf = Long.valueOf(((C4743Mav) obj).A01);
                j = ((C4743Mav) obj2).A01;
                return lValueOf.compareTo(Long.valueOf(j));
            case 16:
                lValueOf = Long.valueOf(((C4328MKz) obj).A02.A01);
                j = ((C4328MKz) obj2).A02.A01;
                return lValueOf.compareTo(Long.valueOf(j));
            case 17:
                lValueOf = Long.valueOf(((C4823McF) ((02y) obj).second).A03);
                j = ((C4823McF) ((02y) obj2).second).A03;
                return lValueOf.compareTo(Long.valueOf(j));
            case 18:
                numValueOf = Integer.valueOf(((MQ7) obj2).A00);
                length = ((MQ7) obj).A00;
                return numValueOf.compareTo(Integer.valueOf(length));
            case 19:
                return Boolean.valueOf(((ArenaMarketOutcome) obj).A0L).compareTo(Boolean.valueOf(((ArenaMarketOutcome) obj2).A0L));
            case 20:
                comparable = ((MetaAIPsiConversationModel) obj).A00;
                comparable2 = ((MetaAIPsiConversationModel) obj2).A00;
                return 1E0.A00(comparable, comparable2);
            case 21:
                comparable = ((MOL) obj).A00;
                comparable2 = ((MOL) obj2).A00;
                return 1E0.A00(comparable, comparable2);
            case 22:
            case 23:
                lValueOf = Long.valueOf(((C5165Mi4) obj).A00);
                j = ((C5165Mi4) obj2).A00;
                return lValueOf.compareTo(Long.valueOf(j));
            case 24:
                lValueOf = Long.valueOf(((Ea0) ((java.util.Map.Entry) obj).getValue()).A03);
                j = ((Ea0) ((java.util.Map.Entry) obj2).getValue()).A03;
                return lValueOf.compareTo(Long.valueOf(j));
            case 25:
                throw 001.A0U("ordinal");
            default:
                return 0;
        }
    }
}
