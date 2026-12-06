package X;

import android.content.Context;
import com.facebook.android.maps.model.LatLng;
import com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Muw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5750Muw implements fk5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ d2x A01;
    public final /* synthetic */ Hq8 A02;
    public final /* synthetic */ MQH A03;
    public final /* synthetic */ C4331MLc A04;
    public final /* synthetic */ AbstractC4687MZq A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ Function0 A07;
    public final /* synthetic */ fum A08;

    public C5750Muw(Context context, d2x d2xVar, Hq8 hq8, MQH mqh, C4331MLc c4331MLc, AbstractC4687MZq abstractC4687MZq, List list, Function0 function0, fum fumVar) {
        this.A04 = c4331MLc;
        this.A07 = function0;
        this.A06 = list;
        this.A03 = mqh;
        this.A05 = abstractC4687MZq;
        this.A00 = context;
        this.A01 = d2xVar;
        this.A02 = hq8;
        this.A08 = fumVar;
    }

    public final void Ent(fqa fqaVar) {
        C4331MLc c4331MLc = this.A04;
        c4331MLc.A00 = fqaVar;
        this.A07.invoke();
        List<C4843Mca> list = this.A06;
        Hq8 hq8 = this.A02;
        fum fumVar = this.A08;
        AbstractC4687MZq abstractC4687MZq = this.A05;
        d2x d2xVar = this.A01;
        Context context = this.A00;
        fqaVar.FlA(new C5749Muv(context, d2xVar, hq8, c4331MLc, abstractC4687MZq, list, fumVar));
        if (!list.isEmpty() && this.A03.A0R) {
            1G9.A07(new BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1(context, fqaVar, c4331MLc, abstractC4687MZq, list, null, c4331MLc.A05), c4331MLc.A04);
        }
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayListA0z = 001.A0z();
        for (C4843Mca c4843Mca : list) {
            Float f = c4843Mca.A03;
            if (f != null) {
                double dFloatValue = f.floatValue();
                Float f2 = c4843Mca.A04;
                if (f2 != null) {
                    arrayListA0z.add(new LatLng(dFloatValue, f2.floatValue()));
                }
            }
        }
        if (arrayListA0z.isEmpty()) {
            return;
        }
        if (arrayListA0z.size() == 1) {
            fqaVar.AAw(eAq.A00((LatLng) arrayListA0z.get(0), 14.0f), (fhN) null, 300);
            return;
        }
        eTc etc = new eTc();
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            etc.A01((LatLng) it.next());
        }
        feM fem = new feM(etc.A00(), fqaVar, 13);
        if (d2xVar.getWidth() <= 0 || d2xVar.getHeight() <= 0) {
            d2xVar.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5448Mq3(fem, 6));
        } else {
            fem.invoke(Integer.valueOf(d2xVar.getWidth()), Integer.valueOf(d2xVar.getHeight()));
        }
    }
}
