package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5A implements NT7 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public N5A(C4339MLk c4339MLk, M7F m7f, int i) {
        this.$t = i;
        switch (i) {
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                this.A01 = m7f;
                this.A00 = c4339MLk;
                break;
            default:
                this.A00 = c4339MLk;
                this.A01 = m7f;
                break;
        }
    }

    public void A00(MPP mpp) {
        csz.A0n(mpp);
        C4008M8f c4008M8f = (C4008M8f) this.A01;
        if (AbstractC1600L6t.A0h(c4008M8f.A0E).A02 == 4So.A02) {
            ((Function1) this.A00).invoke(AbstractC4950MeK.A00(mpp.A00));
            return;
        }
        ImagineCanvasImage imagineCanvasImageA01 = AbstractC4950MeK.A01(AbstractC4950MeK.A00(mpp.A00), true);
        java.util.Map map = mpp.A04;
        LinkedHashMap linkedHashMapA14 = 7Bt.A14(map);
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            Object key = entryA1A.getKey();
            List list = (List) entryA1A.getValue();
            ArrayList arrayListA02 = 39B.A02(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA02.add(MTC.A00((MQ2) it.next()));
            }
            linkedHashMapA14.put(key, arrayListA02);
        }
        c4008M8f.A0Q(new N33(Collections.singletonList(imagineCanvasImageA01), linkedHashMapA14));
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
        switch (this.$t) {
            case 4:
                ((C4008M8f) this.A01).A0Q(AbstractC4532MTj.A00(th));
                break;
            case 5:
                ((C4009M8g) this.A01).A0Q(AbstractC4532MTj.A00(th));
                break;
        }
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Function1 function1;
        Object objA00;
        switch (this.$t) {
            case 0:
                Y69.A03((Y69) this.A01, (OnPSIQueryResultShared) this.A00);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                NRM nrm = (NRM) obj;
                csz.A0n(nrm);
                if (nrm instanceof N33) {
                    List list = ((N33) nrm).A00;
                    if (list.size() != 1) {
                        throw 001.A0Q(0SF.A0V("Expected 1 media, got ", list.size()));
                    }
                    ImagineCanvasImage imagineCanvasImage = (ImagineCanvasImage) QJb.A0y(list);
                    if (imagineCanvasImage != null) {
                        M7F m7f = (M7F) this.A01;
                        C4339MLk c4339MLk = (C4339MLk) this.A00;
                        m7f.A04.invoke();
                        MRU.A00(c4339MLk.A05, imagineCanvasImage.A05);
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4370MMw c4370MMw = (C4370MMw) obj;
                csz.A0q(c4370MMw, 0);
                ((M7F) this.A01).A04.invoke();
                5Hh r4 = ((C4339MLk) this.A00).A05;
                String str = c4370MMw.A00;
                AlO alO = new AlO();
                alO.A02 = str;
                r4.Amc(SendMessageEvent.A00((5zX) null, alO, 5GM.A0k.toString(), 18j.A00(925)));
                return;
            case 3:
                C4304MKb c4304MKb = (C4304MKb) obj;
                csz.A0n(c4304MKb);
                C4339MLk c4339MLk2 = (C4339MLk) this.A00;
                FragmentActivity fragmentActivity = (FragmentActivity) c4339MLk2.A08.get();
                if (fragmentActivity != null) {
                    ((M7F) this.A01).A04.invoke();
                    FbUserSession fbUserSession = c4339MLk2.A02;
                    View view = c4339MLk2.A01;
                    0YG r5 = 18k.A0N(fragmentActivity);
                    MigColorScheme migColorScheme = c4339MLk2.A04;
                    boolean z = c4304MKb.A01;
                    6br.A00(fragmentActivity, view, r5, fbUserSession, c4339MLk2.A03, migColorScheme, c4304MKb.A00, z);
                    return;
                }
                return;
            case 4:
                A00((MPP) obj);
                return;
            case 5:
                MPP mpp = (MPP) obj;
                csz.A0n(mpp);
                C4009M8g c4009M8g = (C4009M8g) this.A01;
                if (AbstractC1600L6t.A0h(c4009M8g.A0B).A02 != 4So.A02) {
                    ImagineCanvasImage imagineCanvasImageA01 = AbstractC4950MeK.A01(AbstractC4950MeK.A00(mpp.A00), true);
                    java.util.Map map = mpp.A04;
                    LinkedHashMap linkedHashMapA14 = 7Bt.A14(map);
                    Iterator itA17 = 001.A17(map);
                    while (itA17.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA17);
                        Object key = entryA1A.getKey();
                        List list2 = (List) entryA1A.getValue();
                        ArrayList arrayListA02 = 39B.A02(list2);
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayListA02.add(MTC.A00((MQ2) it.next()));
                        }
                        linkedHashMapA14.put(key, arrayListA02);
                    }
                    c4009M8g.A0Q(new N33(Collections.singletonList(imagineCanvasImageA01), linkedHashMapA14));
                    return;
                }
                function1 = (Function1) this.A00;
                objA00 = AbstractC4950MeK.A00(mpp.A00);
                break;
                break;
            default:
                C4371MMx c4371MMx = (C4371MMx) obj;
                csz.A0n(c4371MMx);
                function1 = (Function1) this.A00;
                objA00 = Boolean.valueOf(c4371MMx.A00);
                break;
        }
        function1.invoke(objA00);
    }

    public N5A(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
