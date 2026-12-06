package X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.msys.thread.aibot.reminders.contextmenu.AiBotRemindersContextMenuFragment;
import com.facebook.ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N52 implements NT7 {
    public final int $t;
    public final Object A00;

    @NeverInline
    public N52(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NT7
    public void Edf(Throwable th) throws 0S4 {
        C4009M8g c4009M8gA01;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                ((09m) this.A00).A1O();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 7:
            default:
                return;
            case 4:
            case 10:
                Dhi.A1G(true, (Yoq) this.A00);
                return;
            case 5:
            case 6:
                ((C4008M8f) this.A00).A0Q(AbstractC4532MTj.A00(th));
                return;
            case 8:
                c4009M8gA01 = C4009M8g.A01((Fragment) this.A00);
                break;
            case 9:
                c4009M8gA01 = (C4009M8g) this.A00;
                break;
        }
        c4009M8gA01.A0Q(AbstractC4532MTj.A00(th));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        C4009M8g c4009M8gA01;
        switch (this.$t) {
            case 0:
                C4367MMt c4367MMt = (C4367MMt) obj;
                csz.A0n(c4367MMt);
                List list = c4367MMt.A00;
                if (list.isEmpty()) {
                    return;
                }
                C4842McZ c4842McZ = (C4842McZ) QJb.A0x(list);
                Uri uriA04 = 09E.A04(c4842McZ.A06);
                Comparator comparator = MediaResource.A1K;
                AOU aou = new AOU();
                aou.A0H = uriA04;
                aou.A0R = 8Ie.A0F;
                aou.A0h = c4842McZ.A07;
                aou.A0i = c4842McZ.A04;
                ANR.A1M(this.A00, new MediaResource(aou));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(obj);
                AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = (AiBotRemindersContextMenuFragment) this.A00;
                H3j h3j = aiBotRemindersContextMenuFragment.A02;
                if (h3j != null) {
                    h3j.A00.A03.invoke(obj);
                }
                aiBotRemindersContextMenuFragment.A1O();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(obj);
                ((4tl) this.A00).A03.invoke(obj);
                return;
            case 3:
                C4294MJr c4294MJr = (C4294MJr) obj;
                csz.A0n(c4294MJr);
                C5233MkC c5233MkC = (C5233MkC) this.A00;
                c5233MkC.A0B = c4294MJr.A00;
                c5233MkC.A03();
                return;
            case 4:
            default:
                Dhi.A1G(true, (Yoq) this.A00);
                return;
            case 5:
                csz.A0n(obj);
                ((C4008M8f) this.A00).A0Q(obj);
                return;
            case 6:
                csz.A0n(obj);
                ((C4008M8f) this.A00).A0Q(obj);
                return;
            case 7:
                csz.A0n(obj);
                ANR.A1M(this.A00, obj);
                return;
            case 8:
                csz.A0n(obj);
                c4009M8gA01 = C4009M8g.A01((Fragment) this.A00);
                break;
            case 9:
                csz.A0n(obj);
                c4009M8gA01 = (C4009M8g) this.A00;
                break;
        }
        c4009M8gA01.A0Q(obj);
    }
}
