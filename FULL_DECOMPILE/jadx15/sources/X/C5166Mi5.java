package X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.mediastats.gen.MediaStatsListener;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mi5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5166Mi5 {
    public static final ArrayList A0F = 001.A10(0);
    public C5024MfZ A00;
    public BatteryStatsReader A01;
    public MediaStatsListener A02;
    public VideoRenderSurface A03;
    public Object A04;
    public String A05;
    public java.util.Map A06;
    public java.util.Map A07;
    public java.util.Map A08;
    public Set A09;
    public AtomicReference A0A;
    public Yoq A0B;
    public Fuk A0C;
    public volatile Db7 A0D;
    public volatile Function1 A0E;

    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public static final boolean A00(MMV mmv, C5166Mi5 c5166Mi5, Db7 db7, VideoRenderApi videoRenderApi, Integer num, Integer num2) {
        boolean z;
        Bwg bwgB0Y;
        CallModel callModel;
        ArrayList<CallParticipant> arrayList;
        Object objRemove;
        if (num != null && num2 != null && num.intValue() > 0) {
            z = num2.intValue() > 0;
        }
        boolean z2 = false;
        if (z && (bwgB0Y = db7.B0Y()) != null && (callModel = (CallModel) bwgB0Y.A03(CallModel.CONVERTER)) != null && (arrayList = callModel.remoteParticipants) != null && (!(arrayList instanceof Collection) || !arrayList.isEmpty())) {
            for (CallParticipant callParticipant : arrayList) {
                String str = callParticipant.userId;
                String str2 = mmv.A01;
                if (csz.areEqual(str, str2)) {
                    ArrayList arrayList2 = callParticipant.mediaState.videoStreams;
                    csz.A0Z(arrayList2);
                    if (!arrayList2.isEmpty()) {
                        synchronized (c5166Mi5.A04) {
                            if (c5166Mi5.A09.add(mmv)) {
                                objRemove = c5166Mi5.A08.remove(mmv);
                                z2 = true;
                            } else {
                                objRemove = null;
                            }
                        }
                        Dhh.A1G(objRemove);
                        if (!z2) {
                            return true;
                        }
                        if (num == null) {
                            throw 001.A0P();
                        }
                        int iIntValue = num.intValue();
                        if (num2 == null) {
                            throw 001.A0P();
                        }
                        videoRenderApi.setDisplayResolution(str2, 1, iIntValue, num2.intValue());
                        4de r3 = 4de.A00;
                        StringBuilder sbA0w = 001.A0w("Set peer display resolution after participant video stream ready userId=", str2);
                        sbA0w.append(" width=");
                        sbA0w.append(num);
                        r3.A02("MetaAiRsysSdkCall", 002.A0J(num2, " height=", sbA0w));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void A01() {
        List listA1O;
        this.A0E = null;
        MediaStatsApi mediaStatsApi = (MediaStatsApi) this.A0A.getAndSet(null);
        if (mediaStatsApi != null) {
            mediaStatsApi.unregisterListener(this.A02);
        }
        this.A0B.Fpa(QJa.A00);
        this.A00.A01.clear();
        this.A07.clear();
        this.A06.clear();
        synchronized (this.A04) {
            java.util.Map map = this.A08;
            listA1O = QJb.A1O(map.values());
            map.clear();
            this.A09.clear();
        }
        Iterator it = listA1O.iterator();
        while (it.hasNext()) {
            4HW.A1R(it.next());
        }
        VideoRenderSurface videoRenderSurface = this.A03;
        if (videoRenderSurface != null) {
            videoRenderSurface.setRenderItems(001.A0z());
        }
        this.A03 = null;
    }

    public final void A02(int i, String str) {
        this.A0E = null;
        YUU yuu = new YUU(i, str);
        Db7 db7 = this.A0D;
        if (db7 != null) {
            yuu.invoke(db7);
            return;
        }
        4de.A01("MetaAiRsysSdkCall", "End called before call object is available. Caching the action to execute later");
        C5024MfZ c5024MfZ = this.A00;
        c5024MfZ.A01.add(yuu);
        c5024MfZ.A00 = true;
    }

    public final boolean A03() {
        Db7 db7 = this.A0D;
        if (db7 == null) {
            4de.A00.A02("MetaAiRsysSdkCall", "IsEndingEndedOrIdle called before call object is available. Returning cached value");
            return this.A00.A00;
        }
        if (db7.isIdle()) {
            return true;
        }
        Set setA0O = 18r.A0O(new Integer[]{4HW.A0l(), AbstractC1600L6t.A0w(), 0});
        Bwg bwgB0Y = db7.B0Y();
        return QJb.A1f(setA0O, bwgB0Y != null ? Integer.valueOf(BVl.A00(bwgB0Y).callState) : null);
    }
}
