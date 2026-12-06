package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.threading.model.MetaAiThreadingChat;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.photobucket.data.MomentParticipant;
import com.facebook.messaging.photobucket.data.SavedMoment;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Reaction;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd7 implements Comparator {
    public final int $t;

    public Kd7(int i) {
        this.$t = i;
    }

    @NeverInline
    public static List A00(Iterable iterable, int i) {
        return QJb.A1V(iterable, new Kd7(i));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf;
        long j;
        Integer numValueOf;
        int iCUM;
        switch (this.$t) {
            case 0:
                lValueOf = Long.valueOf(((E0E) obj2).A00);
                j = ((E0E) obj).A00;
                return lValueOf.compareTo(Long.valueOf(j));
            case TonePalette.NEUTRAL /* 1 */:
                lValueOf = Long.valueOf(((IpP) obj).A01);
                j = ((IpP) obj2).A01;
                return lValueOf.compareTo(Long.valueOf(j));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return Double.valueOf(((JLh) obj).A00).compareTo(Double.valueOf(((JLh) obj2).A00));
            case 3:
                String strA18 = HqC.A18((User) obj);
                Locale locale = Locale.ROOT;
                return strA18.toLowerCase(locale).compareTo(HqC.A18((User) obj2).toLowerCase(locale));
            case 4:
            case 5:
            case 6:
                numValueOf = Integer.valueOf(((IqL) obj).A00);
                iCUM = ((IqL) obj2).A00;
                return numValueOf.compareTo(Integer.valueOf(iCUM));
            case 7:
                return Boolean.valueOf(((MetaAiThreadingChat.MetaAiThreadingChatItem) obj2).A06).compareTo(Boolean.valueOf(((MetaAiThreadingChat.MetaAiThreadingChatItem) obj).A06));
            case 8:
                numValueOf = Integer.valueOf(((5lX) obj).A00);
                iCUM = ((5lX) obj2).A00;
                return numValueOf.compareTo(Integer.valueOf(iCUM));
            case 9:
                ThreadParticipant threadParticipant = (ThreadParticipant) obj;
                ThreadParticipant threadParticipant2 = (ThreadParticipant) obj2;
                csz.A0n(threadParticipant);
                csz.A0o(threadParticipant2);
                String str = threadParticipant.A05.A09.A00;
                String str2 = threadParticipant2.A05.A09.A00;
                if (str == null) {
                    return str2 != null ? -1 : 0;
                }
                if (str2 == null) {
                    return 1;
                }
                return str.compareTo(str2);
            case 10:
                return 1E0.A00(((IpT) obj).A06, ((IpT) obj2).A06);
            case 11:
                numValueOf = Integer.valueOf(((JQD) obj).A01);
                iCUM = ((JQD) obj2).A01;
                return numValueOf.compareTo(Integer.valueOf(iCUM));
            case 12:
                lValueOf = Long.valueOf(((Inq) obj).A03);
                j = ((Inq) obj2).A03;
                return lValueOf.compareTo(Long.valueOf(j));
            case 13:
                lValueOf = Long.valueOf(((Zxw) obj).A00);
                j = ((Zxw) obj2).A00;
                return lValueOf.compareTo(Long.valueOf(j));
            case 14:
                lValueOf = Long.valueOf(((C4431MPg) obj).A01);
                j = ((C4431MPg) obj2).A01;
                return lValueOf.compareTo(Long.valueOf(j));
            case 15:
            case 16:
                return Boolean.valueOf(((SavedMoment) obj).A0A).compareTo(Boolean.valueOf(((SavedMoment) obj2).A0A));
            case 17:
                String str3 = ((MomentParticipant) obj).A02;
                Locale locale2 = Locale.ROOT;
                return str3.toLowerCase(locale2).compareTo(((MomentParticipant) obj2).A02.toLowerCase(locale2));
            case 18:
                numValueOf = Integer.valueOf(((InterfaceC1571L5m) obj).CUM());
                iCUM = ((InterfaceC1571L5m) obj2).CUM();
                return numValueOf.compareTo(Integer.valueOf(iCUM));
            case 19:
            case 20:
                numValueOf = Integer.valueOf(((Reaction) obj2).A00);
                iCUM = ((Reaction) obj).A00;
                return numValueOf.compareTo(Integer.valueOf(iCUM));
            case 21:
                Reaction reaction = (Reaction) QJb.A0y(((LightweightInteractions) obj2).A01);
                iCUM = 0;
                numValueOf = Integer.valueOf(reaction != null ? reaction.A00 : 0);
                Reaction reaction2 = (Reaction) QJb.A0y(((LightweightInteractions) obj).A01);
                if (reaction2 != null) {
                    iCUM = reaction2.A00;
                }
                return numValueOf.compareTo(Integer.valueOf(iCUM));
            default:
                return 0;
        }
    }
}
