package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mqg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5487Mqg implements LifecycleEventObserver, LifecycleObserver {
    public final int $t;
    public final Object A00;

    public C5487Mqg(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C4655MYd c4655MYd;
        C4652MYa c4652MYa;
        switch (this.$t) {
            case 0:
                csz.A0o(event);
                if (event.ordinal() == 3) {
                    ((Hne) this.A00).Ai0();
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                boolean z = true;
                int iA07 = 7Br.A07(event, 1);
                if (iA07 == 1) {
                    c4652MYa = (C4652MYa) this.A00;
                } else if (iA07 == 4) {
                    c4652MYa = (C4652MYa) this.A00;
                    z = false;
                }
                c4652MYa.A02 = z;
                C4652MYa.A00(c4652MYa);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(lifecycleOwner);
                c4652MYa = (C4652MYa) this.A00;
                c4652MYa.A03 = 18l.A0F(lifecycleOwner).isAtLeast(Lifecycle.State.STARTED);
                C4652MYa.A00(c4652MYa);
                break;
            case 3:
                boolean z2 = true;
                int iA08 = 7Br.A07(event, 1);
                if (iA08 == 1) {
                    c4655MYd = (C4655MYd) this.A00;
                } else if (iA08 == 4) {
                    c4655MYd = (C4655MYd) this.A00;
                    z2 = false;
                }
                c4655MYd.A01 = z2;
                C4655MYd.A00(c4655MYd);
                break;
            case 4:
                csz.A0n(lifecycleOwner);
                c4655MYd = (C4655MYd) this.A00;
                c4655MYd.A02 = 18l.A0F(lifecycleOwner).isAtLeast(Lifecycle.State.STARTED);
                C4655MYd.A00(c4655MYd);
                break;
            case 5:
                csz.A0o(event);
                if (event == Lifecycle.Event.ON_PAUSE) {
                    List list = (List) this.A00;
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        QJc.A1p(((C2451LcI) it.next()).A00.A07, arrayListA0z);
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    for (Object obj : arrayListA0z) {
                        if (obj instanceof StatusElementModel.StatusMusicElementModel) {
                            arrayListA0z2.add(obj);
                        }
                    }
                    ArrayList arrayListA0z3 = 001.A0z();
                    Iterator it2 = arrayListA0z2.iterator();
                    while (it2.hasNext()) {
                        String strA02 = ((StatusElementModel.StatusMusicElementModel) it2.next()).A02();
                        if (strA02 != null) {
                            arrayListA0z3.add(strA02);
                        }
                    }
                    Iterator it3 = QJb.A1K(arrayListA0z3).iterator();
                    while (it3.hasNext()) {
                        NotesMusicGrootComponent.Companion.A00(PlayerOrigin.A0O, 001.A0n(it3));
                    }
                }
                break;
            default:
                csz.A0o(event);
                if (event == Lifecycle.Event.ON_STOP) {
                    ((C2870Lju) this.A00).A00.A0N(MCI.BACKGROUND);
                }
                break;
        }
    }
}
