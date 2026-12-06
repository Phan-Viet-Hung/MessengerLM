package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.L8g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1639L8g {
    /* JADX WARN: Code duplicated, block: B:73:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    public static final ImmutableList A00(FbUserSession fbUserSession, C1638L8f c1638L8f, MigColorScheme migColorScheme, Integer num, java.util.Map map, boolean z) {
        Object next;
        boolean zA00;
        MontageCard montageCard;
        Fv6.A1X(fbUserSession, c1638L8f, migColorScheme);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = c1638L8f.A02;
        String str = c1638L8f.A03;
        8SX r2 = (8SX) 1DJ.A06(fbUserSession, 131116);
        1EF r6 = new 1EF(fbUserSession, 147909);
        if (immutableList.isEmpty()) {
            builder.add(Nmk.A00(migColorScheme, num));
        } else {
            Iterator it = immutableList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((MontageBucketPreview) next).A0I);
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) next;
            190.A03(213005);
            if (!18k.A1Y(1B2.A06(), 72340005318759092L)) {
                if (montageBucketPreview != null && !montageBucketPreview.A0I) {
                    throw 001.A0Q("Check failed.");
                }
                builder.add(new Nmk(MC1.COMPOSE, montageBucketPreview, (MontageCard) null, migColorScheme, num, "", 0, false, false, false));
            }
            int i = 0;
            if (montageBucketPreview != null) {
                Object obj = immutableList.get(0);
                csz.A0a(obj);
                MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) obj;
                builder.add(new Nmk(montageBucketPreview2.A0I ? MC1.MY_MONTAGE : montageBucketPreview2.A0H ? MC1.UNREAD_MONTAGE : MC1.READ_MONTAGE, montageBucketPreview2, (MontageCard) null, migColorScheme, num, str, 0, false, false, false));
                i = 1;
            }
            ArrayList<MontageBucketPreview> arrayListSubList = immutableList.subList(i, immutableList.size());
            csz.A0a(arrayListSubList);
            if (!z) {
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj2 : arrayListSubList) {
                    if (((MontageBucketPreview) obj2).A0H) {
                        arrayListA0z.add(obj2);
                    }
                }
                ArrayList arrayListA0z2 = 001.A0z();
                for (Object obj3 : arrayListSubList) {
                    if (!((MontageBucketPreview) obj3).A0H) {
                        arrayListA0z2.add(obj3);
                    }
                }
                arrayListSubList = QJb.A1D(arrayListA0z2, arrayListA0z);
            }
            for (MontageBucketPreview montageBucketPreview3 : arrayListSubList) {
                if (montageBucketPreview3 == null) {
                    csz.A0p(montageBucketPreview3);
                }
                boolean z2 = montageBucketPreview3.A0H;
                boolean z3 = false;
                if (z2) {
                    zA00 = r2.A00(montageBucketPreview3.A07);
                } else if (num == 0Rv.A0C || num == 0Rv.A0N) {
                    zA00 = true;
                    if (!r2.A00(montageBucketPreview3.A07)) {
                        zA00 = false;
                    }
                } else {
                    zA00 = false;
                }
                if (map != null) {
                    Long lValueOf = Long.valueOf(montageBucketPreview3.A05.A00);
                    if (map.containsKey(lValueOf)) {
                        montageCard = (MontageCard) map.get(lValueOf);
                    } else {
                        montageCard = null;
                    }
                } else {
                    montageCard = null;
                }
                ImmutableList immutableList2 = c1638L8f.A01;
                if (immutableList2 != null && immutableList2.contains(montageBucketPreview3.A09)) {
                    z3 = true;
                }
                boolean z4 = r2.A01;
                builder.add(new Nmk(montageBucketPreview3.A0I ? MC1.MY_MONTAGE : z2 ? MC1.UNREAD_MONTAGE : MC1.READ_MONTAGE, montageBucketPreview3, montageCard, migColorScheme, num, str, i, z3, zA00, z4));
                i++;
            }
        }
        8SK r5 = (8SK) r6.get();
        int size = r2.A02.size();
        synchronized (r5) {
            if (8SK.A01(r5).isMarkerOn(5510782)) {
                8SK.A01(r5).markerAnnotate(5510782, "number_of_video_tiles", size);
            } else {
                0sS.A0E("PeopleMontageTrayRenderTTILogger", "markMontageLoaded called before starting marker");
            }
        }
        return 393.A00(builder);
    }
}
